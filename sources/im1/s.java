package im1;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import gm1.t0;

/* loaded from: classes8.dex */
public class s extends com.tencent.mm.sdk.event.n {
    public s() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        m2.j("MicroMsg.SubCoreCard.ResetCardRetryCounter", "deal with reset card retry counter event", null);
        t0.Na().f254511d.i("PendingCardId", "update PendingCardId set retryCount = 0 where retryCount >= 10");
        return false;
    }
}
