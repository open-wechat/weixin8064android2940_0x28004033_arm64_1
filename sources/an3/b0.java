package an3;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class b0 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j0 f4648d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(j0 j0Var) {
        super(3);
        this.f4648d = j0Var;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        boolean zBooleanValue3 = ((Boolean) obj3).booleanValue();
        k0 k0Var = this.f4648d.f4675p;
        if (k0Var != null) {
            m0 m0Var = (m0) k0Var;
            long jCurrentTimeMillis = System.currentTimeMillis();
            l0 l0Var = m0Var.f4703f;
            if (l0Var != null) {
                l0Var.f4688a = zBooleanValue;
                l0Var.f4689b = zBooleanValue2;
                l0Var.f4690c = zBooleanValue3;
                l0Var.f4691d = jCurrentTimeMillis - m0Var.f4701d;
            }
            Object[] objArr = new Object[4];
            objArr[0] = m0Var.f4698a;
            objArr[1] = Boolean.valueOf(zBooleanValue);
            objArr[2] = Boolean.valueOf(zBooleanValue3);
            l0 l0Var2 = m0Var.f4703f;
            objArr[3] = l0Var2 != null ? Long.valueOf(l0Var2.f4691d) : null;
            m2.j("MicroMsg.ScanBoxDialogViewListenerImpl", "onCreateBoxWebViewAfter session: %s, enablePreload: %b, useCache: %b, cost: %s", objArr);
            l0 l0Var3 = m0Var.f4703f;
            if (l0Var3 != null) {
                com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                g0Var.y(1259, l0Var3.f4688a ? 130 : 150);
                if (!l0Var3.f4688a) {
                    g0Var.B(1259L, 151L, l0Var3.f4691d);
                } else if (l0Var3.f4690c) {
                    g0Var.y(1259, 132);
                } else {
                    g0Var.y(1259, 131);
                    g0Var.B(1259L, 133L, l0Var3.f4691d);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
