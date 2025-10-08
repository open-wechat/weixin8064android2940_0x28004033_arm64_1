package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class d2 extends ot3.s {

    /* renamed from: e */
    public final /* synthetic */ di5.q f205757e;

    /* renamed from: f */
    public final /* synthetic */ int f205758f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(di5.q qVar, int i16) {
        super(5159);
        this.f205757e = qVar;
        this.f205758f = i16;
    }

    @Override // ot3.s
    public void b(int i16, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment$makeAppointment$1");
        int i17 = this.f205758f;
        di5.q qVar = this.f205757e;
        if (i16 == 0 && (n1Var instanceof ot3.o)) {
            Object obj = null;
            try {
                Object objA = ot3.t.a(n1Var);
                if (objA instanceof wq4.k0) {
                    obj = objA;
                }
            } catch (Throwable unused) {
            }
            wq4.k0 k0Var = (wq4.k0) obj;
            qVar.invoke(0, Integer.valueOf(i17), Integer.valueOf(k0Var != null ? k0Var.f402794d : -1));
        } else {
            qVar.invoke(Integer.valueOf(i16), Integer.valueOf(i17), -1);
        }
        SnsMethodCalculate.markEndTimeMs("onResult", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.RequestAppointment$makeAppointment$1");
    }
}
