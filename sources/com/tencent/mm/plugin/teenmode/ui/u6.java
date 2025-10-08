package com.tencent.mm.plugin.teenmode.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class u6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163254d;

    public u6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        this.f163254d = teenModePrivatePwdUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163254d;
        teenModePrivatePwdUI.setResult(0);
        teenModePrivatePwdUI.finish();
        return true;
    }
}
