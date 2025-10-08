package com.tencent.mm.plugin.choosemsgfile.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class a implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileListUI f90230d;

    public a(ChooseMsgFileListUI chooseMsgFileListUI) {
        this.f90230d = chooseMsgFileListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f90230d.finish();
        return true;
    }
}
