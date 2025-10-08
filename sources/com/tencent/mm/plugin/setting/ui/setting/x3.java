package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.MenuItem;

/* loaded from: classes.dex */
public class x3 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SelfQRCodeUI f152175d;

    public x3(SelfQRCodeUI selfQRCodeUI) {
        this.f152175d = selfQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        String str = SelfQRCodeUI.D;
        SelfQRCodeUI selfQRCodeUI = this.f152175d;
        selfQRCodeUI.getClass();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) selfQRCodeUI, 1, false);
        i1Var.f198461i = new o3(selfQRCodeUI);
        i1Var.f198469q = new p3(selfQRCodeUI);
        i1Var.u();
        return true;
    }
}
