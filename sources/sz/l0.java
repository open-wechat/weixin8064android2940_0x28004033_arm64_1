package sz;

import com.tencent.mm.autogen.events.KvReportEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import dl.ki;

/* loaded from: classes8.dex */
public class l0 extends com.tencent.mm.sdk.event.n {
    public l0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ki kiVar;
        KvReportEvent kvReportEvent = (KvReportEvent) iEvent;
        ny1.b bVar = (ny1.b) bv4.n0.c(ny1.b.class);
        bVar.getClass();
        if (kvReportEvent == null || (kiVar = kvReportEvent.f51807g) == null) {
            return false;
        }
        long j16 = kiVar.f213418a;
        if (j16 == 18762 || j16 == 11108 || j16 == 11110 || !a3.q()) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).h(new ny1.a(bVar, kvReportEvent), "callbackOfKvReportEvent_tasks");
        return false;
    }
}
