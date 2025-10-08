package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public class e3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PreviewLastHdHeadImg f151517d;

    public e3(PreviewLastHdHeadImg previewLastHdHeadImg) {
        this.f151517d = previewLastHdHeadImg;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f151517d.finish();
        return true;
    }
}
