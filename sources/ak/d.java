package ak;

import com.tencent.mm.autogen.events.ExtNetSceneSendMsgEvent;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.event.IEvent;
import dl.k8;
import dl.l8;
import dv0.o1;
import dv0.t1;
import dv0.u1;

/* loaded from: classes7.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExtNetSceneSendMsgEvent extNetSceneSendMsgEvent = (ExtNetSceneSendMsgEvent) iEvent;
        t1 t1VarA = u1.a(extNetSceneSendMsgEvent.f51548g.f213386a);
        k8 k8Var = extNetSceneSendMsgEvent.f51548g;
        t1VarA.h(k8Var.f213386a);
        t1VarA.e(k8Var.f213387b);
        t1VarA.i(k8Var.f213388c);
        t1VarA.f216435f = 0;
        t1VarA.f216438i = 4;
        o1 o1VarA = t1VarA.a();
        n1 n1Var = o1VarA.f216394a;
        l8 l8Var = extNetSceneSendMsgEvent.f51549h;
        l8Var.f213489b = n1Var;
        l8Var.f213488a = o1VarA.f216395b;
        return true;
    }
}
