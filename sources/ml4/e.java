package ml4;

import com.tencent.mm.autogen.events.DeleteFavItemEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes6.dex */
public class e extends com.tencent.mm.sdk.event.n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).da().d(new d(this, ((DeleteFavItemEvent) iEvent).f51430g.f214442a));
        return true;
    }
}
