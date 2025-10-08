package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public class s3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ManageChatroomUI f61510d;

    public s3(ManageChatroomUI manageChatroomUI) {
        this.f61510d = manageChatroomUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f61510d.finish();
        return true;
    }
}
