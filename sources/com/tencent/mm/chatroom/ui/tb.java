package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class tb implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectedMemberChattingRecordUI f61545d;

    public tb(SelectedMemberChattingRecordUI selectedMemberChattingRecordUI) {
        this.f61545d = selectedMemberChattingRecordUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SelectedMemberChattingRecordUI selectedMemberChattingRecordUI = this.f61545d;
        selectedMemberChattingRecordUI.setResult(0);
        selectedMemberChattingRecordUI.finish();
        return true;
    }
}
