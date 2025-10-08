package cc2;

import org.json.JSONException;

/* loaded from: classes.dex */
public final class h2 extends dc2.g {

    /* renamed from: h, reason: collision with root package name */
    public final int f22287h;

    /* renamed from: i, reason: collision with root package name */
    public final String f22288i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(p8 helper, int i16) {
        super(helper, i16);
        kotlin.jvm.internal.o.g(helper, "helper");
        this.f22287h = helper.X;
        this.f22288i = "";
    }

    @Override // dc2.e
    public String g() {
        return this.f22288i;
    }

    @Override // dc2.e
    public boolean l() {
        p8 p8Var = this.f209953a;
        boolean zN3 = ((zd2.x0) p8Var.f22517b.a(zd2.x0.class)).N3();
        if (this.f209954b != 1 || zN3) {
            return false;
        }
        md2.k4 k4Var = md2.k4.f304092a;
        if (!k4Var.M(p8Var.f22517b) && !k4Var.N()) {
            return false;
        }
        com.tencent.mm.plugin.finder.live.viewmodel.w4 w4Var = (com.tencent.mm.plugin.finder.live.viewmodel.w4) p8Var.e(com.tencent.mm.plugin.finder.live.viewmodel.w4.class);
        return !(w4Var != null ? w4Var.P3(6) : false);
    }

    @Override // dc2.g
    public void s(p8 p8Var, tw4.g4 menu) {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        kotlin.jvm.internal.o.g(menu, "menu");
        p8 p8Var2 = this.f209953a;
        com.tencent.mm.plugin.finder.live.viewmodel.w4 w4Var = (com.tencent.mm.plugin.finder.live.viewmodel.w4) p8Var2.e(com.tencent.mm.plugin.finder.live.viewmodel.w4.class);
        oh5.l lVarT3 = w4Var != null ? w4Var.T3(p8Var.f22521d, false) : null;
        if (lVarT3 != null) {
            p(menu, this.f22287h, (CharSequence) lVarT3.f319907d, ((Number) lVarT3.f319908e).intValue());
        }
        com.tencent.mm.plugin.finder.live.viewmodel.w4 w4Var2 = (com.tencent.mm.plugin.finder.live.viewmodel.w4) p8Var2.e(com.tencent.mm.plugin.finder.live.viewmodel.w4.class);
        if (w4Var2 != null) {
            w4Var2.W3();
        }
    }

    @Override // dc2.g
    public int u() {
        return this.f22287h;
    }

    @Override // dc2.g
    public void x(p8 p8Var) throws JSONException {
        kotlin.jvm.internal.o.g(p8Var, "<this>");
        com.tencent.mm.plugin.finder.live.viewmodel.w4 w4Var = (com.tencent.mm.plugin.finder.live.viewmodel.w4) this.f209953a.e(com.tencent.mm.plugin.finder.live.viewmodel.w4.class);
        if (w4Var != null) {
            w4Var.R3();
        }
    }
}
