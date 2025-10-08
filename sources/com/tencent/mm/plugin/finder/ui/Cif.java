package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* renamed from: com.tencent.mm.plugin.finder.ui.if, reason: invalid class name */
/* loaded from: classes3.dex */
public final class Cif implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingDetailInfoUI f121694d;

    public Cif(FinderSettingDetailInfoUI finderSettingDetailInfoUI) {
        this.f121694d = finderSettingDetailInfoUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f121694d.finish();
        return true;
    }
}
