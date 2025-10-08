package com.tencent.mm.plugin.webview.luggage.menu;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.plugin.webview.luggage.y1;
import tw4.g4;

/* loaded from: classes6.dex */
public class p extends a {
    public p() {
        super(27);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void a(Context context, e0 e0Var, g4 g4Var) {
        if (e0Var.f443453n.getBoolean("show_full_screen", false)) {
            g4Var.g(27, context.getString(R.string.hrd), R.raw.bottomsheet_icon_exit);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void b(Context context, e0 e0Var, z zVar) {
        y1 y1Var = e0Var.f172155t;
        if (!(y1Var != null ? y1Var.h() : false) && !((zc.u) e0Var.f443408f).f443449a.f(true)) {
            ((Activity) e0Var.f443406d).finish();
        }
        g0.INSTANCE.y(w9.CTRL_INDEX, 11);
    }
}
