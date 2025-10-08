package eq3;

import com.tencent.mm.autogen.events.ShakeMessageStorageNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;
import ht4.q0;

/* loaded from: classes9.dex */
public class d0 extends wo4.a {
    public d0(h0 h0Var) {
    }

    @Override // wo4.a
    public IEvent a(String str) {
        ShakeMessageStorageNotifyEvent shakeMessageStorageNotifyEvent = new ShakeMessageStorageNotifyEvent();
        shakeMessageStorageNotifyEvent.f52114g.getClass();
        return shakeMessageStorageNotifyEvent;
    }

    @Override // wo4.a
    public q0 b() {
        return h0.sa();
    }
}
