package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes10.dex */
public class t5 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MMTextInputUI f197420d;

    public t5(MMTextInputUI mMTextInputUI) {
        this.f197420d = mMTextInputUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        MMTextInputUI mMTextInputUI = this.f197420d;
        mMTextInputUI.L6(mMTextInputUI.f196855e.getText());
        Intent intent = new Intent();
        intent.putExtra("key_result", mMTextInputUI.f196855e.getText());
        mMTextInputUI.setResult(-1, intent);
        mMTextInputUI.finish();
        return true;
    }
}
