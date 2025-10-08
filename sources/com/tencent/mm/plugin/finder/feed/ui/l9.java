package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class l9 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDelManagerUI f104502d;

    public l9(FinderLiveDelManagerUI finderLiveDelManagerUI) {
        this.f104502d = finderLiveDelManagerUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderLiveDelManagerUI.f103566n;
        FinderLiveDelManagerUI finderLiveDelManagerUI = this.f104502d;
        finderLiveDelManagerUI.getClass();
        Intent intent = new Intent();
        od2.f3 f3Var = finderLiveDelManagerUI.f103567e;
        intent.putExtra("Select_Contact", com.tencent.mm.sdk.platformtools.x8.c1(f3Var.v(), ","));
        finderLiveDelManagerUI.setResult(-1, intent);
        finderLiveDelManagerUI.finish();
        finderLiveDelManagerUI.K6();
        f3Var.notifyDataSetChanged();
        return true;
    }
}
