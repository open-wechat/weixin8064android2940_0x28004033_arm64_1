package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class z0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f152246d;

    public z0(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f152246d = colorfulSelfQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ColorfulSelfQRCodeUI colorfulSelfQRCodeUI = this.f152246d;
        yp3.d.a(yp3.d.f438354a, 21, ((v) colorfulSelfQRCodeUI.component(v.class)).K3(), null, null, 12, null);
        rp3.y yVar = colorfulSelfQRCodeUI.f150766x;
        yVar.b();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = yVar.f347721d;
        if (i1Var == null) {
            return true;
        }
        i1Var.u();
        return true;
    }
}
