package com.tencent.mm.plugin.product.ui;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class n implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallGalleryUI f144513d;

    public n(MallGalleryUI mallGalleryUI) {
        this.f144513d = mallGalleryUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Resources.NotFoundException {
        oq4.l.g("favorite");
        MallGalleryUI mallGalleryUI = this.f144513d;
        tw4.e1.h(mallGalleryUI.getContext(), null, mallGalleryUI.getResources().getStringArray(R.array.y), null, false, new m(this));
        return true;
    }
}
