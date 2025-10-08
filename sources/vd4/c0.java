package vd4;

import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.util.Size;
import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public int f380983a;

    /* renamed from: b, reason: collision with root package name */
    public int f380984b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.p f380985c;

    /* renamed from: d, reason: collision with root package name */
    public um0.h f380986d;

    /* renamed from: e, reason: collision with root package name */
    public q1 f380987e;

    /* renamed from: f, reason: collision with root package name */
    public SurfaceTexture f380988f;

    /* renamed from: g, reason: collision with root package name */
    public Surface f380989g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f380990h;

    /* renamed from: i, reason: collision with root package name */
    public lm0.c f380991i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f380992j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f380993k;

    /* renamed from: l, reason: collision with root package name */
    public di5.l f380994l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayList f380995m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayList f380996n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f380997o;

    /* renamed from: p, reason: collision with root package name */
    public di5.a f380998p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f380999q;

    /* renamed from: r, reason: collision with root package name */
    public int f381000r;

    public c0(int i16, int i17, di5.p queueScope) {
        kotlin.jvm.internal.o.g(queueScope, "queueScope");
        this.f380983a = i16;
        this.f380984b = i17;
        this.f380985c = queueScope;
        this.f380995m = new ArrayList();
        this.f380996n = new ArrayList();
        this.f380999q = nd4.b0.f310384a.a();
        this.f380990h = false;
    }

    public static final void a(c0 c0Var) {
        if (!c0Var.f380997o) {
            m2.j("MicroMsg.PboSurfaceRender", "onPreviewTextureFrameAvailable, looper:" + Looper.myLooper(), null);
            c0Var.f380997o = true;
        }
        c0Var.b(new u(c0Var));
    }

    public static void c(c0 c0Var, q glSurface, di5.l lVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            lVar = null;
        }
        c0Var.getClass();
        kotlin.jvm.internal.o.g(glSurface, "glSurface");
        c0Var.b(new v(c0Var, glSurface, lVar));
    }

    public final void b(final di5.a callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f380985c.invoke("CAMERA", new Runnable(callback) { // from class: vd4.w

            /* renamed from: d, reason: collision with root package name */
            public final /* synthetic */ di5.a f381140d;

            {
                kotlin.jvm.internal.o.g(callback, "function");
                this.f381140d = callback;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.f381140d.invoke();
            }
        });
    }

    public final void d(Size cameraSize) {
        kotlin.jvm.internal.o.g(cameraSize, "cameraSize");
        m2.o("MicroMsg.PboSurfaceRender", "updatePboAndWindowsSize is " + cameraSize.getWidth() + " and " + cameraSize.getHeight(), new Object[0]);
        q1 q1Var = this.f380987e;
        if (q1Var != null) {
            q1Var.w(cameraSize.getWidth(), cameraSize.getHeight());
        }
        cameraSize.getWidth();
        cameraSize.getHeight();
    }
}
