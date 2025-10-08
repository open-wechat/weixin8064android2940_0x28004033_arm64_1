package com.tencent.mm.plugin.recharge.ui;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes13.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ih3.a f145932d;

    /* renamed from: e */
    public final /* synthetic */ e0 f145933e;

    public d0(e0 e0Var, ih3.a aVar) {
        this.f145933e = e0Var;
        this.f145932d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        e0 e0Var = this.f145933e;
        e0Var.f145937e.f145971a.K.b(this.f145932d);
        PhoneRechargeUI phoneRechargeUI = e0Var.f145937e.f145971a;
        String str = e0Var.f145936d;
        phoneRechargeUI.getClass();
        m2.j("MicroMsg.PhoneRechargeUI", "do scene: %s", str);
        j1.d().g(new ih3.g(str, 0));
    }
}
