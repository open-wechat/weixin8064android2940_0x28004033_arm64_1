package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class aa implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f193661d;

    public aa(SelectContactUI selectContactUI) {
        this.f193661d = selectContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectContactUI selectContactUI = this.f193661d;
        selectContactUI.hideVKB();
        selectContactUI.finish();
        if (!selectContactUI.getIntent().getBooleanExtra("stay_in_wechat", true)) {
            com.tencent.mm.sdk.platformtools.x3.i(selectContactUI.V1, 80L);
        }
        return true;
    }
}
