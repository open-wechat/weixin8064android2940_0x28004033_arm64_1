package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.h83;

/* loaded from: classes4.dex */
public final class l0 extends ot3.s {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f205796e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(di5.p pVar) {
        super(2605);
        this.f205796e = pVar;
    }

    @Override // ot3.s
    public void b(int i16, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.protobuf.f fVarA;
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone$getPhoneNumber$1");
        di5.p pVar = this.f205796e;
        if (i16 == 0 && (n1Var instanceof vx3.e)) {
            try {
                fVarA = ot3.t.a(n1Var);
            } catch (Throwable unused) {
            }
            if (!(fVarA instanceof h83)) {
                fVarA = null;
            }
            h83 h83Var = (h83) fVarA;
            String str = h83Var != null ? h83Var.f400610d : null;
            pVar.invoke(0, str != null ? str : "");
        } else {
            pVar.invoke(Integer.valueOf(i16), "");
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone$getPhoneNumber$1");
    }
}
