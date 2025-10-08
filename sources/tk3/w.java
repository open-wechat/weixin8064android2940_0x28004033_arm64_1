package tk3;

import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public class w extends com.tencent.mm.sdk.event.n {
    public w() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RevokeMsgEvent revokeMsgEvent = (RevokeMsgEvent) iEvent;
        m2.j("RevokeMsgListener", "receive revoke msg", null);
        rk3.p.da().Ba(revokeMsgEvent.f52060g.f212651c.V0(), revokeMsgEvent.f52060g.f212651c, null);
        return false;
    }
}
