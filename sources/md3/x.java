package md3;

import com.tencent.mm.autogen.events.BroadcastEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class x extends com.tencent.mm.sdk.event.n {
    public x() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (((BroadcastEvent) iEvent).f51360g.f212672a == 4) {
            m2.j("OfflineBroadcastEventIListener", "receive old disaster event", null);
            com.tencent.mm.plugin.offline.c0.da().ya().a(0, 0);
        }
        return false;
    }
}
