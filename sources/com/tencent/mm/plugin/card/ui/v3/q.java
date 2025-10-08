package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class q implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89979d;

    public q(CardHomePageV3UI cardHomePageV3UI) {
        this.f89979d = cardHomePageV3UI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f89979d.finish();
        return false;
    }
}
