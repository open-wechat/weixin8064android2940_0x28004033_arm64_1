package jr;

import com.tencent.mm.autogen.events.WeChatFrontBackEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.e20;

/* loaded from: classes8.dex */
public class p extends com.tencent.mm.sdk.event.n {
    public p() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        e20 e20Var;
        WeChatFrontBackEvent weChatFrontBackEvent = (WeChatFrontBackEvent) iEvent;
        x01.i iVar = (x01.i) bv4.n0.c(x01.i.class);
        iVar.getClass();
        if (weChatFrontBackEvent == null || (e20Var = weChatFrontBackEvent.f52319g) == null || e20Var.f212678a != 8) {
            return false;
        }
        iVar.aa("4", e20Var.f212679b);
        return false;
    }
}
