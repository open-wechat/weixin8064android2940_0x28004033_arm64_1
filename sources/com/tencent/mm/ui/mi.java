package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class mi implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SingleChatInfoUI f196003d;

    public mi(SingleChatInfoUI singleChatInfoUI) {
        this.f196003d = singleChatInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f196003d.finish();
        return true;
    }
}
