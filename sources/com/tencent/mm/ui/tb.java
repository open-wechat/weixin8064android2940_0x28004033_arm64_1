package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class tb implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MenuItem f196674d;

    public tb(ub ubVar, MenuItem menuItem) {
        this.f196674d = menuItem;
    }

    @Override // java.lang.Runnable
    public void run() {
        MenuItem menuItem = this.f196674d;
        if (menuItem != null) {
            menuItem.setEnabled(true);
        }
    }
}
