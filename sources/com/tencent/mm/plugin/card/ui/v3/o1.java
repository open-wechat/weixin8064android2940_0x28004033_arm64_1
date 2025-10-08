package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes4.dex */
public final class o1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89973d;

    public o1(VipCardListUI vipCardListUI) {
        this.f89973d = vipCardListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        VipCardListUI vipCardListUI = this.f89973d;
        m2.j(vipCardListUI.f89889m, "click item: %s", Integer.valueOf(itemId));
        if (itemId != 1) {
            vipCardListUI.M = vipCardListUI.L;
            vipCardListUI.L = itemId;
            vipCardListUI.K = String.valueOf(menuItem.getTitle());
            vipCardListUI.T6();
            vipCardListUI.Q6(true);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 6);
            return;
        }
        if (!vipCardListUI.f89836g) {
            tw4.e1.B(vipCardListUI.getContext(), vipCardListUI.getString(R.string.at7), vipCardListUI.getString(R.string.hht), vipCardListUI.getString(R.string.g6z), vipCardListUI.getString(R.string.baz), false, new m1(vipCardListUI), null);
            return;
        }
        if (((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).ga(yt4.h0.LOCAION, yt4.g0.f439615z, new n1(vipCardListUI, menuItem))) {
            return;
        }
        VipCardListUI.P6(vipCardListUI, menuItem);
    }
}
