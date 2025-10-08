package com.tencent.mm.plugin.teenmode.ui;

/* loaded from: classes7.dex */
public class o4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p4 f163189d;

    public o4(p4 p4Var) {
        this.f163189d = p4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        oq4.l.h(this.f163189d.f163198d, "teenmode", ".ui.SettingsTeenModeIntro");
        this.f163189d.f163198d.overridePendingTransition(0, 0);
        rd5.u0 u0Var = rd5.t0.f344539d;
        n4 n4Var = new n4(this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.t(n4Var, 200L, null);
    }
}
