package com.tencent.mm.plugin.crashfix.jni;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import com.tencent.cso.CsoLoader;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.sdk.platformtools.m2;
import cq1.d;
import ie0.a;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Executable;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import je0.c;

/* loaded from: classes6.dex */
public class BitmapReleaseImmediately {
    private static final int MAX_FIND_CNT = 1000;
    private static final String TAG = "BitmapReleaseImmediately";
    private static Field bitmapmNativePtr;
    private static Method cleanerClean;
    private static Field cleanerFirst;
    private static Field cleanerNext;
    private static Field cleanerPrev;
    private static Method getNativeInstanceMethod;
    private static boolean isHookSucc;
    private static Map<Long, WeakReference<Bitmap>> map;
    private static Method referenceGetReferent;
    private byte _hellAccFlag_;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add("systemcrashprotect");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/crashfix/jni/BitmapReleaseImmediately", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/mm/plugin/crashfix/jni/BitmapReleaseImmediately", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        getNativeInstanceMethod = null;
        map = new ConcurrentHashMap();
        isHookSucc = false;
    }

    public static void fastRelease(long j16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        WeakReference<Bitmap> weakReferenceRemove;
        Bitmap bitmap;
        if (!isHookSucc || (weakReferenceRemove = map.remove(Long.valueOf(j16))) == null || (bitmap = weakReferenceRemove.get()) == null) {
            return;
        }
        try {
            Object obj = cleanerFirst.get(null);
            Object obj2 = obj;
            int i16 = 0;
            while (true) {
                Object objInvoke = referenceGetReferent.invoke(obj2, new Object[0]);
                if (!(objInvoke instanceof Bitmap) || objInvoke != bitmap) {
                    obj2 = cleanerNext.get(obj2);
                    if (obj2 == obj) {
                        break;
                    }
                    i16++;
                    if (i16 >= 1000) {
                        Object[] objArr = new Object[0];
                        if (d.f205265a != null) {
                            m2.e(TAG, "what???", objArr);
                        }
                    }
                } else {
                    d.a(TAG, "find it %d! clean!", Integer.valueOf(objInvoke.hashCode()));
                    cleanerClean.invoke(obj2, new Object[0]);
                    bitmapmNativePtr.setLong(bitmap, 0L);
                    break;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static native void hook(int i16, Method method, Method method2, Method method3, Method method4);

    public static native void hook11(int i16, Method method, Method method2, Method method3, long j16);

    private static boolean init() throws SecurityException, ClassNotFoundException {
        Bitmap.Config config = Bitmap.Config.ALPHA_8;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(1);
        arrayList.add(1);
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/crashfix/jni/BitmapReleaseImmediately", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/crashfix/jni/BitmapReleaseImmediately", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        bitmapCreateBitmap.recycle();
        try {
            Field fieldReflectField = reflectField(Bitmap.class, "mNativePtr");
            bitmapmNativePtr = fieldReflectField;
            fieldReflectField.setAccessible(true);
            Class<?> cls = Class.forName("sun.misc.Cleaner");
            Field fieldReflectField2 = reflectField(cls, "first");
            cleanerFirst = fieldReflectField2;
            fieldReflectField2.setAccessible(true);
            Field fieldReflectField3 = reflectField(cls, "next");
            cleanerNext = fieldReflectField3;
            fieldReflectField3.setAccessible(true);
            Field fieldReflectField4 = reflectField(cls, "prev");
            cleanerPrev = fieldReflectField4;
            fieldReflectField4.setAccessible(true);
            Method methodReflectMethod = reflectMethod(cls, "clean", new Class[0]);
            cleanerClean = methodReflectMethod;
            methodReflectMethod.setAccessible(true);
            Method methodReflectMethod2 = reflectMethod(Reference.class, "getReferent", new Class[0]);
            referenceGetReferent = methodReflectMethod2;
            methodReflectMethod2.setAccessible(true);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static void recordBitmapPtr(Object obj) {
        if (isHookSucc) {
            try {
                if (getNativeInstanceMethod == null) {
                    getNativeInstanceMethod = reflectMethod(Bitmap.class, "getNativeInstance", new Class[0]);
                }
                if (obj instanceof Bitmap) {
                    long jLongValue = ((Long) getNativeInstanceMethod.invoke(obj, new Object[0])).longValue();
                    if (jLongValue != 0) {
                        map.put(Long.valueOf(jLongValue), new WeakReference<>((Bitmap) obj));
                    }
                }
            } catch (Exception e16) {
                if (d.f205265a != null) {
                    m2.e(TAG, e16.getStackTrace().toString(), null);
                }
            }
        }
    }

    private static Field reflectField(Class cls, String str) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredField", String.class);
        declaredMethod.setAccessible(true);
        return (Field) declaredMethod.invoke(cls, str);
    }

    private static Method reflectMethod(Class cls, Object... objArr) throws NoSuchMethodException, SecurityException {
        Method declaredMethod = Class.class.getDeclaredMethod("getDeclaredMethod", String.class, Class[].class);
        declaredMethod.setAccessible(true);
        return (Method) declaredMethod.invoke(cls, objArr);
    }

    public static void work() throws NoSuchMethodException, SecurityException {
        Method methodReflectMethod;
        Method methodReflectMethod2;
        try {
            if (!init()) {
                isHookSucc = false;
                return;
            }
            Class cls = Long.TYPE;
            Method methodReflectMethod3 = reflectMethod(Bitmap.class, "nativeRecycle", new Class[]{cls});
            Method methodReflectMethod4 = reflectMethod(Bitmap.class, "nativeHasAlpha", new Class[]{cls});
            int i16 = Build.VERSION.SDK_INT;
            if (i16 < 26 || i16 >= 29) {
                methodReflectMethod = null;
            } else {
                Class cls2 = Integer.TYPE;
                methodReflectMethod = reflectMethod(Bitmap.class, "nativeCreate", new Class[]{int[].class, cls2, cls2, cls2, cls2, cls2, Boolean.TYPE, float[].class, ColorSpace.Rgb.TransferParameters.class});
            }
            if (i16 < 29 || i16 > 30) {
                methodReflectMethod2 = methodReflectMethod;
            } else {
                Class cls3 = Integer.TYPE;
                methodReflectMethod2 = reflectMethod(Bitmap.class, "nativeCreate", new Class[]{int[].class, cls3, cls3, cls3, cls3, cls3, Boolean.TYPE, cls});
            }
            if (i16 >= 30) {
                d.a(TAG, ">= 30", new Object[0]);
                Field fieldReflectField = reflectField(Executable.class, "artMethod");
                fieldReflectField.setAccessible(true);
                hook11(i16, methodReflectMethod2, methodReflectMethod3, methodReflectMethod4, ((Long) fieldReflectField.get(reflectMethod(BitmapReleaseImmediately.class, "hook11", new Class[]{Integer.TYPE, Method.class, Method.class, Method.class, cls}))).longValue());
            } else {
                d.a(TAG, "< 30", new Object[0]);
                hook(i16, methodReflectMethod2, methodReflectMethod3, methodReflectMethod4, reflectMethod(BitmapReleaseImmediately.class, "hook", new Class[]{Integer.TYPE, Method.class, Method.class, Method.class, Method.class}));
            }
            isHookSucc = true;
            d.a(TAG, "succ", new Object[0]);
        } catch (Exception e16) {
            if (d.f205265a != null) {
                m2.e(TAG, e16.getStackTrace().toString(), null);
            }
            isHookSucc = false;
        }
    }
}
