package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.ne3;

/* loaded from: classes4.dex */
public final class i extends ot3.s {

    /* renamed from: e */
    public final /* synthetic */ di5.q f205778e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(di5.q qVar) {
        super(4743);
        this.f205778e = qVar;
    }

    @Override // ot3.s
    public void b(int i16, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVarA;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon$draw$1");
        di5.q qVar = this.f205778e;
        if (i16 == 0 && (n1Var instanceof ot3.p)) {
            try {
                fVarA = ot3.t.a(n1Var);
            } catch (Throwable unused) {
            }
            if (!(fVarA instanceof ne3)) {
                fVarA = null;
            }
            ne3 ne3Var = (ne3) fVarA;
            Integer numValueOf = Integer.valueOf(ne3Var != null ? ne3Var.f405609d : -1);
            String str = ne3Var != null ? ne3Var.f405610e : null;
            qVar.invoke(0, numValueOf, str != null ? str : "");
        } else {
            qVar.invoke(Integer.valueOf(i16), -1, "");
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon$draw$1");
    }
}
