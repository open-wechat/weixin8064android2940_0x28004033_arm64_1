package rz0;

import com.tencent.mm.autogen.events.FMsgGetNameEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.n9;
import dl.o9;

/* loaded from: classes7.dex */
public class a0 extends com.tencent.mm.sdk.event.n {
    public a0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FMsgGetNameEvent fMsgGetNameEvent = (FMsgGetNameEvent) iEvent;
        o9 o9Var = fMsgGetNameEvent.f51578h;
        n9 n9Var = fMsgGetNameEvent.f51577g;
        o9Var.f213752a = p0.e(n9Var.f213653a);
        o9 o9Var2 = fMsgGetNameEvent.f51578h;
        if (!x8.K0(o9Var2.f213752a)) {
            return false;
        }
        o9Var2.f213752a = p0.e(n9Var.f213654b);
        return false;
    }
}
