package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.plugin.webview.luggage.jsapi.w3;
import java.util.HashSet;
import tw4.g4;

/* loaded from: classes6.dex */
public class v extends a {
    public v() {
        super(1);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void a(Context context, e0 e0Var, g4 g4Var) throws Resources.NotFoundException {
        if (e0Var.v(21)) {
            g4Var.h(this.f172527a, context.getString(R.string.hr_), R.raw.icons_filled_share, context.getResources().getColor(R.color.f35342m));
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void b(Context context, e0 e0Var, z zVar) {
        w3.f172462f = 0;
        ((HashSet) e0Var.L.f172627e).add("sendAppMessage");
        e0Var.f443451i.c(new u(this));
        g0.INSTANCE.y(w9.CTRL_INDEX, 9);
    }
}
