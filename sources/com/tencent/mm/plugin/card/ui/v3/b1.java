package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes4.dex */
public final class b1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f89914e;

    public b1(VipCardListUI vipCardListUI, String str) {
        this.f89913d = vipCardListUI;
        this.f89914e = str;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            int i17 = VipCardListUI.T;
            VipCardListUI vipCardListUI = this.f89913d;
            vipCardListUI.getClass();
            StringBuilder sb6 = new StringBuilder("do delete card: ");
            String str = this.f89914e;
            sb6.append(str);
            m2.j(vipCardListUI.f89889m, sb6.toString(), null);
            vipCardListUI.R6(Boolean.TRUE);
            new jm1.j(str).j().s(new g1(vipCardListUI, str));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 4);
        }
    }
}
