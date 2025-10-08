package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import wq4.wt6;
import wq4.xt6;

/* loaded from: classes10.dex */
public class r0 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wt6 f139696a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f139697b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ s0 f139698c;

    public r0(s0 s0Var, wt6 wt6Var, boolean z16) {
        this.f139698c = s0Var;
        this.f139696a = wt6Var;
        this.f139697b = z16;
    }

    @Override // tw4.c1
    public void l(int i16) {
        wt6 wt6Var = this.f139696a;
        int size = wt6Var.f413721d.size();
        s0 s0Var = this.f139698c;
        if (i16 < size) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", yy0.j1.b(((xt6) wt6Var.f413721d.get(i16)).f414637e));
            intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
            com.tencent.mm.wallet_core.ui.r1.W(s0Var.f139705d.getContext(), intent);
            return;
        }
        if (this.f139697b) {
            MallIndexOSUIv2 mallIndexOSUIv2 = s0Var.f139705d;
            mallIndexOSUIv2.getClass();
            oq4.l.m(mallIndexOSUIv2, "wallet_core", ".ui.WalletSwitchWalletCurrencyUI", 1);
        }
    }
}
