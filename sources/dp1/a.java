package dp1;

import com.tencent.mm.autogen.events.AppActiveEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;

/* loaded from: classes10.dex */
public class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        bp1.f.ga().f17285d = ((AppActiveEvent) iEvent).f51323g.f213887a;
        return false;
    }
}
