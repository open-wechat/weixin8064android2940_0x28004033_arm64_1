package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;
import tw4.t4;
import wq4.fr;
import wq4.qr;

/* loaded from: classes4.dex */
public final class s implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ fr f89987d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89988e;

    public s(fr frVar, CardHomePageV3UI cardHomePageV3UI) {
        this.f89987d = frVar;
        this.f89988e = cardHomePageV3UI;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 0) {
            fr frVar = this.f89987d;
            int i17 = frVar.f399315e;
            if (i17 == 1) {
                um1.d.j((MMActivity) this.f89988e.getContext(), frVar.f399316f, 0);
            } else {
                if (i17 != 2) {
                    return;
                }
                qr qrVar = frVar.f399317g;
                um1.d.f(qrVar.f408458d, qrVar.f408459e, qrVar.f408460f);
            }
        }
    }
}
