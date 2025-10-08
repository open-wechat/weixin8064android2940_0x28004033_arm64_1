package hz0;

import com.tencent.mm.autogen.events.WalletQueryAAStatusEvent;
import com.tencent.mm.sdk.event.IEvent;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class f0 extends com.tencent.mm.sdk.event.n {
    public f0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        int i16;
        WalletQueryAAStatusEvent walletQueryAAStatusEvent = (WalletQueryAAStatusEvent) iEvent;
        String str = walletQueryAAStatusEvent.f52308g.f214140a;
        kz0.d dVarAa = fz0.e.aa();
        dVarAa.getClass();
        HashMap map = (HashMap) kz0.d.f294648g;
        if (map.containsKey(str)) {
            i16 = ((kz0.c) map.get(str)).field_status;
        } else {
            kz0.c cVarG0 = dVarAa.G0(str);
            if (cVarG0 != null) {
                map.put(str, cVarG0);
                i16 = cVarG0.field_status;
            } else {
                i16 = -1;
            }
        }
        walletQueryAAStatusEvent.f52309h.f214199a = i16;
        return false;
    }
}
