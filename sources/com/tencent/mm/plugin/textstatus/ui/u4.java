package com.tencent.mm.plugin.textstatus.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class u4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusDetailActivity f164376d;

    public u4(TextStatusDetailActivity textStatusDetailActivity) {
        this.f164376d = textStatusDetailActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        this.f164376d.finish();
        return false;
    }
}
