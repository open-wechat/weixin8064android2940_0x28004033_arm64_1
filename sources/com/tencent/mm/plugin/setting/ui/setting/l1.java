package com.tencent.mm.plugin.setting.ui.setting;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public final class l1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ ColorfulSelfQRCodeUI f151766d;

    public l1(ColorfulSelfQRCodeUI colorfulSelfQRCodeUI) {
        this.f151766d = colorfulSelfQRCodeUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        ColorfulSelfQRCodeUI activity = this.f151766d;
        kotlin.jvm.internal.o.g(activity, "activity");
        yp3.d.a(yp3.d.f438354a, 21, ((v) d05.z.f207384a.a(activity).a(v.class)).K3(), null, null, 12, null);
        rp3.y yVar = activity.f150766x;
        yVar.b();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = yVar.f347721d;
        if (i1Var == null) {
            return true;
        }
        i1Var.u();
        return true;
    }
}
