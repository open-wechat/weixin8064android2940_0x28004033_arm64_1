package aj2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import oh5.n;

/* loaded from: classes2.dex */
public final class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final i f3992d = new i();

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("FinderSearchRelPreLoader", "clear task", null);
        synchronized (e.f3982c) {
            m2.j("FinderSearchRelBatchLoadObjectCache", "clear cache", null);
            ((ConcurrentHashMap) ((n) e.f3983d).getValue()).clear();
        }
    }
}
