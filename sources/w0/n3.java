package w0;

import j1.p4;

/* loaded from: classes12.dex */
public final class n3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ o3 f387996d;

    /* renamed from: e */
    public final /* synthetic */ int f387997e;

    /* renamed from: f */
    public final /* synthetic */ o2.m1 f387998f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n3(o3 o3Var, int i16, o2.m1 m1Var) {
        super(1);
        this.f387996d = o3Var;
        this.f387997e = i16;
        this.f387998f = m1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        o2.l1 layout = (o2.l1) obj;
        kotlin.jvm.internal.o.g(layout, "$this$layout");
        o3 o3Var = this.f387996d;
        m3 m3Var = o3Var.f388013d;
        j1.u2 u2Var = m3Var.f387984c;
        int i16 = this.f387997e;
        ((p4) u2Var).setValue(Integer.valueOf(i16));
        if (m3Var.d() > i16) {
            ((p4) m3Var.f387982a).setValue(Integer.valueOf(i16));
        }
        int iF = ji5.p.f(o3Var.f388013d.d(), 0, i16);
        int i17 = o3Var.f388014e ? iF - i16 : -iF;
        boolean z16 = o3Var.f388015f;
        o2.l1.f(layout, this.f387998f, z16 ? 0 : i17, z16 ? i17 : 0, 0.0f, null, 12, null);
        return oh5.f0.f319900a;
    }
}
