package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class l3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelectSexUI f151768d;

    public l3(SelectSexUI selectSexUI) {
        this.f151768d = selectSexUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        int i16 = SelectSexUI.f150798i;
        SelectSexUI selectSexUI = this.f151768d;
        selectSexUI.getClass();
        nt0.na naVarA = nt0.na.a();
        int i17 = selectSexUI.f150802h;
        if (i17 != -1) {
            naVarA.f314349b = i17;
        }
        ((lv0.b0) ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ma()).f(new s53.h0(1, nt0.na.e(naVarA)));
        com.tencent.mm.plugin.report.service.c1.e(4, 4);
        selectSexUI.finish();
        return true;
    }
}
