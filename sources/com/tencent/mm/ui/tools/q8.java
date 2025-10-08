package com.tencent.mm.ui.tools;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class q8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197377d;

    public q8(ShowImageUI showImageUI) {
        this.f197377d = showImageUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShowImageUI showImageUI = this.f197377d;
        showImageUI.f196957t = 2;
        showImageUI.Q6();
        return false;
    }
}
