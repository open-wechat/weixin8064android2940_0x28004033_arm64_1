package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.autogen.events.WalletQueryRemittanceStatusEvent;
import dl.y10;

/* loaded from: classes7.dex */
public class te implements com.tencent.mm.storage.d8 {

    /* renamed from: d, reason: collision with root package name */
    public final WalletQueryRemittanceStatusEvent f192709d;

    public te(WalletQueryRemittanceStatusEvent walletQueryRemittanceStatusEvent) {
        this.f192709d = walletQueryRemittanceStatusEvent;
    }

    @Override // com.tencent.mm.storage.d8
    public boolean U(Object obj) {
        WalletQueryRemittanceStatusEvent walletQueryRemittanceStatusEvent = ((te) obj).f192709d;
        WalletQueryRemittanceStatusEvent walletQueryRemittanceStatusEvent2 = this.f192709d;
        walletQueryRemittanceStatusEvent2.getClass();
        if (walletQueryRemittanceStatusEvent != null && oy0.f.a(walletQueryRemittanceStatusEvent2.f52312g.f214534a, walletQueryRemittanceStatusEvent.f52312g.f214534a)) {
            y10 y10Var = walletQueryRemittanceStatusEvent2.f52313h;
            Integer numValueOf = Integer.valueOf(y10Var.f214618a);
            y10 y10Var2 = walletQueryRemittanceStatusEvent.f52313h;
            if (oy0.f.a(numValueOf, Integer.valueOf(y10Var2.f214618a)) && oy0.f.a(Boolean.valueOf(y10Var.f214619b), Boolean.valueOf(y10Var2.f214619b)) && oy0.f.a(Boolean.valueOf(y10Var.f214620c), Boolean.valueOf(y10Var2.f214620c))) {
                return true;
            }
        }
        return false;
    }
}
