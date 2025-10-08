package pb0;

import com.tencent.mm.autogen.events.RequestEnterWalletEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.jr;

/* loaded from: classes.dex */
public final class p1 extends com.tencent.mm.sdk.event.n {
    public p1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RequestEnterWalletEvent event = (RequestEnterWalletEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        a3 a3Var = (a3) bv4.n0.c(a3.class);
        jr jrVar = event.f52040g;
        a3Var.ga(jrVar.f213304a, jrVar.f213305b);
        return true;
    }
}
