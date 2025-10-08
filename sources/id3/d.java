package id3;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        hd3.p.aa().fa().f143615b.a();
        hd3.p.aa().ga().f143615b.a();
        m2.j("DismissAllNotificationListener", "dismiss all fail msg notification", null);
        return false;
    }
}
