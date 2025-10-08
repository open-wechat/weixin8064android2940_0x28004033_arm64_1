package ra1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public final class h0 implements com.tencent.mm.ui.widget.dialog.c1 {

    /* renamed from: a */
    public final /* synthetic */ r0 f343744a;

    public h0(r0 r0Var) {
        this.f343744a = r0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.c1
    public final void a() {
        m2.j("MicroMsg.AppBrand.GridBottomSheetEnhanceLogic", "onClick", null);
        y0 y0Var = y0.ENABLE;
        r0 r0Var = this.f343744a;
        if (y0Var != r0Var.f343792o.f343720a) {
            return;
        }
        r0Var.f343805f.t();
        v0 v0VarB = r0Var.f343807h;
        if (v0VarB == null) {
            a aVar = n.f343766o;
            n.f343768q = r0Var.f343803d;
            v0VarB = aVar.b(r0Var.f343804e, r0Var.f343805f, r0Var.f343806g, r0Var.f343808i, r0Var.f343809m);
            r0Var.f343807h = v0VarB;
        }
        v0VarB.show();
    }
}
