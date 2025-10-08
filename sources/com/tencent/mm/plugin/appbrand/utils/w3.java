package com.tencent.mm.plugin.appbrand.utils;

import com.tencent.mm.sdk.platformtools.x8;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class w3 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f85350a;

    static {
        IdentityHashMap identityHashMap = new IdentityHashMap(8);
        f85350a = identityHashMap;
        identityHashMap.put(Boolean.class, Boolean.TYPE);
        identityHashMap.put(Byte.class, Byte.TYPE);
        identityHashMap.put(Character.class, Character.TYPE);
        identityHashMap.put(Double.class, Double.TYPE);
        identityHashMap.put(Float.class, Float.TYPE);
        identityHashMap.put(Integer.class, Integer.TYPE);
        identityHashMap.put(Long.class, Long.TYPE);
        identityHashMap.put(Short.class, Short.TYPE);
        identityHashMap.put(Void.class, Void.TYPE);
        identityHashMap.put(String.class, null);
        identityHashMap.put(Map[].class, null);
    }

    public static Map a(int i16, Object obj) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        HashMap map = new HashMap();
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        int length = declaredFields.length;
        int i17 = 0;
        while (true) {
            Object objA = null;
            if (i17 >= length) {
                ue.f.d(map);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ObjToMapUtil", new JSONObject(map).toString(), null);
                return map;
            }
            Field field = declaredFields[i17];
            boolean z16 = true;
            field.setAccessible(true);
            String name = field.getName();
            if (i16 == 1 && !x8.K0(name)) {
                int length2 = name.length();
                StringBuilder sb6 = new StringBuilder(length2);
                boolean z17 = false;
                for (int i18 = 0; i18 < length2; i18++) {
                    char cCharAt = name.charAt(i18);
                    if (cCharAt == '_') {
                        z17 = true;
                    } else if (z17) {
                        sb6.append(Character.toUpperCase(cCharAt));
                        z17 = false;
                    } else {
                        sb6.append(cCharAt);
                    }
                }
                name = sb6.toString();
            }
            try {
                objA = field.get(obj);
            } catch (IllegalAccessException unused) {
            }
            if (objA == null) {
                objA = "";
            } else if (objA instanceof List) {
                List list = (List) objA;
                int size = list.size();
                Map[] mapArr = new Map[size];
                for (int i19 = 0; i19 < size; i19++) {
                    mapArr[i19] = a(i16, list.get(i19));
                }
                objA = mapArr;
            }
            if (!objA.getClass().isPrimitive()) {
                if (!((IdentityHashMap) f85350a).containsKey(objA.getClass())) {
                    z16 = false;
                }
            }
            if (!z16) {
                objA = a(i16, objA);
            }
            map.put(name, objA);
            i17++;
        }
    }
}
