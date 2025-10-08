package com.tencent.mm.plugin.choosemsgfile.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class r implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileUI f90251d;

    public r(ChooseMsgFileUI chooseMsgFileUI) {
        this.f90251d = chooseMsgFileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f90251d.finish();
        return true;
    }
}
