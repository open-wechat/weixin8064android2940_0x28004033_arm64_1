package u53;

import com.tencent.mm.autogen.events.DoingInitContactEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.b2;

/* loaded from: classes.dex */
public class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        int i16 = ((DoingInitContactEvent) iEvent).f51440g.f212907a;
        if (i16 == 1) {
            m2.j("MicroMsg.TAG", "do init start", null);
            b2.f314096b = true;
        } else if (i16 == 2) {
            m2.j("MicroMsg.TAG", "do init end", null);
            b2.f314096b = false;
        }
        return false;
    }
}
