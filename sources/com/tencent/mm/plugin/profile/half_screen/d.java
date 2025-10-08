package com.tencent.mm.plugin.profile.half_screen;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseRemarkUI f144664d;

    public d(BaseRemarkUI baseRemarkUI) {
        this.f144664d = baseRemarkUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem menuItem) {
        kotlin.jvm.internal.o.g(menuItem, "<anonymous parameter 0>");
        this.f144664d.finish();
        return true;
    }
}
