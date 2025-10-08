package ob4;

import android.os.HandlerThread;
import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.plugin.vlog.model.l1;
import com.tencent.mm.plugin.vlog.model.m1;
import com.tencent.mm.plugin.vlog.model.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gm0.d0;
import kk3.c0;
import om0.b1;
import ph5.n0;

/* loaded from: classes13.dex */
public final class y implements ai3.g {

    /* renamed from: a */
    public final m1 f317736a;

    /* renamed from: b */
    public final l1 f317737b;

    /* renamed from: c */
    public final com.tencent.mm.plugin.sight.base.h f317738c;

    /* renamed from: d */
    public jm0.b f317739d;

    /* renamed from: e */
    public l f317740e;

    /* renamed from: f */
    public final hm0.d f317741f;

    /* renamed from: g */
    public int f317742g;

    /* renamed from: h */
    public km0.a f317743h;

    /* renamed from: i */
    public d0 f317744i;

    /* renamed from: j */
    public String f317745j;

    /* renamed from: k */
    public volatile boolean f317746k;

    /* renamed from: l */
    public volatile boolean f317747l;

    /* renamed from: m */
    public float f317748m;

    /* renamed from: n */
    public float f317749n;

    /* renamed from: o */
    public HandlerThread f317750o;

    /* renamed from: p */
    public HandlerThread f317751p;

    /* renamed from: q */
    public long f317752q;

    /* renamed from: r */
    public final b1 f317753r;

    /* renamed from: s */
    public di5.r f317754s;

    /* renamed from: t */
    public boolean f317755t;

    /* renamed from: u */
    public final String f317756u;

    public y(m1 scriptModel, l1 remuxModel) {
        kotlin.jvm.internal.o.g(scriptModel, "scriptModel");
        kotlin.jvm.internal.o.g(remuxModel, "remuxModel");
        this.f317736a = scriptModel;
        this.f317737b = remuxModel;
        this.f317738c = com.tencent.mm.plugin.sight.base.h.f152661b.a(false);
        hm0.d dVar = new hm0.d(false, 1, null);
        this.f317741f = dVar;
        this.f317748m = 1.0f;
        this.f317749n = 1.0f;
        c0 c0Var = c0.f290904a;
        String videoPath = remuxModel.f165587c;
        kotlin.jvm.internal.o.g(videoPath, "videoPath");
        String strM = s63.d.m(videoPath);
        kotlin.jvm.internal.o.f(strM, "getThumbName(...)");
        this.f317756u = strM;
        dVar.f263311d = remuxModel.f165590f;
        dVar.f263312e = remuxModel.f165592h;
        dVar.f263310c = remuxModel.f165589e;
        dVar.f263309b = remuxModel.f165588d;
        this.f317753r = new b1(0L, ((p0) n0.g0(scriptModel.f165603b)).f165637b, remuxModel.f165590f, false, false, null, 48, null);
        m2.j("MicroMsg.VLogRemuxer", "encodeConfig: " + dVar + ' ', null);
        m2.j("MicroMsg.VLogRemuxer", "remuxModel: " + remuxModel + ' ', null);
    }

    @Override // ai3.g
    public void a(di5.r rVar) {
        m2.j("MicroMsg.VLogRemuxer", "start", null);
        this.f317754s = rVar;
        boolean z16 = x8.f182599a;
        this.f317752q = SystemClock.elapsedRealtime();
        HandlerThread handlerThread = this.f317751p;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        this.f317751p = ah0.v.m("VLogRemuxer_remuxVideo", false, new w(this));
        HandlerThread handlerThread2 = this.f317750o;
        if (handlerThread2 != null) {
            handlerThread2.quit();
        }
        this.f317750o = ah0.v.m("VLogRemuxer_remuxMusic", false, new x(this));
    }

    public final void b() {
        l lVar = this.f317740e;
        if (lVar != null) {
            m2.j("MicroMsg.VLogDecoder", "release", null);
            nb4.i iVar = lVar.f317717d;
            iVar.getClass();
            m2.o("MicroMsg.VLogDirector", "VLogRelease into VLogDirector#release 1", new Object[0]);
            nb4.t tVar = iVar.f309682g;
            if (tVar != null) {
                tVar.b(new nb4.d(iVar));
            }
            nb4.t tVar2 = iVar.f309682g;
            if (tVar2 != null) {
                nb4.p pVar = (nb4.p) tVar2;
                StringBuilder sb6 = new StringBuilder("[OpenGL] VLogRelease release egl environment, surface: ");
                sb6.append(pVar.f309736d);
                sb6.append(", eglEnv: ");
                um0.h hVar = pVar.f309711e;
                sb6.append(hVar != null ? hVar.f374258c : null);
                m2.o("MicroMsg.VLog.VLogRemuxSurface", sb6.toString(), new Object[0]);
                pVar.b(new nb4.n(pVar));
            }
            nb4.k kVar = nb4.k.f309695a;
            m2.j("MicroMsg.VLogMaterialsInfoCache", "clearCache", null);
            nb4.k.f309696b.clear();
            gk3.g gVar = lVar.f317721h;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("frameRetriever");
                throw null;
            }
            gVar.c();
        }
        jm0.b bVar = this.f317739d;
        if (bVar != null) {
            bVar.e();
        }
        HandlerThread handlerThread = this.f317751p;
        if (handlerThread != null) {
            handlerThread.quitSafely();
        }
        HandlerThread handlerThread2 = this.f317750o;
        if (handlerThread2 != null) {
            handlerThread2.quitSafely();
        }
    }

    public final void c() {
        if (this.f317746k && this.f317747l) {
            b1 b1Var = this.f317753r;
            l1 l1Var = this.f317737b;
            int iA = b1Var.a(null, l1Var.f165587c, l1Var.f165594j, l1Var.f165595k, false);
            boolean z16 = iA >= 0;
            StringBuilder sb6 = new StringBuilder("mux finish, cost:");
            long j16 = this.f317752q;
            boolean z17 = x8.f182599a;
            sb6.append(SystemClock.elapsedRealtime() - j16);
            sb6.append(",succ:");
            sb6.append(z16);
            sb6.append("  result:");
            sb6.append(iA);
            sb6.append(", path:");
            sb6.append(this.f317737b);
            sb6.append(".outputPath");
            m2.j("MicroMsg.VLogRemuxer", sb6.toString(), null);
            m2.j("MicroMsg.VLogRemuxer", "release", null);
            b();
            this.f317753r.b();
            if (z16) {
                SightVideoJNI.optimizeMP4VFS(this.f317737b.f165587c);
                c0.f290904a.A(this.f317737b.f165587c, this.f317756u, -1);
            }
            di5.r rVar = this.f317754s;
            if (rVar != null) {
                rVar.E(this.f317737b.f165587c, this.f317756u, Boolean.valueOf(z16), -1);
            }
        }
    }
}
