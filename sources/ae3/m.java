package ae3;

import com.tencent.mm.autogen.events.CheckResUpdateCacheFileEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CheckResUpdateCacheFileEvent f2727d;

    public m(CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent) {
        this.f2727d = checkResUpdateCacheFileEvent;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        CheckResUpdateCacheFileEvent checkResUpdateCacheFileEvent = this.f2727d;
        if (x8.K0(checkResUpdateCacheFileEvent.f51400g.f214048c)) {
            return;
        }
        m2.j("MicroMsg.PalmPrintResUpdateListener", "[callback] resource file update result success\uff1f\uff1a " + n.f2728d.a(checkResUpdateCacheFileEvent.f51400g.f214048c), null);
    }
}
