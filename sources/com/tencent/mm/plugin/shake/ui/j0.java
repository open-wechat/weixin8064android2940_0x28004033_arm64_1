package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public class j0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShakePersonalInfoUI f152532d;

    public j0(ShakePersonalInfoUI shakePersonalInfoUI) {
        this.f152532d = shakePersonalInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f152532d.finish();
        return true;
    }
}
