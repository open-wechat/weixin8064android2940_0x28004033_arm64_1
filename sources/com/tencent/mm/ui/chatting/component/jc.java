package com.tencent.mm.ui.chatting.component;

/* loaded from: classes7.dex */
public class jc implements rt.e0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tb f187606d;

    public jc(tb tbVar) {
        this.f187606d = tbVar;
    }

    @Override // rt.e0
    public void U(String str) {
        tb tbVar = this.f187606d;
        tbVar.f186947d.p().removeCallbacks(tbVar.f188121w);
        com.tencent.mm.sdk.platformtools.q3 q3VarP = tbVar.f186947d.p();
        ic icVar = new ic(this, str);
        tbVar.f188121w = icVar;
        q3VarP.postDelayed(icVar, 1000L);
    }
}
