package com.tencent.mm.ui.contact;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class y8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiEditUI f194312d;

    public y8(SayHiEditUI sayHiEditUI) {
        this.f194312d = sayHiEditUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f194312d.finish();
        return true;
    }
}
