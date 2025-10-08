package ri0;

import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.trtc.TRTCCloudDef;
import com.tencent.trtc.TRTCCloudListener;

/* loaded from: classes13.dex */
public final class u1 implements TRTCCloudListener.TRTCVideoRenderListener, m0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f346235d;

    /* renamed from: e, reason: collision with root package name */
    public final int f346236e;

    /* renamed from: f, reason: collision with root package name */
    public final String f346237f;

    /* renamed from: g, reason: collision with root package name */
    public final HandlerThread f346238g;

    /* renamed from: h, reason: collision with root package name */
    public final q3 f346239h;

    /* renamed from: i, reason: collision with root package name */
    public um0.h f346240i;

    /* renamed from: m, reason: collision with root package name */
    public Object f346241m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f346242n;

    /* renamed from: o, reason: collision with root package name */
    public w1 f346243o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f346244p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f346245q;

    /* renamed from: r, reason: collision with root package name */
    public final boolean f346246r;

    public u1(String userId, int i16) {
        kotlin.jvm.internal.o.g(userId, "userId");
        this.f346235d = userId;
        this.f346236e = i16;
        this.f346237f = "LiveVisitorRenderSurface_" + userId + '_' + hashCode();
        int i17 = wd5.i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a("MicroMsg.LiveCoreVisitor_render", 10);
        this.f346238g = handlerThreadA;
        this.f346244p = true;
        boolean zN = qh0.g.f336979a.n();
        this.f346246r = zN;
        handlerThreadA.start();
        this.f346239h = new q3(handlerThreadA.getLooper(), new l1(this));
        if (!zN) {
            c(new n1(this));
        }
        c(new m1(this));
    }

    @Override // ri0.m0
    public void b(Object obj, boolean z16) {
        m2.j(this.f346237f, "setOutputSurface:" + obj, null);
        c(new q1(obj, this));
    }

    public final void c(final di5.a aVar) {
        if (this.f346238g.isAlive()) {
            if (aVar != null) {
                this.f346239h.post(new Runnable(aVar) { // from class: ri0.p1

                    /* renamed from: d, reason: collision with root package name */
                    public final /* synthetic */ di5.a f346214d;

                    {
                        kotlin.jvm.internal.o.g(aVar, "function");
                        this.f346214d = aVar;
                    }

                    @Override // java.lang.Runnable
                    public final /* synthetic */ void run() {
                        this.f346214d.invoke();
                    }
                });
                return;
            }
            return;
        }
        m2.e(this.f346237f, "eglThread is not alive, callback: " + aVar, null);
    }

    public final void d(int i16, int i17) {
        c(new s1(this, i16, i17));
    }

    public final void e(int i16) {
        c(new t1(this, i16));
    }

    @Override // com.tencent.trtc.TRTCCloudListener.TRTCVideoRenderListener
    public void onRenderVideoFrame(String str, int i16, TRTCCloudDef.TRTCVideoFrame tRTCVideoFrame) {
        if (kotlin.jvm.internal.o.b(str, this.f346235d) && i16 == this.f346236e) {
            this.f346239h.obtainMessage(1024, tRTCVideoFrame).sendToTarget();
        }
    }
}
