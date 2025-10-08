package b90;

import com.tencent.mm.autogen.events.EcsGiftNotifyEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes11.dex */
public class z0 extends com.tencent.mm.sdk.event.n {
    public z0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (((EcsGiftNotifyEvent) iEvent).f51445g.f213483a != 1) {
            return false;
        }
        yo3.l.INSTANCE.s3(540999734);
        return false;
    }
}
