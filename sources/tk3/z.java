package tk3;

import com.tencent.mm.autogen.events.WalletQueryRemittanceStatusEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.y10;

/* loaded from: classes10.dex */
public class z extends com.tencent.mm.sdk.event.n {
    public z() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WalletQueryRemittanceStatusEvent walletQueryRemittanceStatusEvent = (WalletQueryRemittanceStatusEvent) iEvent;
        yk3.c cVarG0 = rk3.p.da().ma().G0(walletQueryRemittanceStatusEvent.f52312g.f214534a);
        m2.j("MicroMsg.WalletQueryRemittanceStatusEventListener", "find record\uff1a%s", walletQueryRemittanceStatusEvent.f52312g.f214534a);
        y10 y10Var = walletQueryRemittanceStatusEvent.f52313h;
        if (cVarG0 != null) {
            y10Var.f214618a = cVarG0.field_receiveStatus;
            y10Var.f214619b = cVarG0.field_isSend;
            y10Var.f214620c = cVarG0.field_hasClicked;
        } else {
            m2.j("MicroMsg.WalletQueryRemittanceStatusEventListener", "fail\uff1acan not find record", null);
            y10Var.f214618a = -2;
            y10Var.f214619b = false;
            y10Var.f214620c = false;
        }
        return false;
    }
}
