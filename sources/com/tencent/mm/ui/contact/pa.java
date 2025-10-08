package com.tencent.mm.ui.contact;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class pa implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactsFromRangeUI f194157d;

    public pa(SelectContactsFromRangeUI selectContactsFromRangeUI) {
        this.f194157d = selectContactsFromRangeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        SelectContactsFromRangeUI selectContactsFromRangeUI = this.f194157d;
        intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(selectContactsFromRangeUI.D.f194218r, ","));
        selectContactsFromRangeUI.setResult(-1, intent);
        selectContactsFromRangeUI.finish();
        return true;
    }
}
