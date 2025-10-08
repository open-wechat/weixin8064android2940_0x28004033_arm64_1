package af;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class e0 implements o {

    /* renamed from: a, reason: collision with root package name */
    public final String f2788a;

    /* renamed from: b, reason: collision with root package name */
    public final HandlerThread f2789b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f2790c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f2791d;

    public e0(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f2788a = name;
        int i16 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(name, 5);
        m2.j("MicroMsg.SameLayerPluginHandlerThreadProvider", "Thread " + name + " created", null);
        this.f2789b = handlerThreadA;
        this.f2790c = oh5.h.a(new d0(this));
        this.f2791d = oh5.h.a(new c0(this));
    }

    @Override // af.o
    public boolean a() {
        boolean zQuitSafely = this.f2789b.quitSafely();
        m2.j("MicroMsg.SameLayerPluginHandlerThreadProvider", "Thread " + this.f2788a + " quited", null);
        return zQuitSafely;
    }

    @Override // af.o
    public Handler b() {
        return (Handler) ((oh5.n) this.f2791d).getValue();
    }

    @Override // af.o
    public xd5.a getHandler() {
        return (xd5.a) ((oh5.n) this.f2790c).getValue();
    }

    @Override // af.o
    public void start() {
        this.f2789b.start();
        m2.j("MicroMsg.SameLayerPluginHandlerThreadProvider", "Thread " + this.f2788a + " started", null);
    }
}
