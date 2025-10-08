package com.tencent.mm.plugin.exdevice.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class v2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceFollowsUI f94157d;

    public v2(ExdeviceFollowsUI exdeviceFollowsUI) {
        this.f94157d = exdeviceFollowsUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f94157d.finish();
        return false;
    }
}
