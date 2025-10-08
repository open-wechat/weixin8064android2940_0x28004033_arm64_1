package com.tencent.mm.plugin.aa.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class n implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AAImagPreviewUI f68533d;

    public n(AAImagPreviewUI aAImagPreviewUI) {
        this.f68533d = aAImagPreviewUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f68533d.finish();
        return true;
    }
}
