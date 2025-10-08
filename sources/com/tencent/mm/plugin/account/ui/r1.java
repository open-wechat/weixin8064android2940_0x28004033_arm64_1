package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class r1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GateWayMobileUI f69789d;

    public r1(GateWayMobileUI gateWayMobileUI) {
        this.f69789d = gateWayMobileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        GateWayMobileUI gateWayMobileUI = this.f69789d;
        gateWayMobileUI.hideVKB();
        gateWayMobileUI.finish();
        return true;
    }
}
