package com.tencent.mm.plugin.crashfix.jni;

import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.tencent.cso.CsoLoader;
import com.tencent.midas.data.APMidasPluginInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import cq1.a;
import cq1.b;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public class BinderProxyTransactNativeHook {
    private static long BAD_BINDER_TIME_OUT = 1000;
    private static final int IDKEY_BAD_BINDER_MONITOR = 1435;
    private static final int ID_CLIENT_1S_KEY = 1;
    private static final int ID_KV_BAD_BINDER_MONITOR = 20494;
    private static final int ID_SERVER_1S_KEY = 2;
    private static final String TAG = "MicroMsg.BadBinder";
    private static HandlerThread mBadBinderCheckHandlerThread;
    private static Handler mH;
    private byte _hellAccFlag_;

    public static native void calculateOffset();

    public static Object execTransactBegin(Class cls, int i16) {
        a aVar = new a(cls, i16);
        mH.postDelayed(aVar, BAD_BINDER_TIME_OUT);
        return aVar;
    }

    public static void execTransactEnd(Object obj) {
        a aVar = (a) obj;
        mH.removeCallbacks(aVar);
        long jCurrentTimeMillis = System.currentTimeMillis() - aVar.f205262e;
        if (jCurrentTimeMillis > BAD_BINDER_TIME_OUT) {
            g0 g0Var = g0.INSTANCE;
            g0Var.B(1435L, 2L, 1L);
            StringBuilder sb6 = new StringBuilder();
            Class cls = aVar.f205261d;
            sb6.append(cls.getName());
            sb6.append("#");
            sb6.append(cls.getGenericSuperclass());
            sb6.append("#");
            sb6.append(aVar.f205263f);
            String string = sb6.toString();
            m2.e(TAG, aVar.hashCode() + "#exec_cost#" + jCurrentTimeMillis + "#" + string, null);
            g0Var.c(ID_KV_BAD_BINDER_MONITOR, string, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public static native void hook(Method method, Method method2);

    public static void init() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("systemcrashprotect");
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/crashfix/jni/BinderProxyTransactNativeHook", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        ie0.a.f(obj, "com/tencent/mm/plugin/crashfix/jni/BinderProxyTransactNativeHook", APMidasPluginInfo.LAUNCH_INTERFACE_INIT, "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        HandlerThread handlerThread = new HandlerThread("BadBinder");
        mBadBinderCheckHandlerThread = handlerThread;
        handlerThread.start();
        mH = new Handler(mBadBinderCheckHandlerThread.getLooper());
    }

    public static Object onTransactNativeBegin() {
        b bVar = new b();
        mH.postDelayed(bVar, BAD_BINDER_TIME_OUT);
        return bVar;
    }

    public static void onTransactNativeEnd(Object obj) {
        b bVar = (b) obj;
        mH.removeCallbacks(bVar);
        long jCurrentTimeMillis = System.currentTimeMillis() - bVar.f205264d;
        if (jCurrentTimeMillis > BAD_BINDER_TIME_OUT) {
            g0.INSTANCE.B(1435L, 1L, 1L);
            StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
            String string = "";
            if (stackTrace != null) {
                for (int i16 = 0; i16 < stackTrace.length; i16++) {
                    string = TextUtils.isEmpty(string) ? stackTrace[i16].toString() : string + "\n" + stackTrace[i16].toString();
                }
            }
            m2.e(TAG, bVar.hashCode() + "#send_cost#" + jCurrentTimeMillis + "#" + string, null);
        }
    }
}
