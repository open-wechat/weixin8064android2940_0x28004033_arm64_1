package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class h implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89944d;

    public h(CardHomePageV3UI cardHomePageV3UI) {
        this.f89944d = cardHomePageV3UI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        CardHomePageV3UI cardHomePageV3UI = this.f89944d;
        g4Var.d(1, cardHomePageV3UI.getResources().getColor(R.color.f36314a31), cardHomePageV3UI.getString(R.string.f46478x1));
    }
}
