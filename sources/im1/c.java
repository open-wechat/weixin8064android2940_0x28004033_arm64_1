package im1;

import com.tencent.mm.autogen.events.GetCardCountEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import gm1.t0;

/* loaded from: classes8.dex */
public class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetCardCountEvent getCardCountEvent = (GetCardCountEvent) iEvent;
        m2.j("MicroMsg.SubCoreCard.cardGetCountListener", "deal with card notify event GetCardCountEvent", null);
        if (!(getCardCountEvent instanceof GetCardCountEvent)) {
            return false;
        }
        t0.Ma().f254531y.postDelayed(new b(this, getCardCountEvent), 10000L);
        return false;
    }
}
