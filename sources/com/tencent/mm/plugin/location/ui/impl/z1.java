package com.tencent.mm.plugin.location.ui.impl;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.storage.y2;
import java.util.Map;
import java.util.Objects;
import tw4.t4;

/* loaded from: classes9.dex */
public class z1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x1 f136303d;

    public z1(x1 x1Var) {
        this.f136303d = x1Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        x1 x1Var = this.f136303d;
        if (itemId != 2) {
            if (Objects.equals(menuItem.getTitle(), x1Var.f136058d.getString(R.string.bry))) {
                Intent intent = new Intent();
                intent.putExtra("Retr_Msg_content", x03.w.b(x1Var.f136061g));
                intent.putExtra("Retr_Msg_Id", x1Var.f136200y);
                intent.putExtra("Retr_Msg_Type", 48);
                intent.putExtra("Retr_MsgTalker", x1Var.f136070s);
                oq4.l.u(x1Var.f136058d, ".ui.chatting.ChattingSendDataToDeviceUI", intent, null);
                return;
            }
            Map map = x1Var.X;
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (((String) entry.getValue()).equals(menuItem.getTitle())) {
                        x1Var.f136059e.f(x1Var.f136061g, x1Var.f136062h, (String) entry.getKey(), false, true);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 4, entry.getKey());
                        return;
                    }
                }
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrackMapUI", "click tencent map: %s", Boolean.valueOf(x1Var.X.containsKey("com.tencent.map")));
        boolean zContainsKey = x1Var.X.containsKey("com.tencent.map");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TrackMapUI", "install tencent map: %s.", Boolean.valueOf(zContainsKey));
        if (zContainsKey) {
            x1Var.f136059e.f(x1Var.f136061g, x1Var.f136062h, "com.tencent.map", false, true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 4, "com.tencent.map");
            return;
        }
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_tencent_map_show_max_limit, 99);
        int i17 = x1Var.Y;
        if (i17 < iSa) {
            x1Var.Y = i17 + 1;
            rg0.j1.u().d().x(y2.USERINFO_TENCENT_MAP_COUNT_INT, Integer.valueOf(x1Var.Y));
        }
        boolean z16 = 1 == ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_tencent_map_download_page_direct, 0);
        Activity activity = x1Var.f136058d;
        if (z16) {
            new m2(activity, x1Var.f136279p1).execute(x1.f136276r1);
            return;
        }
        zi4.f fVar = new zi4.f(activity);
        fVar.f445103b = "mmdownloadapp_JjNedmtv7FDUquSYR5";
        ((yi4.l) ((zi4.g) bv4.n0.c(zi4.g.class))).aa(fVar, null);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(12809, 5);
    }
}
