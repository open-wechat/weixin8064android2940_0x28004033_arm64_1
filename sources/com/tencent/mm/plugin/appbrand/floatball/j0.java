package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes8.dex */
public class j0 implements t1 {

    /* renamed from: a */
    public final /* synthetic */ n0 f73686a;

    public j0(o0 o0Var, n0 n0Var) {
        this.f73686a = n0Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        m2.j("MicroMsg.AppBrand.AppBrandVOIPFloatBallHelper", "showVOIPTip, has shown tip", null);
        r4.G().C("has_shown_appbrand_voip_tip", true);
        n0 n0Var = this.f73686a;
        if (n0Var != null) {
            n0Var.a();
        }
    }
}
