package fn3;

import bv4.n0;
import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CheckResUpdateCacheFileEvent f232234d;

    public n(CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent) {
        this.f232234d = checkResUpdateCacheFileEvent;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = this.f232234d;
        if (x8.K0(checkResUpdateCacheFileEvent.f51400g.f214048c) || !checkResUpdateCacheFileEvent.f51400g.f214050e) {
            return;
        }
        lc0.q qVar = (lc0.q) n0.c(lc0.q.class);
        String filePath = checkResUpdateCacheFileEvent.f51400g.f214048c;
        kotlin.jvm.internal.o.f(filePath, "filePath");
        m2.j("MicroMsg.ScanPassportResUpdateListener", "[callback] resource file update result success\uff1f\uff1a " + ((kc0.i) qVar).fa(filePath), null);
    }
}
