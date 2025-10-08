package com.tencent.mm.plugin.wallet.balance.model.lqt;

/* loaded from: classes10.dex */
public class z2 implements f65.e {

    /* renamed from: a */
    public final /* synthetic */ a3 f167736a;

    public z2(a3 a3Var) {
        this.f167736a = a3Var;
    }

    @Override // f65.e
    public String a() {
        return "Vending.UI";
    }

    public e65.d b(int i16, int i17, int i18) {
        return ((e65.q) e65.u.g(Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18))).u(this);
    }

    @Override // a65.a
    public Object call(Object obj) {
        h65.c cVar = (h65.c) obj;
        this.f167736a.f167590a.e(((Integer) cVar.a(0)).intValue(), ((Integer) cVar.a(1)).intValue(), ((Integer) cVar.a(2)).intValue());
        return null;
    }
}
