package com.tencent.mm.plugin.luckymoney.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class n1 implements tw4.o4 {

    /* renamed from: d */
    public final /* synthetic */ View f138592d;

    /* renamed from: e */
    public final /* synthetic */ p1 f138593e;

    public n1(p1 p1Var, View view) {
        this.f138593e = p1Var;
        this.f138592d = view;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(tw4.g4 g4Var) {
        p1 p1Var = this.f138593e;
        String string = p1Var.f138655d.getString(R.string.gnk);
        LuckyMoneyDetailUI luckyMoneyDetailUI = p1Var.f138655d;
        int i16 = luckyMoneyDetailUI.Z1.f136492g;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (i16 == 0) {
            string = luckyMoneyDetailUI.getString(R.string.gkp);
        } else {
            g4Var.a(1, R.string.gm6);
        }
        g4Var.f(2, string);
        if (com.tencent.mm.sdk.platformtools.x8.C0(this.f138592d.getTag(), "nodelete")) {
            return;
        }
        g4Var.d(3, p1Var.f138655d.getResources().getColor(R.color.xj), p1Var.f138655d.getContext().getString(R.string.gjr));
    }
}
