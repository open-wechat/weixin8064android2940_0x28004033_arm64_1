package com.tencent.mm.plugin.card.ui.v3;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes4.dex */
public final class a1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ VipCardListUI f89907d;

    public a1(VipCardListUI vipCardListUI) {
        this.f89907d = vipCardListUI;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        VipCardListUI vipCardListUI = this.f89907d;
        g4Var.d(1, vipCardListUI.getResources().getColor(R.color.f36314a31), vipCardListUI.getString(R.string.f46338t0));
    }
}
