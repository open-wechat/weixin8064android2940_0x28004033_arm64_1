package g92;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import nt0.kc;
import pj0.o;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: e, reason: collision with root package name */
    public static final g f236858e = new g();

    /* renamed from: a, reason: collision with root package name */
    public final o f236859a = new o(new qj0.g(new qj0.b(100, Integer.MAX_VALUE), new qj0.h(1, 5), 1, "finder_action_like_post_quene"));

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedQueue f236860b = new ConcurrentLinkedQueue();

    /* renamed from: c, reason: collision with root package name */
    public final ConcurrentHashMap f236861c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f236862d = new f(this);

    public final void a() {
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f236860b;
        a aVar = (a) concurrentLinkedQueue.poll();
        if (aVar == null) {
            return;
        }
        boolean z16 = aVar.f236847b < 2 && kc.a() - aVar.f236848c <= ((long) 1200000);
        m2.j("Finder.FinderLiveLikeActionMgr", "tryNext isValid:" + z16 + " action:" + aVar + " size:" + concurrentLinkedQueue.size(), null);
        if (z16) {
            this.f236859a.b(new j(aVar), new e(this, aVar));
        } else {
            a();
        }
    }
}
