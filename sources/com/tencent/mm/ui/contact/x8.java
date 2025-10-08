package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class x8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiEditUI f194300d;

    public x8(SayHiEditUI sayHiEditUI) {
        this.f194300d = sayHiEditUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SayHiEditUI sayHiEditUI = this.f194300d;
        sayHiEditUI.hideVKB();
        SayHiEditUI.K6(sayHiEditUI);
        return false;
    }
}
