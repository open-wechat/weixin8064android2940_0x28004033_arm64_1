package com.tencent.mm.plugin.card.ui.v3;

import android.view.MenuItem;

/* loaded from: classes4.dex */
public final class n1 implements yt4.l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89969a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MenuItem f89970b;

    public n1(VipCardListUI vipCardListUI, MenuItem menuItem) {
        this.f89969a = vipCardListUI;
        this.f89970b = menuItem;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        if (bool.booleanValue()) {
            MenuItem menuItem = this.f89970b;
            kotlin.jvm.internal.o.f(menuItem, "$menuItem");
            VipCardListUI.P6(this.f89969a, menuItem);
        }
    }
}
