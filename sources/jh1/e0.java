package jh1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.aff.affroam.c2;

/* loaded from: classes7.dex */
public final class e0 implements c2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f0 f279937a;

    public e0(f0 f0Var) {
        this.f279937a = f0Var;
    }

    @Override // com.tencent.wechat.aff.affroam.c2
    public final void complete(int i16) {
        i0 i0VarA;
        m2.j("MicroMsg.BaseRoamTask", "[!] Task stop ret = " + i16 + ", pkgId=" + this.f279937a.f279950i, null);
        h0 h0Var = i0.f279968e;
        com.tencent.wechat.aff.affroam.z zVarA = com.tencent.wechat.aff.affroam.z.a(i16);
        if (zVarA == null) {
            h0Var.getClass();
            i0VarA = i0.f279979s;
        } else {
            i0VarA = h0Var.a(zVarA);
        }
        com.tencent.wechat.aff.affroam.q0 q0Var = i0VarA == i0.f279969f ? com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_STOPPED : com.tencent.wechat.aff.affroam.q0.AFFROAM_TASK_STATE_ERROR;
        rd5.u0 u0Var = rd5.t0.f344539d;
        f0 f0Var = this.f279937a;
        ((rd5.t0) u0Var).h(new d0(f0Var, q0Var, i0VarA), f0Var.n());
    }
}
