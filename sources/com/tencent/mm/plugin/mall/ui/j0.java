package com.tencent.mm.plugin.mall.ui;

import android.content.Intent;
import wq4.wt6;
import wq4.xt6;

/* loaded from: classes10.dex */
public class j0 implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wt6 f139636a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f139637b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k0 f139638c;

    public j0(k0 k0Var, wt6 wt6Var, boolean z16) {
        this.f139638c = k0Var;
        this.f139636a = wt6Var;
        this.f139637b = z16;
    }

    @Override // tw4.c1
    public void l(int i16) {
        wt6 wt6Var = this.f139636a;
        int size = wt6Var.f413721d.size();
        k0 k0Var = this.f139638c;
        if (i16 < size) {
            Intent intent = new Intent();
            intent.putExtra("rawUrl", yy0.j1.b(((xt6) wt6Var.f413721d.get(i16)).f414637e));
            intent.putExtra(com.tencent.mm.ui.x2.f199149r, true);
            com.tencent.mm.wallet_core.ui.r1.W(k0Var.f139649d.getContext(), intent);
            return;
        }
        if (this.f139637b) {
            MallIndexOSUI mallIndexOSUI = k0Var.f139649d;
            mallIndexOSUI.getClass();
            oq4.l.m(mallIndexOSUI, "wallet_core", ".ui.WalletSwitchWalletCurrencyUI", 1);
        }
    }
}
