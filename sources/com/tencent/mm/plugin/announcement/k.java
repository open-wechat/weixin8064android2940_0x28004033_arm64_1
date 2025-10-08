package com.tencent.mm.plugin.announcement;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class k implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomNoticeUI f70360d;

    public k(ChatroomNoticeUI chatroomNoticeUI) {
        this.f70360d = chatroomNoticeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = ChatroomNoticeUI.f70316y0;
        this.f70360d.g7();
        return true;
    }
}
