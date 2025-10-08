package au0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.s1;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class q implements com.tencent.mm.modelbase.u0, com.tencent.mm.network.l0 {

    /* renamed from: o, reason: collision with root package name */
    public static final AtomicInteger f9233o = new AtomicInteger(0);

    /* renamed from: d, reason: collision with root package name */
    public final n1 f9234d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.modelbase.u0 f9235e;

    /* renamed from: f, reason: collision with root package name */
    public final int f9236f;

    /* renamed from: g, reason: collision with root package name */
    public com.tencent.mm.network.l0 f9237g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f9238h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f9239i;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f9240m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f9241n;

    public q(n1 scene, com.tencent.mm.modelbase.u0 queueCallback) {
        kotlin.jvm.internal.o.g(scene, "scene");
        kotlin.jvm.internal.o.g(queueCallback, "queueCallback");
        this.f9234d = scene;
        this.f9235e = queueCallback;
        this.f9236f = f9233o.getAndIncrement();
        this.f9238h = oh5.h.a(n.f9227d);
        this.f9239i = oh5.h.a(k.f9215d);
        this.f9240m = oh5.h.a(l.f9217d);
        this.f9241n = oh5.h.a(m.f9224d);
        m2.j("MicroMsg.NetSceneQueueTracker", "#init trackCallbacks: " + e(), null);
    }

    public final LinkedHashMap a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("dispatchToRemoteCounter", Integer.valueOf(((AtomicInteger) ((oh5.n) this.f9238h).getValue()).get()));
        linkedHashMap.put("callbackFromRemoteCounter", Integer.valueOf(c().get()));
        linkedHashMap.put("callbackToQueueCounter", Integer.valueOf(d().get()));
        ((kl0.k0) ((j0) bv4.n0.c(j0.class))).aa(linkedHashMap);
        return linkedHashMap;
    }

    public final String b() {
        return "(" + ((AtomicInteger) ((oh5.n) this.f9238h).getValue()).get() + '|' + c().get() + '|' + d().get() + ')';
    }

    public final AtomicInteger c() {
        return (AtomicInteger) this.f9239i.getValue();
    }

    public final AtomicInteger d() {
        return (AtomicInteger) this.f9240m.getValue();
    }

    public final String e() {
        StringBuilder sb6 = new StringBuilder();
        n1 n1Var = this.f9234d;
        sb6.append(n1Var.getClass().getName());
        sb6.append('@');
        sb6.append(n1Var.hashCode());
        sb6.append('(');
        sb6.append(t0.f9252a.a(n1Var));
        sb6.append("), callbacks=(");
        sb6.append(this.f9236f);
        sb6.append('|');
        com.tencent.mm.network.l0 l0Var = this.f9237g;
        sb6.append(l0Var != null ? Integer.valueOf(l0Var.hashCode()) : null);
        sb6.append("), counters=");
        sb6.append(b());
        return sb6.toString();
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        c().incrementAndGet();
        m2.j("MicroMsg.NetSceneQueueTracker", "#onGYNetEnd: " + e() + '}', null);
        com.tencent.mm.network.l0 l0Var = this.f9237g;
        kotlin.jvm.internal.o.d(l0Var);
        l0Var.onGYNetEnd(i16, i17, i18, str, v0Var, bArr);
        n1 n1Var = this.f9234d;
        if (d().get() >= c().get()) {
            return;
        }
        m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect leaking callback: " + e(), null);
        m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect leaking callback - clear & post", null);
        ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.NetSceneQueueTracker.Leak");
        ((rd5.t0) rd5.t0.f344539d).k(new o(this, n1Var), 5000L, "MicroMsg.NetSceneQueueTracker.Leak");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        int i18;
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(scene, "scene");
        if (!kotlin.jvm.internal.o.b(scene, this.f9234d)) {
            throw new IllegalStateException("Illegal NetScene: callbacks are mismatched, expected=" + this.f9234d.getClass().getName() + '@' + this.f9234d.hashCode() + ", actual=" + scene.getClass().getName() + '@' + scene.hashCode());
        }
        m2.j("MicroMsg.NetSceneQueueTracker", "#onSceneEnd callback to queue", null);
        this.f9235e.onSceneEnd(i16, i17, str, scene);
        d().incrementAndGet();
        m2.j("MicroMsg.NetSceneQueueTracker", "done: " + e(), null);
        if (x.f9260a.e()) {
            Throwable th6 = new Throwable();
            ((List) ((oh5.n) this.f9241n).getValue()).add(th6);
            if (((AtomicInteger) ((oh5.n) this.f9238h).getValue()).get() > 0) {
                if (d().get() - ((AtomicInteger) ((oh5.n) this.f9238h).getValue()).get() > 1 || d().get() - c().get() > 1) {
                    com.tencent.mm.modelbase.u0 u0Var = this.f9235e;
                    s1 s1Var = u0Var instanceof s1 ? (s1) u0Var : null;
                    if (s1Var != null) {
                        synchronized (s1Var.f66678p) {
                            linkedList = new LinkedList(s1Var.f66672g);
                        }
                        i18 = 0;
                        if (!linkedList.isEmpty()) {
                            Iterator it = linkedList.iterator();
                            while (it.hasNext()) {
                                if (kotlin.jvm.internal.o.b((n1) it.next(), scene) && (i18 = i18 + 1) < 0) {
                                    ph5.c0.o();
                                    throw null;
                                }
                            }
                        }
                    } else {
                        i18 = -1;
                    }
                    m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect duplicating callback to onSceneEnd: leakCount=" + i18, null);
                    LinkedHashMap linkedHashMapA = a();
                    linkedHashMapA.put("leakCount", Integer.valueOf(i18));
                    zn.a.a(10001, "errNetScene", th6, linkedHashMapA, "DuplicateCallback", t0.f9252a.a(scene), b(), String.valueOf(i18));
                    m2.s("MicroMsg.NetSceneQueueTracker", "NetSceneInspect duplicating callback - clear & post", null);
                    ((rd5.t0) rd5.t0.f344539d).A("MicroMsg.NetSceneQueueTracker.LeakCaller");
                    ((rd5.t0) rd5.t0.f344539d).k(new p(this), 5000L, "MicroMsg.NetSceneQueueTracker.LeakCaller");
                }
            }
        }
    }
}
