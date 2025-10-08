package com.tencent.mm.plugin.nearlife.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import tw4.e1;

/* loaded from: classes10.dex */
public class x implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearLifeCreatePoiUI f143526d;

    public x(NearLifeCreatePoiUI nearLifeCreatePoiUI) {
        this.f143526d = nearLifeCreatePoiUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = NearLifeCreatePoiUI.A;
        NearLifeCreatePoiUI nearLifeCreatePoiUI = this.f143526d;
        nearLifeCreatePoiUI.getClass();
        e1.n(nearLifeCreatePoiUI, R.string.h9e, R.string.h9k, new z(nearLifeCreatePoiUI), null);
        return true;
    }
}
