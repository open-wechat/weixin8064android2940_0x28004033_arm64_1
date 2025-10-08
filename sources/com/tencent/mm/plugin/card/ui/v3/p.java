package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.view.RefreshLoadMoreLayout;
import s65.o3;
import s65.q3;

/* loaded from: classes4.dex */
public final class p extends o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89974a;

    public p(CardHomePageV3UI cardHomePageV3UI) {
        this.f89974a = cardHomePageV3UI;
    }

    @Override // s65.o3
    public void b(int i16) {
        CardHomePageV3UI cardHomePageV3UI = this.f89974a;
        String str = cardHomePageV3UI.f89855e;
        ah0.v.V(new o(cardHomePageV3UI));
    }

    @Override // s65.o3
    public void c(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        CardHomePageV3UI cardHomePageV3UI = this.f89974a;
        String str = cardHomePageV3UI.f89855e;
        cardHomePageV3UI.getClass();
        if (cardHomePageV3UI.f89865r) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = cardHomePageV3UI.f89857g;
            if (refreshLoadMoreLayout != null) {
                refreshLoadMoreLayout.H(null);
            } else {
                kotlin.jvm.internal.o.o("mRefreshLayout");
                throw null;
            }
        }
    }

    @Override // s65.o3
    public void d(int i16, l75.a aVar, boolean z16) {
        String str = this.f89974a.f89855e;
    }

    @Override // s65.o3
    public void e(q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        String str = this.f89974a.f89855e;
    }
}
