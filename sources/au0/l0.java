package au0;

import android.os.SystemClock;
import com.tencent.mm.modelbase.n1;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes10.dex */
public final class l0 {

    /* renamed from: f, reason: collision with root package name */
    public static final AtomicInteger f9218f = new AtomicInteger();

    /* renamed from: a, reason: collision with root package name */
    public final n1 f9219a;

    /* renamed from: b, reason: collision with root package name */
    public final int f9220b;

    /* renamed from: c, reason: collision with root package name */
    public final long f9221c;

    /* renamed from: d, reason: collision with root package name */
    public final int f9222d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f9223e;

    public l0(n1 netScene) {
        kotlin.jvm.internal.o.g(netScene, "netScene");
        this.f9219a = netScene;
        this.f9220b = f9218f.incrementAndGet();
        this.f9221c = SystemClock.uptimeMillis();
        this.f9222d = netScene.getType();
        this.f9223e = oh5.h.a(new k0(this));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l0) && kotlin.jvm.internal.o.b(this.f9219a, ((l0) obj).f9219a);
    }

    public int hashCode() {
        return this.f9219a.hashCode();
    }

    public String toString() {
        return "Req(" + this.f9220b + ", " + t0.f9252a.a(this.f9219a) + ')';
    }
}
