package com.tencent.mm.plugin.finder.assist;

/* loaded from: classes2.dex */
public final class h2 {

    /* renamed from: a */
    public final com.tencent.mm.sdk.platformtools.u2 f96712a;

    public h2(int i16) {
        this.f96712a = new com.tencent.mm.sdk.platformtools.u2(i16);
    }

    public static void a(h2 h2Var, long j16, String taskID, di5.a taskBlock, i2 mode, th5.l coroutineContext, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            taskID = "FinderDebouncedTask";
        }
        if ((i16 & 8) != 0) {
            mode = i2.f96752d;
        }
        if ((i16 & 16) != 0) {
            coroutineContext = kotlinx.coroutines.p1.f293214a;
        }
        h2Var.getClass();
        kotlin.jvm.internal.o.g(taskID, "taskID");
        kotlin.jvm.internal.o.g(taskBlock, "taskBlock");
        kotlin.jvm.internal.o.g(mode, "mode");
        kotlin.jvm.internal.o.g(coroutineContext, "coroutineContext");
        com.tencent.mm.sdk.platformtools.u2 u2Var = h2Var.f96712a;
        f2 f2Var = (f2) u2Var.get(taskID);
        if (f2Var == null) {
            f2Var = new f2(j16, mode, coroutineContext);
            u2Var.put(taskID, f2Var);
        }
        g2 g2Var = new g2(taskID, taskBlock);
        int iOrdinal = f2Var.f96670b.ordinal();
        if (iOrdinal == 0) {
            kotlinx.coroutines.q2 q2Var = f2Var.f96672d;
            if (q2Var != null) {
                kotlinx.coroutines.o2.a(q2Var, null, 1, null);
            }
            f2Var.f96672d = kotlinx.coroutines.l.d(kotlinx.coroutines.y0.a(f2Var.f96671c), null, null, new e2(f2Var, g2Var, null), 3, null);
            return;
        }
        if (iOrdinal != 1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f2Var.f96673e >= f2Var.f96669a) {
            f2Var.f96673e = jCurrentTimeMillis;
            g2Var.invoke();
        }
    }
}
