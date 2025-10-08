package com.tencent.mm.plugin.card.ui;

import android.view.MenuItem;

/* loaded from: classes9.dex */
public class v2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ CardListSelectedUI f89804d;

    public v2(CardListSelectedUI cardListSelectedUI) {
        this.f89804d = cardListSelectedUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        CardListSelectedUI cardListSelectedUI = this.f89804d;
        if (!cardListSelectedUI.f89504o && cardListSelectedUI.K.f254374o) {
            cardListSelectedUI.L6(true);
            fm1.c0 c0VarSa = gm1.t0.sa();
            gm1.a aVar = cardListSelectedUI.K;
            c0VarSa.b(aVar.f254369j, um1.a0.z(aVar.f254367h), 1, 3);
        } else {
            cardListSelectedUI.x();
        }
        return true;
    }
}
