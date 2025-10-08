package q83;

import android.graphics.SurfaceTexture;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import di5.q;
import kotlin.jvm.internal.o;
import um0.h;
import wd5.i;

/* loaded from: classes13.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public int f333680a;

    /* renamed from: b, reason: collision with root package name */
    public int f333681b;

    /* renamed from: c, reason: collision with root package name */
    public final l f333682c;

    /* renamed from: d, reason: collision with root package name */
    public final Handler f333683d;

    /* renamed from: e, reason: collision with root package name */
    public final HandlerThread f333684e;

    /* renamed from: f, reason: collision with root package name */
    public rm0.c f333685f;

    /* renamed from: g, reason: collision with root package name */
    public SurfaceTexture f333686g;

    /* renamed from: h, reason: collision with root package name */
    public q f333687h;

    /* renamed from: i, reason: collision with root package name */
    public Surface f333688i;

    /* renamed from: j, reason: collision with root package name */
    public h f333689j;

    /* renamed from: k, reason: collision with root package name */
    public volatile boolean f333690k;

    /* renamed from: l, reason: collision with root package name */
    public final oh5.g f333691l;

    public g(int i16, int i17, l init) {
        o.g(init, "init");
        this.f333680a = i16;
        this.f333681b = i17;
        this.f333682c = init;
        String str = "MicroMsg.ScreenProjectCanvasRendererMgr" + hashCode();
        int i18 = i.f391268b;
        HandlerThread handlerThreadA = wd5.f.a(str, 10);
        this.f333684e = handlerThreadA;
        this.f333691l = oh5.h.a(b.f333675d);
        m2.j("MicroMsg.ScreenProjectCanvasRendererMgr", "device height is " + this.f333680a + " and " + this.f333681b, null);
        handlerThreadA.start();
        this.f333683d = new Handler(handlerThreadA.getLooper());
        a(new a(this));
    }

    public final void a(final di5.a callback) {
        o.g(callback, "callback");
        if (!this.f333684e.isAlive()) {
            m2.e("MicroMsg.ScreenProjectCanvasRendererMgr", "queue in error", null);
        } else {
            this.f333683d.post(new Runnable(callback) { // from class: q83.d

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f333677d;

                {
                    o.g(callback, "function");
                    this.f333677d = callback;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f333677d.invoke();
                }
            });
        }
    }

    public final void b(int i16, int i17) {
        rm0.c cVar = this.f333685f;
        if (cVar != null) {
            cVar.w(i16, i17);
        }
        SurfaceTexture surfaceTexture = this.f333686g;
        if (surfaceTexture != null) {
            surfaceTexture.setDefaultBufferSize(i16, i17);
        }
        if (i16 < i17) {
            rm0.c cVar2 = this.f333685f;
            if (cVar2 != null) {
                cVar2.f346944n = 270;
            }
            if (cVar2 != null) {
                cVar2.f346945o = false;
            }
            if (cVar2 != null) {
                cVar2.f346946p = false;
            }
            if (cVar2 != null) {
                cVar2.u(i17, i16);
            }
            rm0.c cVar3 = this.f333685f;
            if (cVar3 != null) {
                cVar3.t(i17, i16);
            }
        } else {
            rm0.c cVar4 = this.f333685f;
            if (cVar4 != null) {
                cVar4.f346944n = 0;
            }
            if (cVar4 != null) {
                cVar4.f346946p = true;
            }
            if (cVar4 != null) {
                cVar4.f346945o = true;
            }
            if (cVar4 != null) {
                cVar4.u(i16, i17);
            }
            rm0.c cVar5 = this.f333685f;
            if (cVar5 != null) {
                cVar5.t(i16, i17);
            }
        }
        this.f333680a = i16;
        this.f333681b = i17;
        rm0.c cVar6 = this.f333685f;
        if (cVar6 != null) {
            cVar6.f346952v = true;
        }
    }
}
