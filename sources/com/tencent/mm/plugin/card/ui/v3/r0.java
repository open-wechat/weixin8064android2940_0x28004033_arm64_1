package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;
import tw4.t4;
import wq4.qr;

/* loaded from: classes4.dex */
public final class r0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qr f89983d;

    public r0(qr qrVar) {
        this.f89983d = qrVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            qr qrVar = this.f89983d;
            um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 2, 2);
        }
    }
}
