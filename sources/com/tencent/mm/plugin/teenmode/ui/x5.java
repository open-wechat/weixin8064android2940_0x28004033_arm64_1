package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class x5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TeenModeGuardianInfoUI f163281d;

    public x5(TeenModeGuardianInfoUI teenModeGuardianInfoUI) {
        this.f163281d = teenModeGuardianInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f163281d.finish();
        return true;
    }
}
