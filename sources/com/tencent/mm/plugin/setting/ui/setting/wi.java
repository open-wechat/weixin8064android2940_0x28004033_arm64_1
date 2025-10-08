package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class wi implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SettingsNotificationUI f152163d;

    public wi(SettingsNotificationUI settingsNotificationUI) {
        this.f152163d = settingsNotificationUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            ho.l.n(false);
            com.tencent.mm.storage.i8 i8Var = new com.tencent.mm.storage.i8();
            i8Var.p1(2);
            i8Var.h1(System.currentTimeMillis());
            i8Var.setType(1);
            i8Var.G1("weixin");
            SettingsNotificationUI settingsNotificationUI = this.f152163d;
            i8Var.g1(settingsNotificationUI.getContext().getString(R.string.f48845m52, vn.w0.m()));
            nt0.g9.x(i8Var);
            com.tencent.mm.storage.p3 p3VarP = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p("weixin");
            if (p3VarP != null) {
                p3VarP.t1(settingsNotificationUI.getContext().getString(R.string.f48845m52, vn.w0.m()));
                p3VarP.b2(p3VarP.g1() + 1);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().Y(p3VarP, "weixin");
            } else {
                com.tencent.mm.storage.p3 p3Var = new com.tencent.mm.storage.p3();
                p3Var.t1(settingsNotificationUI.getContext().getString(R.string.f48845m52, vn.w0.m()));
                p3Var.e2("weixin");
                p3Var.b2(1);
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().I(p3Var);
            }
            settingsNotificationUI.initView();
            mp3.e.f306153a.b(mp3.d.f306148e);
        }
    }
}
