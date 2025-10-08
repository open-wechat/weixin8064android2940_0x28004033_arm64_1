package com.tencent.mm.plugin.voip.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public final class z implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerVoipFaceBeautyUI f166985d;

    public z(RepairerVoipFaceBeautyUI repairerVoipFaceBeautyUI) {
        this.f166985d = repairerVoipFaceBeautyUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f166985d.finish();
        return true;
    }
}
