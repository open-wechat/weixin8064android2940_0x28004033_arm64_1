package com.tencent.mm.ui;

import android.view.MenuItem;

/* loaded from: classes12.dex */
public class l1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f195890d;

    public l1(BaseActivity baseActivity) {
        this.f195890d = baseActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f195890d.finish();
        return true;
    }
}
