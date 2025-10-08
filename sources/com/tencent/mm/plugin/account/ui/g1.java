package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class g1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DisasterUI f69546d;

    public g1(DisasterUI disasterUI) {
        this.f69546d = disasterUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13939, 3);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DisasterUI", "summerdiz back", null);
        this.f69546d.finish();
        return true;
    }
}
