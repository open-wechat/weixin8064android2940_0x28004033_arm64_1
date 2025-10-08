package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class g8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SeeAccessVerifyInfoUI f61257d;

    public g8(SeeAccessVerifyInfoUI seeAccessVerifyInfoUI) {
        this.f61257d = seeAccessVerifyInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f61257d.finish();
        return true;
    }
}
