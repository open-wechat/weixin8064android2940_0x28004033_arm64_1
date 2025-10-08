package com.tencent.mm.plugin.remittance.ui;

import wq4.y45;

/* loaded from: classes10.dex */
public class p4 implements Runnable {

    /* renamed from: d */
    public boolean f148575d = false;

    /* renamed from: e */
    public final /* synthetic */ y45 f148576e;

    /* renamed from: f */
    public final /* synthetic */ q4 f148577f;

    public p4(q4 q4Var, y45 y45Var) {
        this.f148577f = q4Var;
        this.f148576e = y45Var;
    }

    @Override // java.lang.Runnable
    public void run() throws ClassNotFoundException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceDetailUI", "WalletGetUserInfoEvent callback() hasCallback:%s", Boolean.valueOf(this.f148575d));
        if (!this.f148575d) {
            q4 q4Var = this.f148577f;
            RemittanceDetailUI.O6(q4Var.f148597d, this.f148576e, q4Var.f148595b, q4Var.f148596c);
        }
        this.f148575d = true;
    }
}
