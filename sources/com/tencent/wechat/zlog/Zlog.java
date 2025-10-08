package com.tencent.wechat.zlog;

import com.tencent.cso.CsoLoader;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class Zlog {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f204088a = 0;

    static {
        new AtomicBoolean(false);
        ArrayList arrayList = new ArrayList();
        arrayList.add("zlog_binding");
        Object obj = new Object();
        Collections.reverse(arrayList);
        a.d(obj, arrayList.toArray(), "com/tencent/wechat/zlog/Zlog", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        CsoLoader.e((String) arrayList.get(0));
        a.f(obj, "com/tencent/wechat/zlog/Zlog", "<clinit>", "()V", "java/lang/System_EXEC_", "loadLibrary", "(Ljava/lang/String;)V");
        zlogw_jni_get_level();
    }

    private static native void zlogw_jni_flush();

    private static native int zlogw_jni_get_level();

    private static native void zlogw_jni_init(ZlogConfig zlogConfig);

    private static native boolean zlogw_jni_is_console_enabled();

    private static native void zlogw_jni_print(long j16, int i16, String str, String str2, String str3, int i17, String str4);

    private static native void zlogw_jni_set_auto_flush(boolean z16);

    private static native void zlogw_jni_set_auto_flush_interval(int i16);

    private static native void zlogw_jni_set_console_enabled(boolean z16);

    private static native void zlogw_jni_set_level(int i16);
}
