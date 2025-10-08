package com.tencent.mm.plugin.shake.ui;

import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class n implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShakeItemListUI f152558d;

    public n(ShakeItemListUI shakeItemListUI) {
        this.f152558d = shakeItemListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ShakeItemListUI shakeItemListUI = this.f152558d;
        String string = shakeItemListUI.getString(R.string.i8f);
        ShakeItemListUI shakeItemListUI2 = this.f152558d;
        tw4.e1.J(shakeItemListUI, true, string, "", shakeItemListUI2.getString(R.string.sl), shakeItemListUI2.getString(R.string.sg), new m(this), null);
        return true;
    }
}
