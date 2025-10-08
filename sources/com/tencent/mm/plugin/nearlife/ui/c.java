package com.tencent.mm.plugin.nearlife.ui;

import android.view.MenuItem;

/* loaded from: classes13.dex */
public class c implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseLifeUI f143491d;

    public c(BaseLifeUI baseLifeUI) {
        this.f143491d = baseLifeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        BaseLifeUI baseLifeUI = this.f143491d;
        baseLifeUI.Q6(-1, false, "", baseLifeUI.K);
        baseLifeUI.finish();
        return true;
    }
}
