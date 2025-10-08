package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes.dex */
public class l2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditSignatureUI f151767d;

    public l2(EditSignatureUI editSignatureUI) {
        this.f151767d = editSignatureUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        EditSignatureUI editSignatureUI = this.f151767d;
        editSignatureUI.hideVKB();
        editSignatureUI.finish();
        return true;
    }
}
