package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class h0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulChatroomQRCodeUI f151621d;

    public h0(ColorfulChatroomQRCodeUI colorfulChatroomQRCodeUI) {
        this.f151621d = colorfulChatroomQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        rp3.y yVar = this.f151621d.f150749t;
        yVar.f347720c = true;
        yVar.b();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = yVar.f347721d;
        if (i1Var != null) {
            i1Var.u();
        }
        yp3.d.a(yp3.d.f438354a, 21, 99, null, null, 12, null);
        return true;
    }
}
