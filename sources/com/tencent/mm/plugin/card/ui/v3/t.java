package com.tencent.mm.plugin.card.ui.v3;

import android.content.Context;
import android.view.MenuItem;
import wq4.fr;

/* loaded from: classes4.dex */
public final class t implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardHomePageV3UI f89993d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ fr f89994e;

    public t(CardHomePageV3UI cardHomePageV3UI, fr frVar) {
        this.f89993d = cardHomePageV3UI;
        this.f89994e = frVar;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        CardHomePageV3UI cardHomePageV3UI = this.f89993d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) cardHomePageV3UI.getContext(), 1, false);
        fr frVar = this.f89994e;
        i1Var.f198461i = new r(frVar);
        i1Var.f198469q = new s(frVar, cardHomePageV3UI);
        i1Var.u();
        return false;
    }
}
