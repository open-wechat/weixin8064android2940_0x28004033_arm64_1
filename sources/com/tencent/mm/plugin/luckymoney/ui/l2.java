package com.tencent.mm.plugin.luckymoney.ui;

import wq4.y45;

/* loaded from: classes10.dex */
public class l2 implements Runnable {

    /* renamed from: d */
    public boolean f138499d = false;

    /* renamed from: e */
    public final /* synthetic */ y45 f138500e;

    /* renamed from: f */
    public final /* synthetic */ m2 f138501f;

    public l2(m2 m2Var, y45 y45Var) {
        this.f138501f = m2Var;
        this.f138500e = y45Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyDetailUI", "WalletGetUserInfoEvent callback() hasCallback:%s", Boolean.valueOf(this.f138499d));
        if (!this.f138499d) {
            m2 m2Var = this.f138501f;
            LuckyMoneyDetailUI.P6(m2Var.f138557d, this.f138500e, m2Var.f138555b, m2Var.f138556c);
        }
        this.f138499d = true;
    }
}
