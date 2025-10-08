package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.e2;

/* loaded from: classes7.dex */
public final class w implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ f0 f280024d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.q0 f280025e;

    public w(f0 f0Var, com.tencent.wechat.aff.affroam.q0 q0Var) {
        this.f280024d = f0Var;
        this.f280025e = q0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        long j16;
        long j17;
        long j18;
        f0 f0Var = this.f280024d;
        com.tencent.wechat.aff.affroam.u uVar = f0Var.f279942a.f202443g;
        int i16 = uVar != null ? uVar.f202603d : 0;
        com.tencent.wechat.aff.affroam.q0 q0Var = this.f280025e;
        if (q0Var.f202562d > 2) {
            e2 e2Var = f0Var.f279946e;
            kotlin.jvm.internal.o.d(e2Var);
            com.tencent.wechat.aff.affroam.s0 s0VarC = e2Var.c();
            j16 = s0VarC.f202583e;
            j18 = s0VarC.f202584f;
            j17 = (1000 * j16) / (1 + j18);
        } else {
            j16 = 0;
            j17 = 0;
            j18 = 0;
        }
        StringBuilder sb6 = new StringBuilder("report31328 ROAM_REPORT_KV, type = ");
        e2 e2Var2 = f0Var.f279946e;
        kotlin.jvm.internal.o.d(e2Var2);
        sb6.append(e2Var2.a().f202543p.f202573d);
        sb6.append(", state = ");
        sb6.append(q0Var);
        sb6.append(", deviceType = ");
        sb6.append(i16);
        sb6.append(", avgSpeed = ");
        sb6.append(j17);
        sb6.append(", transferredSize = ");
        sb6.append(j16);
        sb6.append(", elapsedTime = ");
        sb6.append(j18);
        m2.j("MicroMsg.BaseRoamTask", sb6.toString(), null);
        ql3.f fVar = ql3.f.INSTANCE;
        e2 e2Var3 = f0Var.f279946e;
        kotlin.jvm.internal.o.d(e2Var3);
        fVar.c(31328, 1, Integer.valueOf(e2Var3.a().f202543p.f202573d), Integer.valueOf(i16), Long.valueOf(j18), Long.valueOf(j16), Long.valueOf(j17), Integer.valueOf(q0Var.f202562d));
    }
}
