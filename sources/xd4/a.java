package xd4;

import com.tencent.mm.autogen.events.CheckVoipCSIsStartedEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import dl.w2;

/* loaded from: classes11.dex */
public class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckVoipCSIsStartedEvent checkVoipCSIsStartedEvent = (CheckVoipCSIsStartedEvent) iEvent;
        if (checkVoipCSIsStartedEvent instanceof CheckVoipCSIsStartedEvent) {
            w2 w2Var = checkVoipCSIsStartedEvent.f51404g;
            boolean z16 = true;
            if (com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n != 1 && com.tencent.mm.plugin.voip_cs.model.g.fa().f167207n != 2) {
                z16 = false;
            }
            w2Var.f214440a = z16;
        }
        return false;
    }
}
