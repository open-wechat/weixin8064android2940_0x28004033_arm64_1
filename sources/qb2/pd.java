package qb2;

import android.os.Looper;

/* loaded from: classes11.dex */
public final class pd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final pd f334803d = new pd();

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("live_exception_monitor");
        ((com.tencent.mm.feature.performance.c2) ((c70.h3) bv4.n0.c(c70.h3.class))).getClass();
        r4VarM.putInt("PARAM_THREAD_CNT_IN_PROCESS", com.tencent.mm.plugin.performance.watchdogs.a1.b());
        ((com.tencent.mm.feature.performance.c2) ((c70.h3) bv4.n0.c(c70.h3.class))).getClass();
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        r4VarM.putInt("PARAM_THREAD_CNT_IN_JAVA", threadGroup == null ? -1 : threadGroup.enumerate(new Thread[threadGroup.activeCount() * 2]));
        ((com.tencent.mm.feature.performance.c2) ((c70.h3) bv4.n0.c(c70.h3.class))).getClass();
        String string = com.tencent.mm.plugin.performance.watchdogs.b0.A.h(false, 4).toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        r4VarM.putString("PARAM_MEM_INFO", wk5.i0.r(string, ",", ";", false));
        Integer numD0 = md2.k4.f304092a.d0();
        if (numD0 != null) {
            r4VarM.putInt("PARAM_LIVING_BATTERY", numD0.intValue());
        }
    }
}
