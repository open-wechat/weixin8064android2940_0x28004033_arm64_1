package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public class h1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardGiftReceiveUI f89644d;

    public h1(CardGiftReceiveUI cardGiftReceiveUI) {
        this.f89644d = cardGiftReceiveUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f89644d.finish();
        return true;
    }
}
