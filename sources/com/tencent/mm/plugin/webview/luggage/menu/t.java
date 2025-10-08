package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.luggage.e0;
import tw4.g4;

/* loaded from: classes6.dex */
public class t extends a {
    public t() {
        super(31);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void a(Context context, e0 e0Var, g4 g4Var) {
        g4Var.g(31, context.getString(R.string.lb3), R.raw.search_in_page);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void b(Context context, e0 e0Var, z zVar) {
        e0Var.J(true);
        g0.INSTANCE.y(w9.CTRL_INDEX, 8);
    }
}
