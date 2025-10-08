package com.tencent.mm.plugin.emoji.ui;

import android.view.MenuItem;

/* loaded from: classes10.dex */
public final class j3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmoticonCustomCreateResultView f92624d;

    public j3(EmoticonCustomCreateResultView emoticonCustomCreateResultView) {
        this.f92624d = emoticonCustomCreateResultView;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.f92624d.finish();
        return true;
    }
}
