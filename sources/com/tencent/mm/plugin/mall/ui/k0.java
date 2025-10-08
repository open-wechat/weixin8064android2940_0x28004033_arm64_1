package com.tencent.mm.plugin.mall.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import wq4.wt6;
import wq4.xt6;

/* loaded from: classes10.dex */
public class k0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallIndexOSUI f139649d;

    public k0(MallIndexOSUI mallIndexOSUI) {
        this.f139649d = mallIndexOSUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String[] strArr;
        MallIndexOSUI mallIndexOSUI = this.f139649d;
        rf4.s1 s1Var = mallIndexOSUI.f139501x;
        wt6 wt6Var = s1Var.f345126r;
        boolean z16 = s1Var.f345127s;
        if (z16) {
            strArr = new String[wt6Var.f413721d.size() + 1];
            strArr[wt6Var.f413721d.size()] = mallIndexOSUI.getString(R.string.kmz);
        } else {
            strArr = new String[wt6Var.f413721d.size()];
        }
        String[] strArr2 = strArr;
        for (int i16 = 0; i16 < wt6Var.f413721d.size(); i16++) {
            strArr2[i16] = yy0.j1.b(((xt6) wt6Var.f413721d.get(i16)).f414636d);
        }
        tw4.e1.h(mallIndexOSUI.getContext(), null, strArr2, null, false, new j0(this, wt6Var, z16));
        return true;
    }
}
