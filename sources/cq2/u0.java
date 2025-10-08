package cq2;

import com.tencent.mm.autogen.events.GetWcPaySignEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tenpay.android.wechat.TenpayUtil;

/* loaded from: classes8.dex */
public class u0 extends com.tencent.mm.sdk.event.n {
    public u0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetWcPaySignEvent getWcPaySignEvent = (GetWcPaySignEvent) iEvent;
        if (getWcPaySignEvent == null) {
            return false;
        }
        getWcPaySignEvent.f51768h.f214574a = TenpayUtil.signWith3Des("passwd=" + getWcPaySignEvent.f51767g.f214467a);
        return false;
    }
}
