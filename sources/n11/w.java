package n11;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentSkipListSet;

/* loaded from: classes8.dex */
public class w implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ x f308186a;

    public w(x xVar) {
        this.f308186a = xVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        m2.j("MicroMsg.AppBrand.Predownload.GetCodeRetryLogic", "retry queue drained, interrupt", null);
        e65.u.b().a(null);
        synchronized (this.f308186a) {
            this.f308186a.f308189d = false;
            ((ConcurrentSkipListSet) this.f308186a.f308191f).clear();
        }
        return null;
    }
}
