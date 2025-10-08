package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class h7 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OnlyChatContactMgrUI f193851d;

    public h7(OnlyChatContactMgrUI onlyChatContactMgrUI) {
        this.f193851d = onlyChatContactMgrUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        OnlyChatContactMgrUI onlyChatContactMgrUI = this.f193851d;
        onlyChatContactMgrUI.hideVKB();
        onlyChatContactMgrUI.finish();
        return false;
    }
}
