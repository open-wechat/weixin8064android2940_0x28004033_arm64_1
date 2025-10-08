package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;
import dl.w10;

/* loaded from: classes7.dex */
public class k4 implements com.tencent.mm.storage.d8 {

    /* renamed from: d, reason: collision with root package name */
    public final WalletQueryHbStatusEvent f191621d;

    public k4(WalletQueryHbStatusEvent walletQueryHbStatusEvent) {
        this.f191621d = walletQueryHbStatusEvent;
    }

    @Override // com.tencent.mm.storage.d8
    public boolean U(Object obj) {
        WalletQueryHbStatusEvent walletQueryHbStatusEvent = ((k4) obj).f191621d;
        WalletQueryHbStatusEvent walletQueryHbStatusEvent2 = this.f191621d;
        walletQueryHbStatusEvent2.getClass();
        if (walletQueryHbStatusEvent != null && oy0.f.a(walletQueryHbStatusEvent2.f52310g.f214315a, walletQueryHbStatusEvent.f52310g.f214315a)) {
            w10 w10Var = walletQueryHbStatusEvent2.f52311h;
            Integer numValueOf = Integer.valueOf(w10Var.f214437a);
            w10 w10Var2 = walletQueryHbStatusEvent.f52311h;
            if (oy0.f.a(numValueOf, Integer.valueOf(w10Var2.f214437a)) && oy0.f.a(Integer.valueOf(w10Var.f214438b), Integer.valueOf(w10Var2.f214438b)) && oy0.f.a(Integer.valueOf(w10Var.f214439c), Integer.valueOf(w10Var2.f214439c))) {
                return true;
            }
        }
        return false;
    }
}
