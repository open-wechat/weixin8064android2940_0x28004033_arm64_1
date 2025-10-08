package af;

import android.os.Handler;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class b0 implements o {

    /* renamed from: a, reason: collision with root package name */
    public final String f2770a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f2771b;

    /* renamed from: c, reason: collision with root package name */
    public HandlerThread f2772c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f2773d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f2774e;

    public b0(String name) {
        kotlin.jvm.internal.o.g(name, "name");
        this.f2770a = name;
        this.f2771b = oh5.h.a(new a0(this));
        this.f2773d = oh5.h.a(new z(this));
        this.f2774e = oh5.h.a(new y(this));
    }

    @Override // af.o
    public boolean a() {
        ((ee5.b) ((oh5.n) this.f2771b).getValue()).f220771b.g();
        HandlerThread handlerThread = this.f2772c;
        if (handlerThread == null) {
            return true;
        }
        boolean zQuitSafely = handlerThread.quitSafely();
        m2.j("MicroMsg.SameLayerPluginHandlerThreadProvider", "Thread " + this.f2770a + " quited", null);
        return zQuitSafely;
    }

    @Override // af.o
    public Handler b() {
        return (Handler) ((oh5.n) this.f2774e).getValue();
    }

    @Override // af.o
    public xd5.a getHandler() {
        return (xd5.a) ((oh5.n) this.f2773d).getValue();
    }

    @Override // af.o
    public void start() {
    }
}
