package f01;

import com.tencent.mm.autogen.events.GetSafeDeviceNameEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetSafeDeviceNameEvent getSafeDeviceNameEvent = (GetSafeDeviceNameEvent) iEvent;
        getSafeDeviceNameEvent.f51755h.f213417a = d01.j.a(getSafeDeviceNameEvent.f51754g.f213278a);
        return false;
    }
}
