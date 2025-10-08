package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.o47;

/* loaded from: classes7.dex */
public class q6 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ ExdeviceRankInfoUI f94088d;

    public q6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f94088d = exdeviceRankInfoUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String strValueOf;
        String strValueOf2;
        o47 o47Var;
        vv1.a aVarX0;
        int itemId = menuItem.getItemId();
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f94088d;
        if (itemId == 0) {
            m14.g.a(15);
            if (x8.K0(exdeviceRankInfoUI.K) && (aVarX0 = com.tencent.mm.plugin.exdevice.model.l3.aa().x0(exdeviceRankInfoUI.f93803v)) != null) {
                exdeviceRankInfoUI.K = aVarX0.field_championUrl;
            }
            vv1.d dVarC = exdeviceRankInfoUI.f93790f.c(exdeviceRankInfoUI.f93803v, exdeviceRankInfoUI.E);
            if (dVarC != null) {
                strValueOf = String.valueOf(dVarC.field_ranknum);
                strValueOf2 = String.valueOf(dVarC.field_score);
            } else {
                strValueOf = "--";
                strValueOf2 = (dVarC != null || (o47Var = exdeviceRankInfoUI.R) == null) ? "0" : String.valueOf(o47Var.f406296e);
            }
            new com.tencent.mm.plugin.exdevice.model.f3().b(exdeviceRankInfoUI, strValueOf, strValueOf2, exdeviceRankInfoUI.K, new h6(exdeviceRankInfoUI));
            return;
        }
        if (itemId == 1) {
            m14.g.a(16);
            int i17 = ExdeviceRankInfoUI.W;
            exdeviceRankInfoUI.R6();
        } else {
            if (itemId != 2) {
                if (itemId != 3) {
                    return;
                }
                m14.g.a(36);
                AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                appBrandStatObject.f82713f = 1063;
                ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(null, "gh_1f9ebf140e39@app", null, 0, 0, null, appBrandStatObject);
                return;
            }
            m14.g.a(7);
            int i18 = ExdeviceRankInfoUI.W;
            exdeviceRankInfoUI.getClass();
            AppBrandStatObject appBrandStatObject2 = new AppBrandStatObject();
            appBrandStatObject2.f82713f = 1063;
            ((oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(exdeviceRankInfoUI.getContext(), null, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_wesports_appbrand_path_appid_and, "wxff244f6b82a094d2", true), 0, 0, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_wesports_appbrand_path_rank_and, "pages/whole/match/main.html?spm=59.2486.2487", true), appBrandStatObject2);
        }
    }
}
