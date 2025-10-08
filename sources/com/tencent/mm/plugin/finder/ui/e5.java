package com.tencent.mm.plugin.finder.ui;

import android.view.MenuItem;

/* loaded from: classes7.dex */
public final class e5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderEditTextUI f121409d;

    public e5(FinderEditTextUI finderEditTextUI) {
        this.f121409d = finderEditTextUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderEditTextUI.f120878t;
        this.f121409d.T6();
        return true;
    }
}
