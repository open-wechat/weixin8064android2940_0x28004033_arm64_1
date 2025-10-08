package jr;

import com.tencent.mm.autogen.events.WeChatTabRedDotEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class g extends com.tencent.mm.sdk.event.n {
    public g() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WeChatTabRedDotEvent weChatTabRedDotEvent = (WeChatTabRedDotEvent) iEvent;
        x01.f fVarFa = x01.f.fa();
        fVarFa.getClass();
        if (weChatTabRedDotEvent == null || weChatTabRedDotEvent.f52320g == null) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).A("aireddot_" + weChatTabRedDotEvent.f52320g.f212778a);
        rd5.u0 u0Var = rd5.t0.f344539d;
        ((rd5.t0) u0Var).k(new x01.d(fVarFa, weChatTabRedDotEvent), 500L, "aireddot_" + weChatTabRedDotEvent.f52320g.f212778a);
        return false;
    }
}
