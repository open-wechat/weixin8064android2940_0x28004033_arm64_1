package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.sdk.platformtools.b0;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;

/* loaded from: classes6.dex */
public class i extends a {
    public i() {
        super(6);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void a(Context context, e0 e0Var, g4 g4Var) {
        if (e0Var.v(44)) {
            g4Var.g(6, context.getString(R.string.la_), R.raw.icons_outlined_link);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void b(Context context, e0 e0Var, z zVar) {
        String strP = e0Var.f172144J.p(e0Var.u());
        if (x8.K0(strP)) {
            strP = e0Var.u();
        }
        b0.e(strP);
        co.a.makeText(context, context.getString(R.string.laa), 0).show();
        g0.INSTANCE.y(w9.CTRL_INDEX, 0);
    }
}
