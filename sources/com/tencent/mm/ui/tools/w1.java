package com.tencent.mm.ui.tools;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class w1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197477d;

    public w1(CropImageNewUI cropImageNewUI) {
        this.f197477d = cropImageNewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f197477d.finish();
        return true;
    }
}
