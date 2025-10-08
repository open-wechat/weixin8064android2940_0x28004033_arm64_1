package com.tencent.mm.plugin.profile.half_screen;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseRemarkUI f144655d;

    public b(BaseRemarkUI baseRemarkUI) {
        this.f144655d = baseRemarkUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        BaseRemarkUI.L6(this.f144655d);
        return true;
    }
}
