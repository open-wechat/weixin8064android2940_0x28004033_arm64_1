package tk3;

import com.tencent.mm.autogen.events.JsApiOpenC2CTransferMsgViewEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes10.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        return rk3.p.da().aa((JsApiOpenC2CTransferMsgViewEvent) iEvent, true);
    }
}
