package com.tencent.mm.plugin.appbrand.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.g4;

/* loaded from: classes6.dex */
public final class b extends ba1.a {
    public b() {
        super(35);
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        if (!vt0.h.f385975a.b(null, str) || g4Var == null) {
            return;
        }
        g4Var.g(this.f13712a, context.getString(R.string.d4g), R.raw.app_brand_menu_comment_feedback);
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        h7 pageView = (h7) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        if (vt0.h.f385975a.b(null, str)) {
            m2.j("MicroMsg.MenuDelegateCommentFeedBack", "MenuDelegateCommentFeedBack perform click, send event", null);
            z61.a aVar = new z61.a();
            aVar.t(ph5.b1.d(new oh5.l("event", 35)));
            aVar.v((com.tencent.mm.plugin.appbrand.service.c0) pageView.T1().f70473p, pageView.getComponentId());
            aVar.m();
        }
    }
}
