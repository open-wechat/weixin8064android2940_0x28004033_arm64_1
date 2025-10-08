package com.tencent.mm.plugin.card.ui;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class a4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CardShopUI f89552d;

    public a4(CardShopUI cardShopUI) {
        this.f89552d = cardShopUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        fm1.j0 j0VarIa = gm1.t0.Ia();
        CardShopUI cardShopUI = this.f89552d;
        j0VarIa.a(cardShopUI.f89529i, cardShopUI);
        if (j0VarIa.f231697h != null) {
            rg0.j1.n().f345592b.d(j0VarIa.f231697h);
        }
    }
}
