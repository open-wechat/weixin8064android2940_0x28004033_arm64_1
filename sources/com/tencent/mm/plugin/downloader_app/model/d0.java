package com.tencent.mm.plugin.downloader_app.model;

import com.tencent.mm.app.k2;
import com.tencent.mm.ui.widget.dialog.r1;

/* loaded from: classes9.dex */
public class d0 extends k2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f91900d;

    public d0(k0 k0Var) {
        this.f91900d = k0Var;
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        k0 k0Var = this.f91900d;
        r1 r1Var = k0Var.f91923q;
        if (r1Var == null) {
            return;
        }
        com.tencent.mm.ui.widget.dialog.g0 g0Var = r1Var.f198589c;
        if (g0Var != null) {
            g0Var.dismiss();
        }
        k0Var.f91923q = null;
        k0Var.f91925s.dead();
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
    }
}
