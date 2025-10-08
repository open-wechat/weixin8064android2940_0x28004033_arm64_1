package com.tencent.thumbplayer.adapter.strategy.utils;

import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.thumbplayer.adapter.player.thumbplayer.TPThumbPlayerUtils;
import com.tencent.thumbplayer.adapter.strategy.utils.TPNativeKeyMap;
import com.tencent.thumbplayer.api.ITPPlayer;
import com.tencent.thumbplayer.api.TPCommonEnum;
import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.tplayer.TPOptionalIDInternal;
import com.tencent.thumbplayer.utils.TPLogUtil;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public class TPNativeKeyMapUtil {
    private static final String REVERSE_MAP_NAME_SUFFIX = ".reverseMap";
    private static final String TAG = "TPNativeKeyMapUtil";
    private static final Map<String, Map<Number, Number>> sNameToMap = new ConcurrentHashMap();
    private static final Map<Class<?>, AtomicBoolean> sHasThisAnnotationInitMap = new ConcurrentHashMap();
    private static final SparseArray<TPThumbPlayerUtils.OptionIdMapping> sToNativeOptionalIdMap = new SparseArray<>();
    private static final SparseArray<String> sOptionalIdKeyToNameMap = new SparseArray<>();
    private static final AtomicBoolean sHasOptionalIdMapInit = new AtomicBoolean(false);

    private static <T extends Annotation> void buildBiDirectionMapForAnnotation(Class<T> cls) {
        AtomicBoolean atomicBoolean;
        TPLogUtil.i(TAG, "buildBiDirectionMapForAnnotation, clazz=" + cls);
        Map<Class<?>, AtomicBoolean> map = sHasThisAnnotationInitMap;
        synchronized (map) {
            atomicBoolean = map.get(cls);
            if (atomicBoolean == null) {
                atomicBoolean = new AtomicBoolean(false);
                map.put(cls, atomicBoolean);
            }
        }
        synchronized (atomicBoolean) {
            if (!atomicBoolean.get()) {
                searchClassToFillMap(cls);
                atomicBoolean.set(true);
            } else {
                TPLogUtil.i(TAG, "className=" + cls.getSimpleName() + " already init");
            }
        }
    }

    private static void buildNativeInitConfigMap() throws IllegalAccessException, ClassNotFoundException, SecurityException, IllegalArgumentException {
        TPNativeKeyMap.MapInitConfig mapInitConfig;
        try {
            Class<?> cls = Class.forName(TPOptionalID.class.getName());
            for (Field field : cls.getDeclaredFields()) {
                if (field.getType().toString().equals("int") && (mapInitConfig = (TPNativeKeyMap.MapInitConfig) field.getAnnotation(TPNativeKeyMap.MapInitConfig.class)) != null) {
                    int i16 = field.getInt(cls);
                    sOptionalIdKeyToNameMap.put(i16, mapInitConfig.keyName());
                    if (mapInitConfig.value() == -1) {
                        sToNativeOptionalIdMap.put(i16, new TPThumbPlayerUtils.OptionIdMapping());
                    } else {
                        field.setAccessible(true);
                        sToNativeOptionalIdMap.put(i16, new TPThumbPlayerUtils.OptionIdMapping(mapInitConfig.type(), mapInitConfig.value()));
                    }
                }
            }
        } catch (ClassNotFoundException e16) {
            TPLogUtil.e(TAG, e16);
        } catch (IllegalAccessException e17) {
            TPLogUtil.e(TAG, e17);
        }
    }

    private static void buildNativeOptionalIdToMapInternal(Class<?> cls) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        TPNativeKeyMap.MapOptionalId mapOptionalId;
        try {
            for (Field field : cls.getDeclaredFields()) {
                if (field.getType().toString().equals("int") && (mapOptionalId = (TPNativeKeyMap.MapOptionalId) field.getAnnotation(TPNativeKeyMap.MapOptionalId.class)) != null) {
                    int i16 = field.getInt(cls);
                    sOptionalIdKeyToNameMap.put(i16, mapOptionalId.keyName());
                    if (mapOptionalId.value() == -1) {
                        sToNativeOptionalIdMap.put(i16, new TPThumbPlayerUtils.OptionIdMapping());
                    } else {
                        field.setAccessible(true);
                        sToNativeOptionalIdMap.put(i16, new TPThumbPlayerUtils.OptionIdMapping(mapOptionalId.type(), mapOptionalId.value()));
                    }
                }
            }
        } catch (IllegalAccessException e16) {
            TPLogUtil.e(TAG, e16);
        }
    }

    private static void buildOptionalIdMap() {
        AtomicBoolean atomicBoolean = sHasOptionalIdMapInit;
        synchronized (atomicBoolean) {
            if (sToNativeOptionalIdMap.size() != 0) {
                return;
            }
            if (atomicBoolean.get()) {
                throw new IllegalStateException("\u6784\u5efaMap\u9519\u8bef\uff0c\u8bf7\u67e5\u770b\u3010--keep class com.tencent.thumbplayer.api.** { *; }\u3011\u662f\u5426\u52a0\u5165\u53cd\u6df7\u6dc6");
            }
            buildNativeInitConfigMap();
            buildPublicToNativeOptionalIdMap();
            buildPrivateToNativeOptionalIdMap();
            atomicBoolean.set(true);
        }
    }

    private static void buildPrivateToNativeOptionalIdMap() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            buildNativeOptionalIdToMapInternal(Class.forName(TPOptionalIDInternal.class.getName()));
        } catch (ClassNotFoundException e16) {
            TPLogUtil.e(TAG, e16);
        }
    }

    private static void buildPublicToNativeOptionalIdMap() throws IllegalAccessException, SecurityException, IllegalArgumentException {
        try {
            buildNativeOptionalIdToMapInternal(Class.forName(TPOptionalID.class.getName()));
        } catch (ClassNotFoundException e16) {
            TPLogUtil.e(TAG, e16);
        }
    }

    private static <T extends Annotation> void checkFillMapValidity(Class<T> cls, Map<Number, Number> map, Map<Number, Number> map2, Class<?> cls2, Number number, Number number2) {
        if (map.containsKey(number2)) {
            throw new IllegalStateException(cls2.getName() + " \u914d\u7f6e\u4e86\u91cd\u590d\u7684\u6210\u5458\u53d8\u91cf\uff0c\u6ce8\u89e3=" + cls.getName() + " \u6210\u5458\u53d8\u91cf\u503c=" + number2 + " \u8bf7\u67e5\u627e\u4e00\u4e0b\u4f7f\u7528\u8fd9\u4e2a\u6ce8\u89e3@" + cls.getName() + "\u7684\u54ea\u4e24\u4e2a\u6210\u5458\u53d8\u91cf\u503c\u76f8\u7b49");
        }
        if (map2.containsKey(number)) {
            throw new IllegalStateException(cls2.getName() + " \u914d\u7f6e\u4e86\u91cd\u590d\u7684\u6ce8\u89e3\u503c\uff0c\u6ce8\u89e3=" + cls.getName() + " \u6210\u5458\u53d8\u91cf\u503c=" + number2 + " \u8bf7\u67e5\u627e\u4e00\u4e0b@" + cls.getName() + "(\u8fd9\u4e2a\u503c)\u5728\u54ea\u91cc\u91cd\u590d\u4e86");
        }
    }

    public static TPThumbPlayerUtils.OptionIdMapping convertToNativeOptionalId(@TPCommonEnum.TPOptionalId int i16) {
        SparseArray<TPThumbPlayerUtils.OptionIdMapping> sparseArray = sToNativeOptionalIdMap;
        if (sparseArray.size() == 0) {
            buildOptionalIdMap();
        }
        return sparseArray.get(i16, new TPThumbPlayerUtils.OptionIdMapping());
    }

    @TPCommonEnum.NativeSurfaceType
    public static int convertToNativeSurfaceType(@TPCommonEnum.TPSurfaceType int i16) throws ClassNotFoundException, SecurityException {
        TPNativeKeyMap.MapSurfaceType mapSurfaceType;
        try {
            Class<?> cls = Class.forName(ITPPlayer.class.getName());
            for (Field field : cls.getDeclaredFields()) {
                if (field.getType().toString().equals("int")) {
                    field.setAccessible(true);
                    if (i16 == field.getInt(cls) && (mapSurfaceType = (TPNativeKeyMap.MapSurfaceType) field.getAnnotation(TPNativeKeyMap.MapSurfaceType.class)) != null) {
                        return mapSurfaceType.value();
                    }
                }
            }
        } catch (ClassNotFoundException e16) {
            TPLogUtil.e(TAG, e16);
        } catch (IllegalAccessException e17) {
            TPLogUtil.e(TAG, e17);
        }
        TPLogUtil.w(TAG, "convertToNativeSurfaceType, player surface type is invalid(" + i16 + "), return unspecified instead");
        return 0;
    }

    public static <T extends Annotation> Set<Map.Entry<Number, Number>> getEntrySetOfToNativeMap(Class<T> cls) {
        return new HashSet(getMapForAnnotation(cls, true).entrySet());
    }

    public static <T extends Annotation> Set<Map.Entry<Number, Number>> getEntrySetOfToTPMap(Class<T> cls) {
        return new HashSet(getMapForAnnotation(cls, false).entrySet());
    }

    private static <T extends Annotation> Map<Number, Number> getMapForAnnotation(Class<T> cls, boolean z16) {
        String mapKey = getMapKey(cls, z16);
        Map<String, Map<Number, Number>> map = sNameToMap;
        Map<Number, Number> map2 = map.get(mapKey);
        if (map2 == null || map2.size() == 0) {
            buildBiDirectionMapForAnnotation(cls);
            map2 = map.get(mapKey);
        }
        if (((TPNativeKeyMap.SearchConfig) cls.getAnnotation(TPNativeKeyMap.SearchConfig.class)) == null) {
            throw new IllegalArgumentException(cls.getSimpleName().concat("has not SearchConfig annotation"));
        }
        if (map2 == null || map2.size() == 0) {
            throw new IllegalStateException(cls.getSimpleName().concat(" is null after buildBiDirectionMap"));
        }
        return map2;
    }

    private static <T extends Annotation> String getMapKey(Class<T> cls, boolean z16) {
        String canonicalName = cls.getCanonicalName();
        if (z16) {
            return canonicalName;
        }
        return canonicalName + REVERSE_MAP_NAME_SUFFIX;
    }

    public static String getOptionalIdName(int i16) {
        if (!sHasOptionalIdMapInit.get()) {
            buildOptionalIdMap();
        }
        return sOptionalIdKeyToNameMap.get(i16, "");
    }

    public static void init() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Class<?>[] declaredClasses = TPNativeKeyMap.class.getDeclaredClasses();
        TPLogUtil.i(TAG, "init BiDirectionMap for tp&native value");
        for (Class<?> cls : declaredClasses) {
            if (cls.isAnnotation() && Modifier.isPublic(cls.getModifiers()) && ((TPNativeKeyMap.SearchConfig) cls.getAnnotation(TPNativeKeyMap.SearchConfig.class)) != null) {
                buildBiDirectionMapForAnnotation(cls);
            }
        }
        TPLogUtil.i(TAG, "init cost time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
    }

    private static <T extends Annotation> void searchClassToFillMap(Class<T> cls) throws NoSuchMethodException, SecurityException {
        Annotation annotation;
        boolean z16;
        Number numberValueOf;
        Number number;
        int i16;
        boolean z17;
        boolean z18 = true;
        String mapKey = getMapKey(cls, true);
        Map<String, Map<Number, Number>> map = sNameToMap;
        Map<Number, Number> map2 = map.get(mapKey);
        String mapKey2 = getMapKey(cls, false);
        Map<Number, Number> map3 = map.get(mapKey2);
        if (map2 == null || map3 == null) {
            map2 = new HashMap<>();
            map.put(mapKey, map2);
            map3 = new HashMap<>();
            map.put(mapKey2, map3);
        }
        Map<Number, Number> map4 = map2;
        Map<Number, Number> map5 = map3;
        try {
            TPNativeKeyMap.SearchConfig searchConfig = (TPNativeKeyMap.SearchConfig) cls.getAnnotation(TPNativeKeyMap.SearchConfig.class);
            if (searchConfig == null) {
                throw new IllegalArgumentException(cls.getCanonicalName() + "has not SearchConfig annotation");
            }
            Class<?> clsSearchClass = searchConfig.searchClass();
            Field[] declaredFields = clsSearchClass.getDeclaredFields();
            int length = declaredFields.length;
            int i17 = 0;
            while (i17 < length) {
                Field field = declaredFields[i17];
                String str = "";
                Class<? extends Number> clsValueClass = searchConfig.valueClass();
                Class<? extends Number> cls2 = Integer.TYPE;
                if (clsValueClass == cls2) {
                    str = "int";
                } else if (searchConfig.valueClass() == Long.TYPE) {
                    str = "long";
                }
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException("\u4ee3\u7801\u8fd8\u6ca1\u5b9e\u73b0\u5bf9" + searchConfig.valueClass().getName() + "\u7684\u652f\u6301");
                }
                if (field.getType().toString().equals(str) && (annotation = field.getAnnotation(cls)) != null) {
                    field.setAccessible(z18);
                    int i18 = i17;
                    Method declaredMethod = cls.getDeclaredMethod("value", new Class[0]);
                    z18 = true;
                    declaredMethod.setAccessible(true);
                    if (searchConfig.valueClass() == cls2) {
                        Integer num = (Integer) declaredMethod.invoke(annotation, new Object[0]);
                        numberValueOf = Integer.valueOf(field.getInt(clsSearchClass));
                        number = num;
                        z16 = false;
                    } else {
                        if (searchConfig.valueClass() != Long.TYPE) {
                            throw new IllegalArgumentException("\u4ee3\u7801\u8fd8\u6ca1\u5b9e\u73b0\u5bf9" + searchConfig.valueClass().getName() + "\u7684\u652f\u6301");
                        }
                        z16 = false;
                        Long l16 = (Long) declaredMethod.invoke(annotation, new Object[0]);
                        numberValueOf = Long.valueOf(field.getLong(clsSearchClass));
                        number = l16;
                    }
                    Number number2 = number;
                    i16 = i18;
                    z17 = z16;
                    checkFillMapValidity(cls, map4, map5, clsSearchClass, number2, numberValueOf);
                    map4.put(numberValueOf, number2);
                    map5.put(number2, numberValueOf);
                } else {
                    i16 = i17;
                    z17 = false;
                }
                i17 = i16 + 1;
            }
        } catch (IllegalAccessException e16) {
            TPLogUtil.e(TAG, e16);
        } catch (NoSuchMethodException e17) {
            TPLogUtil.e(TAG, e17);
            throw new IllegalStateException("com.tencent.thumbplayer.adapter.strategy.utils.TPNativeKeyMap\u4e0b\u6240\u6709\u5143\u7d20\u9700\u8981\u52a0\u5230\u6df7\u6dc6\u4e2d, \u5e76\u4e14\u6bcf\u4e2aMapXXX\u6ce8\u89e3\u9700\u8981\u6709value\u65b9\u6cd5");
        } catch (InvocationTargetException e18) {
            TPLogUtil.e(TAG, e18);
        }
    }

    public static <T extends Annotation> int toNativeIntValue(Class<T> cls, int i16) {
        Map<Number, Number> mapForAnnotation = getMapForAnnotation(cls, true);
        if (mapForAnnotation.containsKey(Integer.valueOf(i16))) {
            return mapForAnnotation.get(Integer.valueOf(i16)).intValue();
        }
        TPLogUtil.e(TAG, "toNativeValue, tpValue=" + i16 + "return default value, clazz" + cls);
        return (int) ((TPNativeKeyMap.SearchConfig) cls.getAnnotation(TPNativeKeyMap.SearchConfig.class)).nativeDefValue();
    }

    public static <T extends Annotation> long toNativeLongValue(Class<T> cls, long j16) {
        Map<Number, Number> mapForAnnotation = getMapForAnnotation(cls, true);
        if (mapForAnnotation.containsKey(Long.valueOf(j16))) {
            return mapForAnnotation.get(Long.valueOf(j16)).longValue();
        }
        TPLogUtil.e(TAG, "toNativeValue, tpValue=" + j16 + "return default value, clazz" + cls);
        return ((TPNativeKeyMap.SearchConfig) cls.getAnnotation(TPNativeKeyMap.SearchConfig.class)).nativeDefValue();
    }

    public static <T extends Annotation> int toTPIntValue(Class<T> cls, int i16) {
        Map<Number, Number> mapForAnnotation = getMapForAnnotation(cls, false);
        if (mapForAnnotation.containsKey(Integer.valueOf(i16))) {
            return mapForAnnotation.get(Integer.valueOf(i16)).intValue();
        }
        TPLogUtil.i(TAG, "toTPValue, nativeValue=" + i16 + "return default value, clazz" + cls);
        return (int) ((TPNativeKeyMap.SearchConfig) cls.getAnnotation(TPNativeKeyMap.SearchConfig.class)).tpDefValue();
    }

    public static <T extends Annotation> long toTPLongValue(Class<T> cls, long j16) {
        Map<Number, Number> mapForAnnotation = getMapForAnnotation(cls, false);
        if (mapForAnnotation.containsKey(Long.valueOf(j16))) {
            return mapForAnnotation.get(Long.valueOf(j16)).longValue();
        }
        TPLogUtil.i(TAG, "toTPValue, nativeValue=" + j16 + "return default value, clazz" + cls);
        return ((TPNativeKeyMap.SearchConfig) cls.getAnnotation(TPNativeKeyMap.SearchConfig.class)).tpDefValue();
    }
}
