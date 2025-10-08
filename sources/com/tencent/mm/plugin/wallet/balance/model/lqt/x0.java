package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes4.dex */
public class x0 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f167721a;

    public x0(z0 z0Var) {
        this.f167721a = z0Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        String str = (String) obj;
        s0 s0Var = this.f167721a.f167728a;
        s0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "lqtOnClickRedDotReq, redDotID: %s", str);
        e65.b bVarB = e65.u.b();
        bVarB.b();
        new b0(str).j().i(new r0(s0Var, bVarB));
        return null;
    }
}
