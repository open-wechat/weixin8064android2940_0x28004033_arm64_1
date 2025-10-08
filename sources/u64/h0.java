package u64;

import android.graphics.Color;
import android.graphics.SurfaceTexture;
import android.os.HandlerThread;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.xeffect.VLogDirector;
import com.tencent.mm.xeffect.effect.EffectManager;
import java.util.ArrayList;
import wm4.k4;

/* loaded from: classes13.dex */
public final class h0 implements b {
    public boolean B;
    public di5.l D;
    public volatile boolean E;
    public volatile boolean F;
    public di5.l G;

    /* renamed from: b */
    public a f370307b;

    /* renamed from: d */
    public SurfaceTexture f370309d;

    /* renamed from: e */
    public q3 f370310e;

    /* renamed from: f */
    public HandlerThread f370311f;

    /* renamed from: g */
    public um0.h f370312g;

    /* renamed from: h */
    public volatile int f370313h;

    /* renamed from: i */
    public volatile int f370314i;

    /* renamed from: j */
    public volatile int f370315j;

    /* renamed from: k */
    public volatile int f370316k;

    /* renamed from: m */
    public EffectManager f370318m;

    /* renamed from: n */
    public lm0.c f370319n;

    /* renamed from: o */
    public SurfaceTexture f370320o;

    /* renamed from: p */
    public rm0.e f370321p;

    /* renamed from: q */
    public lm0.c f370322q;

    /* renamed from: r */
    public boolean f370323r;

    /* renamed from: s */
    public boolean f370324s;

    /* renamed from: t */
    public int f370325t;

    /* renamed from: u */
    public int f370326u;

    /* renamed from: w */
    public ra5.m f370328w;

    /* renamed from: y */
    public r64.a f370330y;

    /* renamed from: a */
    public final String f370306a = "MicroMsg.TPPlayerEffector@" + hashCode();

    /* renamed from: c */
    public final x64.b f370308c = new x64.b();

    /* renamed from: l */
    public VLogDirector f370317l = new VLogDirector();

    /* renamed from: v */
    public final int f370327v = 1;

    /* renamed from: x */
    public final ArrayList f370329x = new ArrayList();

    /* renamed from: z */
    public int f370331z = -1;
    public long A = -1;
    public float C = -1.0f;

    static {
        Color.parseColor("#4c4c4c");
        k4.R.b();
    }

    /* JADX WARN: Removed duplicated region for block: B:241:0x019a  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x033c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(u64.h0 r25, long r26) {
        /*
            Method dump skipped, instructions count: 1049
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: u64.h0.b(u64.h0, long):void");
    }

    public void c(SurfaceTexture surface) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(surface, "surface");
        String str = "attachSurface:" + surface.hashCode();
        String str2 = this.f370306a;
        m2.j(str2, str, null);
        um0.h hVar = this.f370312g;
        if (hVar != null) {
            e(new v(this, surface, hVar));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j(str2, "attach surface current not create GLEnvironment now", null);
            this.f370309d = surface;
        }
    }

    public void d(di5.a aVar) {
        String str = this.f370306a;
        m2.j(str, "init without surfaceTexture", null);
        if (this.f370312g == null) {
            m2.j(str, "createEGLThread", null);
            int i16 = wd5.i.f391268b;
            HandlerThread handlerThreadA = wd5.f.a("TPPlayerEffector", -4);
            handlerThreadA.start();
            this.f370310e = new q3(handlerThreadA.getLooper());
            this.f370311f = handlerThreadA;
            e(new x(null, this));
            e(new d0(this, aVar));
        }
    }

    public void e(final di5.a r16) {
        kotlin.jvm.internal.o.g(r16, "r");
        q3 q3Var = this.f370310e;
        if (q3Var != null) {
            q3Var.post(new Runnable(r16) { // from class: u64.g0

                /* renamed from: d, reason: collision with root package name */
                public final /* synthetic */ di5.a f370303d;

                {
                    kotlin.jvm.internal.o.g(r16, "function");
                    this.f370303d = r16;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.f370303d.invoke();
                }
            });
        }
    }

    public void f(int i16, int i17) {
        if (i16 != this.f370313h || i17 != this.f370314i) {
            this.f370324s = true;
        }
        this.f370313h = i16;
        this.f370314i = i17;
        m2.j(this.f370306a, "updateSize:[" + i16 + ',' + i17 + "], outputSizeChanged:" + this.f370324s + ", surface:" + this.f370309d, null);
        if (this.f370324s) {
            if (this.f370313h > this.f370314i && this.f370313h > 1080) {
                this.f370325t = 1080;
                this.f370326u = (int) (1080 * ((this.f370314i * 1.0f) / this.f370313h));
            } else if (this.f370314i <= this.f370313h || this.f370314i <= 1920) {
                this.f370325t = this.f370313h;
                this.f370326u = this.f370314i;
            } else {
                this.f370326u = 1920;
                this.f370325t = (int) (1920 * ((this.f370313h * 1.0f) / this.f370314i));
            }
            m2.j(this.f370306a, "calcOutputTexSize:[" + this.f370325t + ',' + this.f370326u + ']', null);
        }
    }
}
