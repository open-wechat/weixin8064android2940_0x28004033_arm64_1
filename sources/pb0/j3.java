package pb0;

import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.w10;

/* loaded from: classes10.dex */
public final class j3 extends com.tencent.mm.sdk.event.n {
    public j3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WalletQueryHbStatusEvent event = (WalletQueryHbStatusEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        rf4.k1 k1VarO0 = ((a3) bv4.n0.c(a3.class)).Ba().O0(event.f52310g.f214315a);
        if (k1VarO0 == null) {
            return false;
        }
        int i16 = k1VarO0.field_hbType;
        w10 w10Var = event.f52311h;
        w10Var.f214437a = i16;
        w10Var.f214438b = k1VarO0.field_hbStatus;
        w10Var.f214439c = k1VarO0.field_receiveStatus;
        return false;
    }
}
