package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class qe implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSelectDistrictUI f122019d;

    public qe(FinderSelectDistrictUI finderSelectDistrictUI) {
        this.f122019d = finderSelectDistrictUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        int i16 = FinderSelectDistrictUI.f121047n;
        StringBuilder sb6 = new StringBuilder("complete location ");
        FinderSelectDistrictUI finderSelectDistrictUI = this.f122019d;
        sb6.append(finderSelectDistrictUI.f121049f);
        sb6.append(' ');
        sb6.append(finderSelectDistrictUI.f121050g);
        sb6.append(' ');
        sb6.append(finderSelectDistrictUI.f121051h);
        com.tencent.mm.sdk.platformtools.m2.j(finderSelectDistrictUI.f121048e, sb6.toString(), null);
        Intent intent = new Intent();
        intent.putExtra("Country", finderSelectDistrictUI.f121049f);
        intent.putExtra("Contact_Province", finderSelectDistrictUI.f121050g);
        intent.putExtra("Contact_City", finderSelectDistrictUI.f121051h);
        finderSelectDistrictUI.setResult(-1, intent);
        finderSelectDistrictUI.finish();
        return true;
    }
}
