package com.tencent.mm.plugin.ipcall.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class r2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallMyGiftCardUI f134519d;

    public r2(IPCallMyGiftCardUI iPCallMyGiftCardUI) {
        this.f134519d = iPCallMyGiftCardUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f134519d.finish();
        return true;
    }
}
