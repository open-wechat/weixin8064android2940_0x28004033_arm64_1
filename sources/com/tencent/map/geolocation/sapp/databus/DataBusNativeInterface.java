package com.tencent.map.geolocation.sapp.databus;

import android.content.Context;
import c.t.m.sapp.c.e;
import c.t.m.sapp.c.f;
import c.t.m.sapp.c.i;
import dalvik.system.DexClassLoader;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes11.dex */
public class DataBusNativeInterface {
    private static final String TAG = "DataBusNInt";
    private static boolean isInited;
    private static Class mProxyClass;

    private static void doInit(Context context) {
        DexClassLoader dexClassLoaderA = f.a(context).a();
        if (dexClassLoaderA == null) {
            i.a("LMI,DataBus 41");
            e.b().a("LMI", "DataBus 41");
        } else {
            mProxyClass = dexClassLoaderA.loadClass("com.tencent.map.geolocation.sapp.proxy.DataBusProxy");
            i.a("LMI,DataBus 0");
            e.b().a("LMI", "DataBus 0");
            isInited = true;
        }
    }

    public static String getCommValueByJni(int i16, String str, String str2) {
        Class cls;
        if (isInited && (cls = mProxyClass) != null) {
            try {
                return (String) cls.getDeclaredMethod("getCommValueByJni", Integer.TYPE, String.class, String.class).invoke(null, Integer.valueOf(i16), str, str2);
            } catch (Exception unused) {
            }
        }
        return "";
    }

    public static void init(Context context) {
        try {
            doInit(context);
        } catch (Throwable unused) {
        }
    }

    public static void logCallbackFromJni(int i16, String str, String str2) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class cls;
        if (!isInited || (cls = mProxyClass) == null) {
            return;
        }
        try {
            cls.getDeclaredMethod("logCallbackFromJni", Integer.TYPE, String.class, String.class).invoke(null, Integer.valueOf(i16), str, str2);
        } catch (Exception unused) {
        }
    }

    public static void notifyListenersByJni(int i16, byte[] bArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class cls;
        if (!isInited || (cls = mProxyClass) == null) {
            return;
        }
        try {
            cls.getDeclaredMethod("notifyListenersByJni", Integer.TYPE, byte[].class).invoke(null, Integer.valueOf(i16), bArr);
        } catch (Exception unused) {
        }
    }
}
