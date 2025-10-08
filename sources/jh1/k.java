package jh1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class k extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f279992d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(f0 f0Var) {
        super(1);
        this.f279992d = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        i0 i0VarA;
        int iIntValue = ((Number) obj).intValue();
        m2.j("MicroMsg.BaseRoamTask", "[+] Do task complete, ret=" + iIntValue + ", packageId=" + this.f279992d.f279950i + ", isResume=" + this.f279992d.f279957p, null);
        if (iIntValue != 0) {
            h0 h0Var = i0.f279968e;
            com.tencent.wechat.aff.affroam.z zVarA = com.tencent.wechat.aff.affroam.z.a(iIntValue);
            if (zVarA == null) {
                h0Var.getClass();
                i0VarA = i0.f279979s;
            } else {
                i0VarA = h0Var.a(zVarA);
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            f0 f0Var = this.f279992d;
            ((rd5.t0) u0Var).h(new j(f0Var, i0VarA), f0Var.n());
        }
        return oh5.f0.f319900a;
    }
}
