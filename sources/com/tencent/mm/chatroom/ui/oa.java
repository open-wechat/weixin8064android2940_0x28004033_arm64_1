package com.tencent.mm.chatroom.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class oa implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectMemberUI f61440d;

    public oa(SelectMemberUI selectMemberUI) {
        this.f61440d = selectMemberUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        SelectMemberUI selectMemberUI = this.f61440d;
        selectMemberUI.setResult(0, intent);
        selectMemberUI.finish();
        return true;
    }
}
