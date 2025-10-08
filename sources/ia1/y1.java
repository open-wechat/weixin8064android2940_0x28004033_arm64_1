package ia1;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public abstract class y1 {

    /* renamed from: b, reason: collision with root package name */
    public volatile Network f268894b;

    /* renamed from: a, reason: collision with root package name */
    public final CopyOnWriteArraySet f268893a = new CopyOnWriteArraySet();

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f268895c = oh5.h.a(s1.f268856d);

    /* renamed from: d, reason: collision with root package name */
    public final AtomicBoolean f268896d = new AtomicBoolean(false);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f268897e = oh5.h.a(new u1(this));

    /* renamed from: f, reason: collision with root package name */
    public volatile long f268898f = -1;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f268899g = oh5.h.a(new x1(this));

    public y1(kotlin.jvm.internal.i iVar) {
    }

    public abstract NetworkRequest a();

    public final void b(p1 callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        Network network = this.f268894b;
        if (network != null) {
            m2.j("MicroMsg.NetworkProvider", "provide, curNetwork not null", null);
            callback.a(network);
            return;
        }
        this.f268893a.add(callback);
        ((rd5.t0) rd5.t0.f344539d).j(new v1(this, callback), 4000L);
        this.f268898f = SystemClock.uptimeMillis() + 30000;
        if (this.f268896d.compareAndSet(false, true)) {
            m2.j("MicroMsg.NetworkProvider", "doRequest, requestNetwork", null);
            try {
                ((ConnectivityManager) ((oh5.n) this.f268895c).getValue()).requestNetwork(a(), (t1) ((oh5.n) this.f268897e).getValue());
                ((rd5.t0) rd5.t0.f344539d).j((Runnable) ((oh5.n) this.f268899g).getValue(), 30000L);
            } catch (Exception e16) {
                m2.e("MicroMsg.NetworkProvider", "doRequest, requestNetwork fail since " + e16, null);
                this.f268896d.set(false);
            }
        }
    }
}
