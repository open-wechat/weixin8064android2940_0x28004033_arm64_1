package com.tencent.map.geolocation.sapp;

import android.content.Context;
import android.os.Looper;
import android.util.Pair;
import c.t.m.sapp.c.e;
import c.t.m.sapp.c.f;
import c.t.m.sapp.c.i;
import c.t.m.sapp.c.q;
import com.tencent.cso.CsoLoader;
import com.tencent.map.geolocation.sapp.databus.DataBusNativeInterface;
import dalvik.system.DexClassLoader;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes11.dex */
public final class TencentLocationManager {
    public static final int COORDINATE_TYPE_GCJ02 = 1;
    public static final int COORDINATE_TYPE_WGS84 = 0;
    private static final boolean DEBUG = false;
    private static final String TAG = "TencentLocationManager";
    public static final String TYPE_OAID = "oaId";
    public static final String TYPE_QIMEI = "qImei";
    private static Context mContext;
    private static Pair<String, String> mPair;
    private static Class mProxyClass;
    private static Object mProxyObj;
    private static TencentLocationManager sInstance;
    private int mInitStatus;
    private final byte[] mLock = new byte[0];

    private TencentLocationManager(Context context, Pair<String, String> pair) {
        Pair<String, String> pair2;
        this.mInitStatus = 0;
        if (TencentLocationManagerOptions.isLoadLibraryEnabled()) {
            try {
                CsoLoader.e("tencentlocsapp");
            } catch (Throwable th6) {
                i.a("libtencentloc", th6);
                this.mInitStatus = 3;
                return;
            }
        }
        mContext = context;
        q.a(context, pair);
        e.a(context).c();
        for (int i16 = 0; i16 < 3; i16++) {
            if ((pair != null || (pair2 = mPair) == null) ? a(context, pair, i16) : a(context, pair2, i16)) {
                DataBusNativeInterface.init(context);
                return;
            }
        }
    }

    private boolean a(Context context, Pair<String, String> pair, int i16) {
        if (i16 > 0) {
            q.a(q.c(context));
            q.a(q.h(context));
            q.a();
            f.a(context).c();
        }
        try {
            DexClassLoader dexClassLoaderA = f.a(context).a();
            if (dexClassLoaderA == null) {
                i.a("class loader is null," + i16);
                e.b().a("LMI", "41");
                this.mInitStatus = 4;
                return false;
            }
            Class<?> clsLoadClass = dexClassLoaderA.loadClass("com.tencent.map.geolocation.sapp.proxy.TencentLocationManagerProxy");
            mProxyClass = clsLoadClass;
            if (pair != null) {
                mProxyObj = clsLoadClass.getConstructor(Context.class, Pair.class).newInstance(context, pair);
            } else {
                mProxyObj = clsLoadClass.getConstructor(Context.class).newInstance(context);
            }
            if (mProxyObj != null) {
                e.b().a("LMI", "0," + i16);
                return true;
            }
            this.mInitStatus = 4;
            i.a("Mgr init failed," + i16);
            e.b().a("LMI", "42," + i16);
            return false;
        } catch (Throwable th6) {
            this.mInitStatus = 5;
            i.a("initLocManager", th6);
            e.b().a("LMI", "5" + th6.toString());
            return false;
        }
    }

    public static synchronized TencentLocationManager getInstance(Context context) {
        if (sInstance == null) {
            if (context == null) {
                throw new NullPointerException("context is null");
            }
            if (context.getApplicationContext() == null) {
                throw new NullPointerException("application context is null");
            }
            System.currentTimeMillis();
            sInstance = new TencentLocationManager(context.getApplicationContext(), null);
        }
        return sInstance;
    }

    private static boolean isOtherIdIllegal(String str) {
        return str.matches("^[a-z0-9A-Z]{6,32}$");
    }

    public static void setDeviceID(Pair<String, String> pair) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (pair == null) {
            throw new IllegalArgumentException("deviceID is null!");
        }
        if (!((String) pair.first).equals(TYPE_QIMEI) && !((String) pair.first).equals(TYPE_OAID) && !isOtherIdIllegal((String) pair.first)) {
            throw new IllegalArgumentException("your deviceID is illegal!");
        }
        try {
            Object obj = pair.first;
            if (obj != null && pair.second != null) {
                if (((String) obj).equals(TYPE_QIMEI) || ((String) pair.first).equals(TYPE_OAID)) {
                    if (mContext == null) {
                        mPair = pair;
                        return;
                    }
                    Class cls = mProxyClass;
                    if (cls != null) {
                        Method declaredMethod = cls.getDeclaredMethod("uploadLimeiInfo", Context.class, Pair.class);
                        declaredMethod.setAccessible(true);
                        Object obj2 = mProxyObj;
                        if (obj2 != null) {
                            declaredMethod.invoke(obj2, mContext, pair);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public String getBuild() {
        try {
            return (String) mProxyClass.getDeclaredMethod("getBuild", new Class[0]).invoke(mProxyObj, new Object[0]);
        } catch (Throwable unused) {
            return "error";
        }
    }

    public int getCoordinateType() {
        try {
            return ((Integer) mProxyClass.getDeclaredMethod("getCoordinateType", new Class[0]).invoke(mProxyObj, new Object[0])).intValue();
        } catch (Throwable unused) {
            return -1;
        }
    }

    public int getIndoorStatus() {
        try {
            return ((Integer) mProxyClass.getDeclaredMethod("getIndoorStatus", new Class[0]).invoke(mProxyObj, new Object[0])).intValue();
        } catch (Throwable unused) {
            return -2;
        }
    }

    public TencentLocation getLastKnownLocation() {
        try {
            return (TencentLocation) mProxyClass.getDeclaredMethod("getLastKnownLocation", new Class[0]).invoke(mProxyObj, new Object[0]);
        } catch (Throwable unused) {
            return null;
        }
    }

    public String getVersion() {
        try {
            return (String) mProxyClass.getDeclaredMethod("getVersion", new Class[0]).invoke(mProxyObj, new Object[0]);
        } catch (Throwable unused) {
            return "error";
        }
    }

    public void removeUpdates(TencentLocationListener tencentLocationListener) {
        synchronized (this.mLock) {
            try {
                mProxyClass.getDeclaredMethod("removeUpdates", TencentLocationListener.class).invoke(mProxyObj, tencentLocationListener);
                e.b().d();
            } catch (Throwable unused) {
            }
        }
    }

    public int requestLocationUpdates(TencentLocationRequest tencentLocationRequest, TencentLocationListener tencentLocationListener) {
        int i16 = this.mInitStatus;
        if (i16 > 0) {
            return i16;
        }
        try {
            return ((Integer) mProxyClass.getDeclaredMethod("requestLocationUpdates", TencentLocationRequest.class, TencentLocationListener.class).invoke(mProxyObj, tencentLocationRequest, tencentLocationListener)).intValue();
        } catch (Throwable th6) {
            i.a("reqLocUpdates error. ", th6);
            return 5;
        }
    }

    public int requestSingleFreshLocation(TencentLocationRequest tencentLocationRequest, TencentLocationListener tencentLocationListener, Looper looper, boolean z16) {
        int iIntValue;
        if (tencentLocationListener == null) {
            throw new NullPointerException("listener is null");
        }
        if (looper == null) {
            throw new NullPointerException("looper is null");
        }
        int i16 = this.mInitStatus;
        if (i16 > 0) {
            return i16;
        }
        synchronized (this.mLock) {
            try {
                iIntValue = ((Integer) mProxyClass.getDeclaredMethod("requestSingleFreshLocation", TencentLocationRequest.class, TencentLocationListener.class, Looper.class, Boolean.TYPE).invoke(mProxyObj, tencentLocationRequest, tencentLocationListener, looper, Boolean.valueOf(z16))).intValue();
            } catch (Throwable th6) {
                i.a("reqSigLoc error. ", th6);
                return 5;
            }
        }
        return iIntValue;
    }

    public void setCoordinateType(int i16) {
        try {
            if (i16 != 1 && i16 != 0) {
                throw new IllegalArgumentException("unknown coordinate type: " + i16);
            }
            synchronized (this.mLock) {
                try {
                    mProxyClass.getDeclaredMethod("setCoordinateType", Integer.TYPE).invoke(mProxyObj, Integer.valueOf(i16));
                } catch (Throwable unused) {
                }
            }
        } catch (Exception unused2) {
        }
    }

    public boolean startIndoorLocation() {
        try {
            return ((Boolean) mProxyClass.getDeclaredMethod("startIndoorLocation", new Class[0]).invoke(mProxyObj, new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean stopIndoorLocation() {
        try {
            return ((Boolean) mProxyClass.getDeclaredMethod("stopIndoorLocation", new Class[0]).invoke(mProxyObj, new Object[0])).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public int requestLocationUpdates(TencentLocationRequest tencentLocationRequest, TencentLocationListener tencentLocationListener, Looper looper) {
        int iIntValue;
        System.currentTimeMillis();
        if (tencentLocationRequest == null) {
            throw new NullPointerException("request is null");
        }
        if (tencentLocationListener == null) {
            throw new NullPointerException("listener is null");
        }
        if (looper != null) {
            int i16 = this.mInitStatus;
            if (i16 > 0) {
                return i16;
            }
            synchronized (this.mLock) {
                try {
                    Integer num = (Integer) mProxyClass.getDeclaredMethod("requestLocationUpdates", TencentLocationRequest.class, TencentLocationListener.class, Looper.class).invoke(mProxyObj, tencentLocationRequest, tencentLocationListener, looper);
                    e.b().a("RLU", num.toString());
                    iIntValue = num.intValue();
                } catch (Throwable th6) {
                    e.b().a("RLU", "5," + th6.toString());
                    i.a("reqLocUpdates looper error. ", th6);
                    return 5;
                }
            }
            return iIntValue;
        }
        throw new NullPointerException("looper is null");
    }

    public static synchronized TencentLocationManager getInstance(Context context, Pair<String, String> pair) {
        if (sInstance == null) {
            if (context != null) {
                if (context.getApplicationContext() != null) {
                    System.currentTimeMillis();
                    sInstance = new TencentLocationManager(context.getApplicationContext(), pair);
                } else {
                    throw new NullPointerException("application context is null");
                }
            } else {
                throw new NullPointerException("context is null");
            }
        }
        return sInstance;
    }

    public int requestSingleFreshLocation(TencentLocationRequest tencentLocationRequest, TencentLocationListener tencentLocationListener, Looper looper) {
        return requestSingleFreshLocation(tencentLocationRequest, tencentLocationListener, looper, false);
    }
}
