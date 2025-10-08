package com.tencent.mm.plugin.luckymoney.ui;

import wq4.em3;

/* loaded from: classes10.dex */
public class wm implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ xm f138997d;

    public wm(xm xmVar) {
        this.f138997d = xmVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        em3 em3Var = this.f138997d.f139040a;
        if (em3Var.f398301i == 1 || em3Var.f398305p == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyPickEnvelopeUI", "envelope has expired do nothing", null);
        }
    }
}
