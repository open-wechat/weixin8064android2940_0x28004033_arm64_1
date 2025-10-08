package com.tencent.mm.plugin.webview.luggage.menu;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.luggage.e0;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.g4;

/* loaded from: classes6.dex */
public class r extends a {

    /* renamed from: b */
    public final com.tencent.mm.plugin.webview.modeltools.h f172536b;

    public r() {
        super(7);
        this.f172536b = new com.tencent.mm.plugin.webview.modeltools.h();
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void a(Context context, e0 e0Var, g4 g4Var) {
        g4Var.h(7, context.getString(R.string.lad), R.raw.bottomsheet_icon_brower, context.getResources().getColor(R.color.a3));
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void b(Context context, e0 e0Var, z zVar) {
        String strP = e0Var.f172144J.p(e0Var.u());
        if (x8.K0(strP)) {
            strP = e0Var.u();
        }
        if (context instanceof Activity) {
            this.f172536b.c((Activity) context, strP);
        }
        g0.INSTANCE.y(w9.CTRL_INDEX, 6);
    }
}
