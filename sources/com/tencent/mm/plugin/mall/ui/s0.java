package com.tencent.mm.plugin.mall.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import wq4.wt6;
import wq4.xt6;

/* loaded from: classes10.dex */
public class s0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ MallIndexOSUIv2 f139705d;

    public s0(MallIndexOSUIv2 mallIndexOSUIv2) {
        this.f139705d = mallIndexOSUIv2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String[] strArr;
        MallIndexOSUIv2 mallIndexOSUIv2 = this.f139705d;
        rf4.s1 s1Var = mallIndexOSUIv2.A;
        wt6 wt6Var = s1Var.f345126r;
        boolean z16 = s1Var.f345127s;
        if (z16) {
            strArr = new String[wt6Var.f413721d.size() + 1];
            strArr[wt6Var.f413721d.size()] = mallIndexOSUIv2.getString(R.string.kmz);
        } else {
            strArr = new String[wt6Var.f413721d.size()];
        }
        String[] strArr2 = strArr;
        for (int i16 = 0; i16 < wt6Var.f413721d.size(); i16++) {
            strArr2[i16] = yy0.j1.b(((xt6) wt6Var.f413721d.get(i16)).f414636d);
        }
        tw4.e1.h(mallIndexOSUIv2.getContext(), null, strArr2, null, false, new r0(this, wt6Var, z16));
        return true;
    }
}
