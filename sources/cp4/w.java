package cp4;

import b45.u5;
import com.tencent.mm.autogen.events.FinderSendMsgEvent;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.event.IEvent;
import dl.ad;
import nt0.b2;
import p53.s1;
import p53.z0;

/* loaded from: classes13.dex */
public class w extends com.tencent.mm.sdk.event.n {
    public w() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FinderSendMsgEvent finderSendMsgEvent = (FinderSendMsgEvent) iEvent;
        ad adVar = finderSendMsgEvent.f51667g;
        t0.D(adVar.f212300a, "", "", adVar.f212301b, adVar.f212302c, null);
        z0 z0VarA = s1.a();
        ad adVar2 = finderSendMsgEvent.f51667g;
        String str = adVar2.f212301b;
        ((u5) z0VarA).Fa(str, adVar2.f212303d, b2.A(str), 0);
        return false;
    }
}
