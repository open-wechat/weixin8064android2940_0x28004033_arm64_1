package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;

/* loaded from: classes3.dex */
public final class ve implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusPreviewFinderActivity f164402d;

    public ve(TextStatusPreviewFinderActivity textStatusPreviewFinderActivity) {
        this.f164402d = textStatusPreviewFinderActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f164402d.finish();
        return false;
    }
}
