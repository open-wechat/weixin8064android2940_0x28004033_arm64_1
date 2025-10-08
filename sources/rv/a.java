package rv;

import bu0.x2;
import com.tencent.mm.autogen.events.BizPlaceTopChangeEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        x2.Ra().M1(((BizPlaceTopChangeEvent) iEvent).f51352g.f214434a);
        return true;
    }
}
