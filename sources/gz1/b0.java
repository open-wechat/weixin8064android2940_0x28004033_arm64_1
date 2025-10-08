package gz1;

import com.tencent.mm.autogen.events.SnsBehaviorNotifyFinderEvent;
import com.tencent.mm.sdk.event.IEvent;
import rd5.t0;

/* loaded from: classes4.dex */
public class b0 extends com.tencent.mm.sdk.event.n {
    public b0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((t0) t0.f344539d).B(new a0(this, (SnsBehaviorNotifyFinderEvent) iEvent));
        return false;
    }
}
