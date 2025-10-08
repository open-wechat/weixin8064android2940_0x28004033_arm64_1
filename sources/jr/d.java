package jr;

import com.tencent.mm.autogen.events.FindMoreFriendEntryRedDotEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes9.dex */
public class d extends com.tencent.mm.sdk.event.n {
    public d() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        x01.f fVarFa = x01.f.fa();
        fVarFa.getClass();
        ((rd5.t0) rd5.t0.f344539d).h(new x01.c(fVarFa, (FindMoreFriendEntryRedDotEvent) iEvent), "Ai_thread");
        return false;
    }
}
