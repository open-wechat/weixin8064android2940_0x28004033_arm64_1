package ae3;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rg0.j1;

/* loaded from: classes.dex */
public final class n extends com.tencent.mm.sdk.event.n {

    /* renamed from: d, reason: collision with root package name */
    public static final l f2728d = new l(null);

    public n() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        CheckResUpdateCacheFileEvent event = (CheckResUpdateCacheFileEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!j1.a() || event.f51400g.f214046a != 182) {
            return false;
        }
        m2.j("MicroMsg.PalmPrintResUpdateListener", "[callback] file update, type: " + event.f51400g.f214046a + ", subType:" + event.f51400g.f214047b + ", version\uff1a" + event.f51400g.f214049d + ", fileUpdated: " + event.f51400g.f214050e + ", filePath: " + event.f51400g.f214048c + ", fileMd5: " + event.f51400g.f214051f, null);
        if (event.f51400g.f214047b != 9) {
            return false;
        }
        if (!j1.j()) {
            m2.e("MicroMsg.PalmPrintResUpdateListener", "[callback] kernel extension was not invoked, skip this time", null);
            return false;
        }
        ((t0) t0.f344539d).h(new m(event), "wallet_palm_print_thread_id");
        return false;
    }
}
