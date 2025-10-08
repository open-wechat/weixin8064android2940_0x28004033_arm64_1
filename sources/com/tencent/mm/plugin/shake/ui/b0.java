package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class b0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShakeMsgListUI f152489d;

    public b0(ShakeMsgListUI shakeMsgListUI) {
        this.f152489d = shakeMsgListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShakeMsgListUI shakeMsgListUI = this.f152489d;
        shakeMsgListUI.hideVKB();
        shakeMsgListUI.finish();
        return true;
    }
}
