package i14;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class w extends com.tencent.mm.sdk.event.n {
    public w() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        m2.j("MicroMsg.SoterDynamicConfigUpdatedEventListener", "dynamic config updated.", null);
        g0.f();
        return true;
    }
}
