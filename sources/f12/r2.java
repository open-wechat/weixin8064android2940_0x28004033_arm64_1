package f12;

import tq4.lf;

@cv4.b
/* loaded from: classes6.dex */
public final class r2 extends bv4.w implements ac5.o {

    /* renamed from: d, reason: collision with root package name */
    public final boolean f225574d;

    public r2() {
        x52.c2 c2Var = x52.c2.f420104a;
        this.f225574d = ((Number) ((o32.g) ((oh5.n) x52.c2.f420121r).getValue()).p()).intValue() == 1;
    }

    public boolean isEnable() {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean z16 = vs4.c.a();
        com.tencent.mm.sdk.platformtools.m2.j("FinderTrendTraceService", "#isEnable isSpecialVersion=" + z16 + " isTestVersion=" + lf.f366629j + " customRuleEnable=false", null);
        if (z16) {
            return true;
        }
        return this.f225574d;
    }
}
