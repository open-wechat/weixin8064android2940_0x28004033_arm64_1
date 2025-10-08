package ti5;

import java.util.List;

/* loaded from: classes14.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ c1 f364850d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(c1 c1Var) {
        super(1);
        this.f364850d = c1Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        m mVarA;
        y0 y0Var = (y0) obj;
        kotlin.jvm.internal.o.g(y0Var, "<name for destructuring parameter 0>");
        sj5.b bVar = y0Var.f364930a;
        if (bVar.f356866c) {
            throw new UnsupportedOperationException("Unresolved local class: " + bVar);
        }
        sj5.b bVarG = bVar.g();
        c1 c1Var = this.f364850d;
        List list = y0Var.f364931b;
        if (bVarG == null || (mVarA = c1Var.a(bVarG, ph5.n0.P(list, 1))) == null) {
            jk5.v vVar = c1Var.f364860c;
            sj5.c cVarH = bVar.h();
            kotlin.jvm.internal.o.f(cVarH, "getPackageFqName(...)");
            mVarA = (i) ((jk5.r) vVar).invoke(cVarH);
        }
        m mVar = mVarA;
        boolean zK = bVar.k();
        jk5.c0 c0Var = c1Var.f364858a;
        sj5.g gVarJ = bVar.j();
        kotlin.jvm.internal.o.f(gVarJ, "getShortClassName(...)");
        Integer num = (Integer) ph5.n0.X(list);
        return new z0(c0Var, mVar, gVarJ, zK, num != null ? num.intValue() : 0);
    }
}
