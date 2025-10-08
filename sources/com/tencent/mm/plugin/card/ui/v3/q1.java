package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;
import tw4.t4;
import wq4.qr;

/* loaded from: classes4.dex */
public final class q1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89981d;

    public q1(VipCardListUI vipCardListUI) {
        this.f89981d = vipCardListUI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        VipCardListUI vipCardListUI = this.f89981d;
        if (itemId == 1) {
            vipCardListUI.B = true;
            qr qrVar = vipCardListUI.G;
            kotlin.jvm.internal.o.d(qrVar);
            String str = qrVar.f408458d;
            qr qrVar2 = vipCardListUI.G;
            kotlin.jvm.internal.o.d(qrVar2);
            String str2 = qrVar2.f408459e;
            qr qrVar3 = vipCardListUI.G;
            kotlin.jvm.internal.o.d(qrVar3);
            um1.d.f(str, str2, qrVar3.f408460f);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 7);
            return;
        }
        if (menuItem.getItemId() == 2) {
            qr qrVar4 = vipCardListUI.D;
            kotlin.jvm.internal.o.d(qrVar4);
            String str3 = qrVar4.f408458d;
            qr qrVar5 = vipCardListUI.D;
            kotlin.jvm.internal.o.d(qrVar5);
            String str4 = qrVar5.f408459e;
            qr qrVar6 = vipCardListUI.D;
            kotlin.jvm.internal.o.d(qrVar6);
            um1.d.f(str3, str4, qrVar6.f408460f);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(19747, 1, 2);
        }
    }
}
