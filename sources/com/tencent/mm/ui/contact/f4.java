package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes4.dex */
public class f4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GroupCardSelectUI f193771d;

    public f4(GroupCardSelectUI groupCardSelectUI) {
        this.f193771d = groupCardSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        GroupCardSelectUI groupCardSelectUI = this.f193771d;
        intent.putExtra("Select_Conv_User", com.tencent.mm.sdk.platformtools.x8.c1(groupCardSelectUI.f193507p, ","));
        groupCardSelectUI.setResult(-1, intent);
        groupCardSelectUI.finish();
        return true;
    }
}
