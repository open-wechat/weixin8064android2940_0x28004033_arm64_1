package u00;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import qb2.nc;
import rg0.j1;
import zd2.x0;

/* loaded from: classes6.dex */
public final class p extends com.tencent.mm.sdk.event.n {
    public p() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        if (!j1.a()) {
            return false;
        }
        nc ncVar = nc.f334681a;
        x0 x0Var = (x0) ncVar.i(x0.class);
        if (x0Var != null) {
            m2.j("Finder.FinderLiveService", "receive logoutEvent, liveId:" + x0Var.f444317q.getLong(0), null);
            nc.R(ncVar, false, null, 3, null);
        }
        return false;
    }
}
