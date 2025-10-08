package com.tencent.mm.plugin.appbrand.floatball;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes8.dex */
public class t0 implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f73713a;

    public t0(c1 c1Var, b1 b1Var) {
        this.f73713a = b1Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        m2.j("MicroMsg.AppBrand.AppBrandVideoBackgroundPlayFloatBallHelper", "showVOIPTip, has shown tip", null);
        r4.G().C("has_shown_appbrand_video_tip", true);
        b1 b1Var = this.f73713a;
        if (b1Var != null) {
            s0 s0Var = (s0) b1Var;
            s0Var.f73712b.D2(s0Var.f73711a);
        }
    }
}
