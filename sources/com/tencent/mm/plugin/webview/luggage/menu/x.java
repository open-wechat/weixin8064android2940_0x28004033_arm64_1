package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.share.d1;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.luggage.e0;
import java.util.HashSet;
import tw4.g4;

/* loaded from: classes6.dex */
public class x extends a {
    public x() {
        super(2);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void a(Context context, e0 e0Var, g4 g4Var) {
        if (e0Var.v(23)) {
            g4Var.h(2, context.getString(R.string.hra), R.raw.bottomsheet_icon_moment, 0);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void b(Context context, e0 e0Var, z zVar) {
        ((HashSet) e0Var.L.f172627e).add(d1.NAME);
        e0Var.f443451i.c(new w(this));
        g0.INSTANCE.y(w9.CTRL_INDEX, 10);
    }
}
