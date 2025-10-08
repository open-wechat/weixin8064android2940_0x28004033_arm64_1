package qp4;

import com.tencent.mm.autogen.events.DoingInitContactEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        v55.d1 d1Var = c.f338799e;
        int i16 = ((DoingInitContactEvent) iEvent).f51440g.f212907a;
        if (i16 == 1) {
            m2.j("MicroMsg.ContactBlackListHelper", "do init start", null);
            c.f338803i = true;
        } else if (i16 == 2) {
            m2.j("MicroMsg.ContactBlackListHelper", "do init end", null);
            c.f338803i = false;
        }
        return false;
    }
}
