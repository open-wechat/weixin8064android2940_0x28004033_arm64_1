package com.tencent.mm.plugin.mmsight.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class p3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SightSettingsUI f140589d;

    public p3(SightSettingsUI sightSettingsUI) {
        this.f140589d = sightSettingsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f140589d.finish();
        return false;
    }
}
