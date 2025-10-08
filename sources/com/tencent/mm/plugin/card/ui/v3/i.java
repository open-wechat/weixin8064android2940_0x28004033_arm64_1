package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.t4;

/* loaded from: classes4.dex */
public final class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89948d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f89949e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f89950f;

    public i(CardHomePageV3UI cardHomePageV3UI, String str, String str2) {
        this.f89948d = cardHomePageV3UI;
        this.f89949e = str;
        this.f89950f = str2;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 1) {
            CardHomePageV3UI cardHomePageV3UI = this.f89948d;
            cardHomePageV3UI.getClass();
            String cardId = this.f89949e;
            kotlin.jvm.internal.o.g(cardId, "cardId");
            String userCardId = this.f89950f;
            kotlin.jvm.internal.o.g(userCardId, "userCardId");
            m2.j(cardHomePageV3UI.f89855e, "do remove recently: " + cardId + ", " + userCardId, null);
            km1.d dVar = new km1.d(cardId, userCardId);
            dVar.f66560i = true;
            ma5.g gVarJ = dVar.j();
            kotlin.jvm.internal.o.f(gVarJ, "run(...)");
            ah0.v.S(gVarJ, new n(cardHomePageV3UI, userCardId)).m(cardHomePageV3UI);
        }
    }
}
