package fn3;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rg0.j1;

/* loaded from: classes.dex */
public final class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!j1.a() || event.f51400g.f214046a != 193) {
            return false;
        }
        m2.j("MicroMsg.ScanPassportResUpdateListener", "[callback] file update, type: " + event.f51400g.f214046a + ", subType:" + event.f51400g.f214047b + ", version\uff1a" + event.f51400g.f214049d + ", filePath: " + event.f51400g.f214048c, null);
        if (!j1.j()) {
            m2.e("MicroMsg.ScanPassportResUpdateListener", "[callback] kernel extension was not invoked, skip this time", null);
            return false;
        }
        ((t0) t0.f344539d).h(new n(event), "MicroMsg.ScanPassportResUpdateListener");
        return false;
    }
}
