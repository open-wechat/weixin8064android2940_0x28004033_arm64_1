package com.tencent.mm.plugin.webview.luggage.menu;

import android.content.Context;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.w9;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.luggage.e0;
import tw4.g4;
import vz1.o1;

/* loaded from: classes6.dex */
public class l extends a {
    public l() {
        super(12);
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void a(Context context, e0 e0Var, g4 g4Var) {
        boolean z16 = e0Var.f443453n.getBoolean("is_favorite_item", false);
        boolean z17 = e0Var.f443453n.getBoolean("key_detail_can_delete", true);
        if (z16 && z17) {
            g4Var.g(12, context.getString(R.string.c_a), R.raw.bottomsheet_icon_addtag);
        }
    }

    @Override // com.tencent.mm.plugin.webview.luggage.menu.a
    public void b(Context context, e0 e0Var, z zVar) throws ClassNotFoundException {
        Intent intent = new Intent();
        intent.putExtra("key_fav_scene", 2);
        intent.putExtra("key_fav_item_id", e0Var.f443453n.getLong("fav_local_id", -1L));
        ((yz.q) ((zz.u) n0.c(zz.u.class))).getClass();
        o1.C0(context, ".ui.FavTagEditUI", intent, null);
        g0.INSTANCE.y(w9.CTRL_INDEX, 1);
    }
}
