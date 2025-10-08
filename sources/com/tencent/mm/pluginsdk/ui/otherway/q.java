package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.DialogInterface;
import com.tencent.mm.pluginsdk.model.c3;
import java.util.HashMap;
import java.util.List;
import ph5.c1;

/* loaded from: classes6.dex */
public final class q implements DialogInterface.OnShowListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f180554d;

    public q(t tVar) {
        this.f180554d = tVar;
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        y60.g gVar = this.f180554d.f180575k;
        if (gVar != null) {
            oh5.l[] lVarArr = new oh5.l[2];
            oh5.g gVar2 = gVar.f430156g;
            boolean z16 = false;
            lVarArr[0] = new oh5.l("install_app_name_list", (String) ((oh5.n) gVar2).getValue());
            List list = gVar.f430152c;
            u uVar = (u) ph5.n0.X(list);
            lVarArr[1] = new oh5.l("has_forward_yuanbao", Integer.valueOf((uVar == null || !uVar.f180583i) ? 0 : 1));
            HashMap mapH = c1.h(lVarArr);
            HashMap map = gVar.f430154e;
            mapH.putAll(map);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("share_sheet_app_panel", "view_exp", mapH, 35480);
            u uVar2 = (u) ph5.n0.X(list);
            if (uVar2 != null && uVar2.f180583i) {
                z16 = true;
            }
            if (z16) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).yc("yuanbo_ad_component", "view_exp", map, 35480);
            }
            c3 c3Var = gVar.f430150a.f178988k;
            if (c3Var == null) {
                return;
            }
            c3Var.f178972c = new y60.f(gVar);
        }
    }
}
