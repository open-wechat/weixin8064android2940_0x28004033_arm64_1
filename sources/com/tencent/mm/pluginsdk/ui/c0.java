package com.tencent.mm.pluginsdk.ui;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class c0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ BioHelperUI f179621d;

    public c0(BioHelperUI bioHelperUI) {
        this.f179621d = bioHelperUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        this.f179621d.finish();
        return true;
    }
}
