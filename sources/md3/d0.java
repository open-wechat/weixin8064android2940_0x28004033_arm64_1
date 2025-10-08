package md3;

import com.tencent.mm.autogen.events.WalletOfflineSetCardSerialEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes10.dex */
public class d0 extends com.tencent.mm.sdk.event.n {
    public d0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WalletOfflineSetCardSerialEvent walletOfflineSetCardSerialEvent = (WalletOfflineSetCardSerialEvent) iEvent;
        if (x8.K0(walletOfflineSetCardSerialEvent.f52304g.f213807a)) {
            return false;
        }
        pd3.l.s(walletOfflineSetCardSerialEvent.f52304g.f213807a);
        return false;
    }
}
