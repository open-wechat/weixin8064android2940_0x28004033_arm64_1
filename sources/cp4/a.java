package cp4;

import com.tencent.mm.autogen.events.AppBrandSendAppMsgEvent;
import com.tencent.mm.pluginsdk.model.app.t0;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        AppBrandSendAppMsgEvent appBrandSendAppMsgEvent = (AppBrandSendAppMsgEvent) iEvent;
        dl.x xVar = appBrandSendAppMsgEvent.f51330g;
        if (xVar.f214516c != null) {
            rn0.q qVar = new rn0.q();
            qVar.f347415d = "";
            qVar.G = "";
            qVar.f347471r = 2;
            dl.x xVar2 = appBrandSendAppMsgEvent.f51330g;
            qVar.f(xVar2.f214516c);
            t0.H(qVar, xVar2.f214514a, xVar2.f214515b, null, null, 0, null, null, null, null, null, null);
        } else {
            t0.D(xVar.f214514a, "", "", xVar.f214515b, 2, null);
        }
        return false;
    }
}
