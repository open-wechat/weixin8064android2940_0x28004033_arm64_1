package w0;

import j1.p4;

/* loaded from: classes12.dex */
public final class l3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ m3 f387969d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(m3 m3Var) {
        super(1);
        this.f387969d = m3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        float fFloatValue = ((Number) obj).floatValue();
        m3 m3Var = this.f387969d;
        float fD = m3Var.d() + fFloatValue + m3Var.f387985d;
        float fE = ji5.p.e(fD, 0.0f, ((Number) ((p4) m3Var.f387984c).getValue()).intValue());
        boolean z16 = !(fD == fE);
        float fD2 = fE - m3Var.d();
        int iB = fi5.d.b(fD2);
        ((p4) m3Var.f387982a).setValue(Integer.valueOf(m3Var.d() + iB));
        m3Var.f387985d = fD2 - iB;
        if (z16) {
            fFloatValue = fD2;
        }
        return Float.valueOf(fFloatValue);
    }
}
