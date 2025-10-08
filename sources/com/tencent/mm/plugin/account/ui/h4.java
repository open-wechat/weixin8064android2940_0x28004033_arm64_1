package com.tencent.mm.plugin.account.ui;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public class h4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginHistoryUI f69577d;

    public h4(LoginHistoryUI loginHistoryUI) {
        this.f69577d = loginHistoryUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        int i17 = LoginHistoryUI.Z;
        this.f69577d.T6(itemId);
    }
}
