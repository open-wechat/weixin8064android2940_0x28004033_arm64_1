package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes8.dex */
public class e1 implements t1 {

    /* renamed from: a */
    public final /* synthetic */ k1 f73663a;

    public e1(l1 l1Var, k1 k1Var) {
        this.f73663a = k1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        m2.j("MicroMsg.AppBrand.AppBrandVoIP1v1FloatBallHelper", "showVOIPTip, has shown tip", null);
        r4.G().C("has_shown_appbrand_voip_1v1_tip", true);
        k1 k1Var = this.f73663a;
        if (k1Var != null) {
            k1Var.a();
        }
    }
}
