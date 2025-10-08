package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes4.dex */
public class t0 implements f65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f167690a;

    public t0(z0 z0Var) {
        this.f167690a = z0Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.LOGIC";
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.b bVar = (h65.b) obj;
        s0 s0Var = this.f167690a.f167728a;
        String str = (String) bVar.a(0);
        int iIntValue = ((Integer) bVar.a(1)).intValue();
        s0Var.getClass();
        e65.b bVarB = e65.u.b();
        bVarB.b();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LqtDetailInteractor", "closeAccount, accountType: %s", Integer.valueOf(iIntValue));
        new f(str, iIntValue).j().i(new n0(s0Var, bVarB));
        return null;
    }
}
