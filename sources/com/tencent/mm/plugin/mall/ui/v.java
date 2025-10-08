package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class v implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallIndexBaseUI f139727d;

    public v(MallIndexBaseUI mallIndexBaseUI) {
        this.f139727d = mallIndexBaseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        intent.addFlags(67108864);
        intent.putExtra("preferred_tab", 3);
        MallIndexBaseUI mallIndexBaseUI = this.f139727d;
        oq4.l.u(mallIndexBaseUI, "com.tencent.mm.ui.LauncherUI", intent, null);
        mallIndexBaseUI.finish();
        if (!mq4.x.c()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14954, mq4.x.f306284a, "open_wcpay_specific_view:ok");
            mq4.x.f306284a = null;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(14419, mallIndexBaseUI.f139473i, 6);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MallIndexBaseUI", "set BackBtn", null);
        return true;
    }
}
