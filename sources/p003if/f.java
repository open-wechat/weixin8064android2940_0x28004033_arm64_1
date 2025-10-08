package p003if;

import af.c;
import af.d;
import af.f0;
import af.g0;
import af.k;
import af.l0;
import af.m;
import af.m0;
import af.n;
import af.o;
import af.q;
import af.r;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.GLES20;
import android.os.Handler;
import android.os.Looper;
import android.view.Surface;
import bf1.t;
import bv4.n0;
import c71.q1;
import c71.x1;
import com.tencent.luggage.xweb_ext.extendplugin.component.video.TextureImageViewLikeImpl;
import com.tencent.magicbrush.MagicBrush;
import com.tencent.magicbrush.ext_texture.MBExternalTexturePlugin;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.media.r7;
import com.tencent.mm.plugin.appbrand.jsapi.media.t7;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.tav.core.AssetExtension;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLContext;
import javax.microedition.khronos.egl.EGLDisplay;
import javax.microedition.khronos.egl.EGLSurface;
import kf.b;
import kf.g;
import lf.a;
import m71.d0;
import m71.e;
import o71.i0;
import org.json.JSONArray;
import org.json.JSONObject;
import rd5.t0;
import t81.a0;
import t81.b0;
import t81.e1;
import t81.q0;
import t81.r0;
import t81.u;
import t81.v;
import t81.w;
import t81.w0;
import t81.z;
import w81.a$$a;
import ze.f;
import ze.i;

/* loaded from: classes8.dex */
public class f extends a implements q {
    public static volatile boolean P1;
    public static final n Q1 = f0.b(g0.f2796d);
    public boolean A;
    public final c A1;
    public volatile boolean B;
    public final d B1;
    public z0 C1;
    public b D1;
    public int E;
    public m0 E1;
    public int F;
    public float F1;
    public float G1;
    public boolean H1;
    public int I;
    public boolean I1;

    /* renamed from: J */
    public int f269644J;
    public final q J1;
    public int K;
    public final AtomicBoolean K1;
    public int L;
    public volatile String L1;
    public String M;
    public volatile String M1;
    public String N;
    public volatile m N1;
    public volatile Bitmap O1;
    public boolean P;
    public boolean Q;
    public boolean R;
    public boolean S;
    public final boolean X;

    /* renamed from: g */
    public Surface f269645g;

    /* renamed from: h */
    public e f269646h;

    /* renamed from: i */
    public kf.e f269647i;

    /* renamed from: m */
    public kf.a f269649m;

    /* renamed from: n */
    public kf.d f269650n;

    /* renamed from: o */
    public kf.f f269651o;

    /* renamed from: p */
    public g f269652p;

    /* renamed from: p1 */
    public final o f269654p1;

    /* renamed from: q */
    public b f269655q;

    /* renamed from: q1 */
    public final xd5.a f269656q1;

    /* renamed from: r */
    public volatile u f269657r;

    /* renamed from: s */
    public ze.f f269659s;

    /* renamed from: t */
    public boolean f269661t;

    /* renamed from: u */
    public boolean f269663u;

    /* renamed from: v */
    public boolean f269665v;

    /* renamed from: w */
    public boolean f269667w;

    /* renamed from: w1 */
    public final a f269668w1;

    /* renamed from: x */
    public long f269669x;

    /* renamed from: x1 */
    public final t7 f269671x1;

    /* renamed from: y */
    public boolean f269672y;

    /* renamed from: y1 */
    public y0 f269674y1;

    /* renamed from: z */
    public boolean f269675z;

    /* renamed from: z1 */
    public boolean f269676z1;
    public boolean C = false;
    public boolean D = false;
    public int G = 0;
    public int H = 0;
    public boolean T = false;
    public AtomicBoolean U = null;
    public boolean V = false;
    public boolean W = false;
    public boolean Y = false;
    public boolean Z = false;

    /* renamed from: p0 */
    public String f269653p0 = "";

    /* renamed from: x0 */
    public String f269670x0 = "";

    /* renamed from: y0 */
    public String f269673y0 = "";

    /* renamed from: l1 */
    public final ConcurrentLinkedQueue f269648l1 = new ConcurrentLinkedQueue();

    /* renamed from: r1 */
    public final q3 f269658r1 = new q3(Looper.getMainLooper());

    /* renamed from: s1 */
    public volatile ze.f f269660s1 = null;

    /* renamed from: t1 */
    public o61.c f269662t1 = null;

    /* renamed from: u1 */
    public String f269664u1 = null;

    /* renamed from: v1 */
    public Surface f269666v1 = null;

    public f(boolean z16, a aVar) {
        di5.a aVar2 = new di5.a() { // from class: if.f$$a
            @Override // di5.a
            public final Object invoke() {
                f fVar = this.f269677d.f269659s;
                if (fVar != null) {
                    return fVar.l();
                }
                return null;
            }
        };
        this.f269671x1 = new t7(new r7(aVar2), new p(this));
        this.f269674y1 = null;
        this.f269676z1 = false;
        this.A1 = new g0(this, this, new f0(this));
        this.B1 = new h0(this);
        this.C1 = null;
        this.D1 = null;
        this.E1 = null;
        this.F1 = 1.0f;
        this.G1 = 1.0f;
        this.H1 = false;
        this.I1 = false;
        this.J1 = new l0();
        this.K1 = new AtomicBoolean(false);
        this.L1 = null;
        this.M1 = null;
        this.N1 = null;
        this.O1 = null;
        o oVarA = ((f0) Q1).a();
        this.f269654p1 = oVarA;
        oVarA.start();
        this.f269656q1 = oVarA.getHandler();
        this.X = z16;
        this.f269668w1 = aVar;
    }

    public String A() {
        return q() + "@" + hashCode();
    }

    public String B() {
        return String.format("%s(%s)", "MicroMsg.SameLayer.VideoPluginHandler", q());
    }

    public final int C() {
        e eVar = this.f269646h;
        if (eVar != null) {
            return eVar.getVideoHeight();
        }
        return 0;
    }

    public int D() {
        int i16 = (int) (this.G + (((1.0f - this.F1) * this.E) / 2.0f));
        B();
        return i16;
    }

    public int E() {
        int i16 = (int) (this.H + (((1.0f - this.G1) * this.F) / 2.0f));
        B();
        return i16;
    }

    public void F(b bVar) {
        this.f269655q = bVar;
        if (bVar != null) {
            ((z) bVar).f362351b = this;
            this.f269652p = new r0();
            ((z) bVar).getClass();
            this.f269651o = new q0();
            ((z) this.f269655q).getClass();
            this.f269649m = new t81.g();
            ((z) this.f269655q).getClass();
            b0 b0Var = new b0();
            this.f269647i = b0Var;
            b0Var.f362272a = this;
            b bVar2 = this.D1;
            synchronized (b0Var) {
                b0Var.f362279h = bVar2;
            }
            kf.e eVar = this.f269647i;
            m0 m0Var = this.E1;
            b0 b0Var2 = (b0) eVar;
            synchronized (b0Var2) {
                b0Var2.f362280i = m0Var;
            }
            ((z) this.f269655q).getClass();
            a0 a0Var = new a0();
            this.f269650n = a0Var;
            a0Var.f362269a = new u0(this);
        }
    }

    public boolean G() {
        if (this.f269646h == null) {
            return false;
        }
        m2.j(B(), "currentState:%d", Integer.valueOf(this.f269646h.getState()));
        return this.f269646h.isPlaying();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:311:0x00ed. Please report as an issue. */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:283:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x0295  */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [android.view.Surface, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void H(ze.f r21) {
        /*
            Method dump skipped, instructions count: 1536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p003if.f.H(ze.f):void");
    }

    public final void I(ze.f fVar) {
        if (this.f269646h == null) {
            m2.s(B(), "operateBackground, media player is null", null);
            fVar.e("fail");
            return;
        }
        String strOptString = fVar.a().optString("type");
        if (x8.K0(strOptString)) {
            return;
        }
        m2.j(B(), "operateBackground, type:%s", strOptString);
        if (!P1 || (!strOptString.equalsIgnoreCase("pause") && !strOptString.equalsIgnoreCase("stop"))) {
            if (!strOptString.equalsIgnoreCase("stop")) {
                if (P1 && strOptString.equalsIgnoreCase(AssetExtension.SCENE_PLAY)) {
                    this.W = true;
                }
                m2.j(B(), "call operate", null);
                H(fVar);
                return;
            }
            boolean zY = y(fVar, false);
            if (zY && this.T) {
                m2.j(B(), "operateBackground, isRuntimeInBackground, setPlayingWhenEnterBackground false", null);
                this.U = new AtomicBoolean(false);
            }
            fVar.e(zY ? "ok" : "fail");
            return;
        }
        m2.j(B(), "operateBackground call backgroundManager:".concat(strOptString), null);
        h81.f fVarA = k.a(fVar);
        if (fVarA == null) {
            m2.s(B(), "operateBackground PAUSE, audioOfVideoBackgroundPlayManager is null", null);
            H(fVar);
            return;
        }
        fVarA.v(strOptString);
        m2.j(B(), "operateBackground pauseBackgroundAudioPlay:".concat(strOptString), null);
        kf.e eVar = this.f269647i;
        if (eVar != null) {
            ((b0) eVar).d(false);
        }
        if (this.T) {
            m2.j(B(), "operateBackground, isRuntimeInBackground, setPlayingWhenEnterBackground false", null);
            this.U = new AtomicBoolean(false);
        }
        fVar.h(f51.f.f225946a);
    }

    public final boolean J(boolean z16) {
        e eVar = this.f269646h;
        if (eVar == null) {
            return false;
        }
        if (!this.f269675z) {
            m2.j(B(), "video pause, video not prepared yet, pause video when prepared", null);
            this.f269667w = false;
            return true;
        }
        if (!eVar.isPlaying()) {
            m2.j(B(), "video pause, video is not playing", null);
            return true;
        }
        m2.j(B(), "video pause, passive: %b, mWebViewInBackground: %b, isRuntimeInBackground: %b", Boolean.valueOf(z16), Boolean.valueOf(this.S), Boolean.valueOf(this.T));
        if (!z16) {
            this.f269671x1.a();
        }
        this.f269646h.pause();
        if (U()) {
            ((b0) this.f269647i).f(false);
        }
        return true;
    }

    public final boolean K(boolean z16, boolean z17) {
        boolean zRequestFocus;
        e eVar = this.f269646h;
        if (eVar == null) {
            return false;
        }
        if (this.f269675z && eVar.isPlaying()) {
            m2.j(B(), "video play, video is playing", null);
            if (U()) {
                ((b0) this.f269647i).g(z16);
            }
            return true;
        }
        e eVar2 = this.f269646h;
        if (eVar2 != null && !this.f269675z) {
            m2.j(B(), "video play, video not prepared yet, start until prepared", null);
            this.f269667w = true;
            return true;
        }
        if (eVar2 != null && eVar2.getState() == 5) {
            if (!z17) {
                m2.j(B(), "video has ended playing, do not restart", null);
                return false;
            }
            m2.j(B(), "video play, video has stopped now, try prepare and start when prepared", null);
            L(true);
            this.f269667w = true;
            return true;
        }
        if (!this.R) {
            m2.j(B(), "video play", null);
            if (this.f269646h != null) {
                B();
                if (this.S || this.T || this.D) {
                    zRequestFocus = true;
                } else {
                    m2.j(B(), "video play, requestFocus", null);
                    zRequestFocus = this.f269671x1.requestFocus();
                }
                m2.j(B(), "video play, canStart: %b", Boolean.valueOf(zRequestFocus));
                if (!zRequestFocus) {
                    return false;
                }
                if (U()) {
                    ((b0) this.f269647i).g(z16);
                }
                m2.j(B(), "applyPluginTextureScaleIfNeed", null);
                if (!this.f269676z1) {
                    m2.j(B(), "applyPluginTextureScaleIfNeed, TextureScale is not sticky", null);
                } else if (!this.S || this.f269666v1 == null) {
                    i.c(this.f298016f, this.f298015e, this.f298014d, this.F1, this.G1);
                } else {
                    m2.j(B(), "applyPluginTextureScaleIfNeed, in PIP mode", null);
                }
                this.f269646h.start();
                if (this.S && this.T) {
                    this.U = new AtomicBoolean(true);
                }
                m2.j(B(), "applySurface mJustPlayAudio:%b, mWebViewInBackground:%b", Boolean.valueOf(this.K1.get()), Boolean.valueOf(this.S));
                Q(new m0(this));
            }
            return true;
        }
        if (!z17) {
            m2.j(B(), "video has ended playing, do not restart", null);
            return false;
        }
        m2.j(B(), "video play, video has ended playing, clear surface and start again", null);
        this.R = false;
        try {
            if (this.f269645g != null && this.f269675z) {
                m2.j(B(), "clearSurfaceFrame", null);
                v(this.f269645g);
            }
        } catch (Exception e16) {
            m2.n(B(), e16, "clearSurfaceFrame error", new Object[0]);
        }
        P(this.f269659s);
        if (this.f269646h != null) {
            String strW = w(this.f269659s, this.M);
            V();
            String str = x8.K0(this.f269653p0) ? null : this.f269653p0;
            String str2 = x8.K0(this.f269670x0) ? null : this.f269670x0;
            boolean z18 = this.Z;
            m2.j(B(), "play, isDrm, provisionUrl:%s, licenseUrl:%s, isLive: %b", str, str2, Boolean.valueOf(z18));
            if (x8.K0(strW)) {
                if (this.Y) {
                    this.f269646h.s(this.M, str, str2, z18);
                } else {
                    this.f269646h.m(this.M, this.f269664u1);
                }
            } else if (this.Y) {
                this.f269646h.s(strW, str, str2, z18);
            } else {
                this.f269646h.m(strW, this.f269664u1);
            }
            m2.j(B(), "video play, media player state:%s", Integer.valueOf(this.f269646h.getState()));
            L(false);
            this.f269667w = true;
        }
        return true;
    }

    public final void L(boolean z16) {
        if (this.f269646h != null) {
            m2.j(B(), "video prepare async", null);
            if (z16 && U()) {
                ((b0) this.f269647i).i();
            }
            this.f269675z = false;
            this.f269667w = false;
            b bVar = this.f269655q;
            if (bVar != null) {
                e eVar = this.f269646h;
                z zVar = (z) bVar;
                kf.f fVarB = zVar.b();
                w81.a aVar = zVar.f362352c;
                aVar.getClass();
                if (eVar != null && fVarB != null) {
                    boolean z17 = 4 == eVar.getPlayerType();
                    w81.c cVar = aVar.f389792a;
                    if (z17) {
                        cVar.f389795b = 3;
                    } else if (aVar.b(eVar)) {
                        cVar.f389795b = 2;
                    } else if (x1.c(eVar)) {
                        cVar.f389795b = 1;
                    } else if (x1.d(eVar)) {
                        cVar.f389795b = 0;
                    }
                    if (cVar.f389799f <= 0) {
                        boolean z18 = x8.f182599a;
                        cVar.f389799f = System.currentTimeMillis();
                        q0 q0Var = (q0) fVarB;
                        q0Var.a(1234L, 20L, 1L, false);
                        if (x1.c(eVar)) {
                            q0Var.a(1234L, 45L, 1L, false);
                        } else if (aVar.b(eVar)) {
                            q0Var.a(1234L, 92L, 1L, false);
                        } else if (x1.d(eVar)) {
                            q0Var.a(1234L, 40L, 1L, false);
                        }
                    }
                }
            }
            this.f269646h.prepareAsync();
        }
    }

    public final void M() {
        m2.j(B(), "video release", null);
        b bVar = this.f269655q;
        if (bVar != null) {
            ze.f fVar = this.f269659s;
            z zVar = (z) bVar;
            if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
                l lVarL = fVar.l();
                AppBrandRuntime runtime = lVarL instanceof t8 ? ((t8) lVarL).getRuntime() : lVarL instanceof p5 ? ((p5) lVarL).getRuntime() : null;
                if (runtime != null) {
                    m2.j("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "removeOnRunningStateChangedListener", null);
                    runtime.M.c(zVar.f362354e);
                    if (zVar.f362351b == null) {
                        m2.s("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "markVideoPlayerRelease, pluginHandler is null", null);
                    } else {
                        h81.f fVar2 = (h81.f) runtime.Y(h81.f.class);
                        if (fVar2 == null) {
                            m2.s("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "markVideoPlayerRelease, audioOfVideoBackgroundPlayManager is null", null);
                        } else {
                            fVar2.p(zVar.f362351b);
                        }
                    }
                }
            }
        }
        W();
        V();
        N();
        kf.e eVar = this.f269647i;
        if (eVar != null) {
            ((b0) eVar).k();
            this.f269647i = null;
            this.f269649m = null;
        }
        if (this.f269657r != null) {
            u uVar = this.f269657r;
            uVar.b().b();
            uVar.f362331g = false;
            uVar.c(false);
            uVar.b().f();
            this.f269657r = null;
        }
        u();
        ze.f fVar3 = this.f269659s;
        if (fVar3 != null) {
            fVar3.d();
        }
        m2.j(B(), "video release handler thread", null);
        this.f269656q1.removeCallbacksAndMessages(null);
        this.f269654p1.a();
        nf.c cVar = this.f298016f;
        if (cVar == null) {
            return;
        }
        ((nf.a) cVar).i(this.f298015e, this.f298014d);
    }

    public final void N() {
        if (this.f269646h != null) {
            m2.j(B(), "releaseMediaPlayer", null);
            this.f269646h.q(null);
            this.f269646h.o(null);
            this.f269646h.x(null);
            this.f269646h.i(null);
            this.f269646h.g(null);
            this.f269646h.p(null);
            this.f269646h.stop();
            this.f269646h.reset();
            this.f269646h.release();
        }
        this.f269646h = null;
        this.B = false;
    }

    public final boolean O(ze.f fVar) {
        boolean z16;
        m2.j(B(), "requestFullscreen", null);
        b bVar = this.f269655q;
        if (bVar == null) {
            return false;
        }
        z zVar = (z) bVar;
        zVar.getClass();
        if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
            JSONObject jSONObjectA = fVar.a();
            l lVarL = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).l();
            p5 p5VarL0 = lVarL instanceof p5 ? (p5) lVarL : lVarL instanceof t8 ? ((t8) lVarL).l0() : null;
            if (p5VarL0 == null) {
                m2.s("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "requestFullscreen, page view is null", null);
            } else if (jSONObjectA != null && jSONObjectA.has("data")) {
                JSONArray jSONArrayOptJSONArray = jSONObjectA.optJSONArray("data");
                if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() == 0) {
                    m2.s("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "requestFullscreen, data array is null", null);
                } else {
                    int i16 = 90;
                    int iOptInt = jSONArrayOptJSONArray.optInt(0, 90);
                    if (iOptInt == -90) {
                        i16 = -90;
                    } else if (iOptInt == 0) {
                        i16 = 0;
                    }
                    p5VarL0.p(new v(zVar, p5VarL0, lVarL, i16));
                    z16 = true;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        return z16;
    }

    public final void P(ze.f fVar) {
        Surface surface;
        N();
        x(fVar);
        e eVar = this.f269646h;
        if (eVar != null) {
            eVar.setMute(this.D);
            if (this.f269645g != null) {
                boolean z16 = this.K1.get();
                if (!this.S && !z16) {
                    m2.j(B(), "applyMediaPlayerParams, setSurface", null);
                    this.f269646h.setSurface(this.f269645g);
                    return;
                }
                String strB = B();
                Object[] objArr = new Object[3];
                objArr[0] = Boolean.valueOf(this.S);
                objArr[1] = Boolean.valueOf(z16);
                objArr[2] = Boolean.valueOf(this.f269666v1 != null);
                m2.j(strB, "applyMediaPlayerParams, setSurface, WebViewInBackground: %b, JustPlayAudio: %b, SurfacePipSet exist: %b", objArr);
                if (!this.S || (surface = this.f269666v1) == null) {
                    return;
                }
                this.f269646h.setSurface(surface);
            }
        }
    }

    public final boolean Q(Runnable runnable) {
        Looper looperMyLooper = Looper.myLooper();
        xd5.a aVar = this.f269656q1;
        if (looperMyLooper == null || looperMyLooper != aVar.getLooper()) {
            aVar.post(runnable);
            return true;
        }
        runnable.run();
        return true;
    }

    public final void R(long j16) {
        if (!this.f269675z || this.f269646h == null) {
            this.f269669x = j16;
            return;
        }
        if (U()) {
            ((b0) this.f269647i).i();
        }
        if (this.f269646h != null) {
            this.f269663u = G();
            long jMin = Math.min(this.f269646h != null ? r0.getDuration() : 0, Math.max(0L, j16));
            m2.j(B(), "seek, position:%s, isPlaying:%s, videoEndPlaying:%s", Long.valueOf(jMin), Boolean.valueOf(this.f269663u), Boolean.valueOf(this.R));
            this.R = false;
            this.f269646h.seekTo(jMin);
        }
    }

    public void S(Class cls, r rVar) {
        m2.j(B(), "setAddOn for ".concat(cls.getSimpleName()), null);
        Map map = ((l0) this.J1).f2824d;
        if (rVar == null) {
            ((ConcurrentHashMap) map).remove(cls);
        } else {
            ((ConcurrentHashMap) map).put(cls, rVar);
        }
    }

    public boolean T(Surface surface) {
        if (this.f269646h == null) {
            m2.s(B(), "setSurface, MediaPlayer is null", null);
            return false;
        }
        m2.j(B(), "setSurface, JustPlayAudio", null);
        this.f269646h.setSurface(surface);
        if (this.f269645g == surface) {
            this.f269666v1 = null;
        } else {
            this.f269666v1 = surface;
        }
        String strB = B();
        Object[] objArr = new Object[1];
        objArr[0] = Boolean.valueOf(this.f269666v1 != null);
        m2.j(strB, "setSurface, SurfacePipSet exist: %b", objArr);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized boolean U() {
        /*
            r1 = this;
            monitor-enter(r1)
            boolean r0 = r1.A     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto Lb
            kf.e r0 = r1.f269647i     // Catch: java.lang.Throwable -> Le
            if (r0 == 0) goto Lb
            r0 = 1
            goto Lc
        Lb:
            r0 = 0
        Lc:
            monitor-exit(r1)
            return r0
        Le:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p003if.f.U():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void V() {
        /*
            r22 = this;
            r0 = r22
            m71.e r1 = r0.f269646h
            if (r1 != 0) goto L7
            return
        L7:
            java.lang.Class<o71.x> r2 = o71.x.class
            m71.e r1 = r1.k(r2)
            o71.x r1 = (o71.x) r1
            if (r1 == 0) goto L6a
            boolean r2 = r1.X
            r3 = 0
            if (r2 == 0) goto L26
            int r2 = r1.U
            r4 = 1
            if (r2 <= 0) goto L21
            r21 = r4
            r4 = r3
            r3 = r21
            goto L27
        L21:
            boolean r1 = r1.Y
            if (r1 != 0) goto L26
            goto L27
        L26:
            r4 = r3
        L27:
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r3)
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r4)
            java.lang.Object[] r1 = new java.lang.Object[]{r1, r2}
            java.lang.String r2 = "MicroMsg.SameLayer.ExoMediaPlayer"
            java.lang.String r5 = "statErrorPlayerNotFound, hasLoadError: %b, hasOtherError: %b"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r5, r1)
            kf.b r1 = r0.f269655q
            if (r1 == 0) goto L6a
            t81.z r1 = (t81.z) r1
            kf.f r2 = r1.b()
            w81.a r1 = r1.f362352c
            r1.getClass()
            if (r2 == 0) goto L6a
            if (r3 == 0) goto L5a
            r6 = 1234(0x4d2, double:6.097E-321)
            r8 = 134(0x86, double:6.6E-322)
            r10 = 1
            r12 = 0
            r5 = r2
            t81.q0 r5 = (t81.q0) r5
            r5.a(r6, r8, r10, r12)
        L5a:
            if (r4 == 0) goto L6a
            r14 = 1234(0x4d2, double:6.097E-321)
            r16 = 135(0x87, double:6.67E-322)
            r18 = 1
            r20 = 0
            r13 = r2
            t81.q0 r13 = (t81.q0) r13
            r13.a(r14, r16, r18, r20)
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p003if.f.V():void");
    }

    public final boolean W() {
        e eVar = this.f269646h;
        if (eVar == null) {
            return false;
        }
        b bVar = this.f269655q;
        if (bVar != null) {
            ze.f fVar = this.f269659s;
            z zVar = (z) bVar;
            kf.f fVarB = zVar.b();
            w81.a aVar = zVar.f362352c;
            if (fVarB != null) {
                w81.c cVar = aVar.f389792a;
                if (!x8.K0(cVar.f389794a) && cVar.f389799f > 0) {
                    cVar.f389806m = System.currentTimeMillis();
                    aVar.c(fVarB, fVar, eVar, "onMediaPlayerVideoStop");
                }
            } else {
                aVar.getClass();
            }
        }
        if (!this.f269675z) {
            m2.j(B(), "video stop, video not prepared yet, stop video when prepared", null);
            this.f269667w = false;
            return true;
        }
        m2.j(B(), "video stop", null);
        B();
        m2.j(B(), "video stop, abandonFocus", null);
        this.f269671x1.a();
        this.f269646h.stop();
        if (U()) {
            ((b0) this.f269647i).f(true);
        }
        return true;
    }

    public final void X(ze.f fVar, JSONObject jSONObject) {
        if (jSONObject.has("subtitleSrc")) {
            String strOptString = jSONObject.optString("subtitleSrc", "");
            if (!x8.K0(strOptString) && !strOptString.equalsIgnoreCase(this.f269673y0)) {
                this.f269673y0 = strOptString;
                this.f269646h.t(strOptString);
                m2.j(B(), "showSubtitle show:%b", Boolean.TRUE);
                e eVar = this.f269646h;
                if (eVar == null) {
                    m2.s(B(), "showSubtitle, mMediaPlayer is null", null);
                } else {
                    eVar.f(true);
                }
            }
        }
        m2.j(B(), "update, mSubtitleSrc:%s", this.f269673y0);
    }

    @Override // lf.b
    public String b(ze.f fVar) {
        Q(new t0(this, fVar));
        return null;
    }

    @Override // lf.b
    public void f() {
        Q(new s0(this));
    }

    @Override // lf.b
    public boolean g(ze.f fVar) {
        return true;
    }

    @Override // af.q
    public String getName() {
        return A();
    }

    @Override // af.q
    public r i(Class cls) {
        m2.j(B(), "getAddOn for ".concat(cls.getSimpleName()), null);
        return ((l0) this.J1).i(cls);
    }

    @Override // lf.a, lf.b
    public void j(Surface surface) {
        Q(new a0(this, surface));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:131:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v21, types: [android.graphics.Bitmap, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    @Override // lf.a, lf.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void l(android.graphics.Bitmap r18) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p003if.f.l(android.graphics.Bitmap):void");
    }

    @Override // lf.b
    public void p(SurfaceTexture surfaceTexture) {
        j(new Surface(surfaceTexture));
    }

    public final void r(boolean z16) {
        g gVar;
        y0 y0Var;
        float f16;
        if (x8.K0(this.N)) {
            m2.j(B(), "adjust objectFit, no video objectFit", null);
            return;
        }
        if (this.f298016f == null || (gVar = this.f269652p) == null) {
            m2.j(B(), "adjust objectFit, video not prepared", null);
            return;
        }
        float f17 = this.F1;
        float f18 = this.G1;
        if (((r0) gVar).a(this.N, this.E, this.F, this.I, this.f269644J)) {
            g gVar2 = this.f269652p;
            this.F1 = ((r0) gVar2).f362318h;
            this.G1 = ((r0) gVar2).f362319i;
            m2.j(B(), "adjust objectFit:%s, scale:[%s, %s]", this.N, Float.valueOf(this.F1), Float.valueOf(this.G1));
            boolean z17 = true;
            if (!this.S || this.f269666v1 == null) {
                i.c(this.f298016f, this.f298015e, this.f298014d, this.F1, this.G1);
                this.f269676z1 = false;
            } else {
                this.f269676z1 = true;
                m2.j(B(), "adjust objectFit, TextureScale sticky", null);
            }
            float f19 = this.F1;
            if ((f19 == f17 && this.G1 == f18) || (y0Var = this.f269674y1) == null) {
                return;
            }
            float f26 = this.G1;
            d dVar = (d) y0Var;
            dVar.getClass();
            m2.j("MicroMsg.AppBrand.TextureScaleLogic", "onTextureScale, justTextureSizeChanged: %b, widthScale: %f, heightScale: %f", Boolean.valueOf(z16), Float.valueOf(f19), Float.valueOf(f26));
            if (z16) {
                m2.j("MicroMsg.AppBrand.TextureScaleLogic", "onTextureScale, justTextureSizeChanged", null);
                return;
            }
            if (((TextureImageViewLikeImpl) dVar.f269634c.get()) == null) {
                m2.j("MicroMsg.AppBrand.TextureScaleLogic", "onTextureScale, textureImageViewLike already release", null);
                return;
            }
            float f27 = f19 / dVar.f269632a;
            float f28 = f26 / dVar.f269633b;
            float f29 = 1.0f;
            if (f27 >= f28) {
                f16 = (f28 / f27) * 1.0f;
                z17 = false;
            } else {
                f29 = (f27 / f28) * 1.0f;
                f16 = 1.0f;
            }
            m2.j("MicroMsg.AppBrand.TextureScaleLogic", "onTextureScale, fixedWidthScale: %f, fixedHeightScale: %f, finalWidthScale: %f, finalHeightScale: %f, willScaleWidth: %b", Float.valueOf(f27), Float.valueOf(f28), Float.valueOf(f29), Float.valueOf(f16), Boolean.valueOf(z17));
            ((t0) t0.f344539d).B(new c(dVar, z17, f29, f16));
        }
    }

    public final boolean s() {
        ze.f fVar = this.f269659s;
        if (fVar == null) {
            m2.s(B(), "amIBackgroundAudioPlayer, mInsertInvokeContext is null", null);
            return false;
        }
        h81.f fVarA = k.a(fVar);
        if (fVarA != null) {
            return fVarA.a(this);
        }
        m2.s(B(), "amIBackgroundAudioPlayer, audioOfVideoBackgroundPlayManager is null", null);
        return false;
    }

    public final boolean t() {
        ze.f fVar = this.f269659s;
        if (!(fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b)) {
            return false;
        }
        l lVarL = fVar.l();
        p5 p5VarL0 = lVarL instanceof p5 ? (p5) lVarL : lVarL instanceof t8 ? ((t8) lVarL).l0() : null;
        if (p5VarL0 == null) {
            return false;
        }
        AppBrandRuntime runtime = p5VarL0.getRuntime();
        m2.j(B(), "cancelResumePlayingWhenRelaunch:%s", Boolean.valueOf(runtime.Z));
        return runtime.Z;
    }

    public final void u() {
        hd.q qVar;
        a aVar = this.f269668w1;
        if (aVar != null) {
            t tVar = (t) aVar;
            if (tVar.f15039b) {
                WeakReference weakReference = tVar.f15041d;
                h7 h7Var = weakReference != null ? (h7) weakReference.get() : null;
                if (h7Var == null) {
                    m2.e("MicroMsg.VideoCanvasExtTextureProducerMBImpl", "onSameLayerSurfacePreRelease, insertComponent is null", null);
                } else {
                    c0 c0VarC1 = h7Var.c1();
                    MagicBrush magicBrushY = (c0VarC1 == null || (qVar = (hd.q) c0VarC1.H0(hd.q.class)) == null) ? null : qVar.y();
                    if (magicBrushY == null) {
                        m2.e("MicroMsg.VideoCanvasExtTextureProducerMBImpl", "onSameLayerSurfacePreRelease, magicBrush is null", null);
                    } else {
                        MBExternalTexturePlugin mBExternalTexturePlugin = magicBrushY.f30021e;
                        f fVar = tVar.f15038a;
                        if (fVar == null) {
                            kotlin.jvm.internal.o.o("videoPluginHandler");
                            throw null;
                        }
                        mBExternalTexturePlugin.b("video", fVar.f298014d);
                        Surface surface = tVar.f15043f;
                        if (surface != null) {
                            surface.release();
                        }
                        tVar.f15039b = false;
                    }
                }
            }
        }
        Surface surface2 = this.f269645g;
        if (surface2 != null) {
            surface2.release();
            this.f269645g = null;
        }
    }

    public final void v(Surface surface) {
        EGL10 egl10 = (EGL10) EGLContext.getEGL();
        EGLDisplay eGLDisplayEglGetDisplay = egl10.eglGetDisplay(EGL10.EGL_DEFAULT_DISPLAY);
        egl10.eglInitialize(eGLDisplayEglGetDisplay, null);
        EGLConfig[] eGLConfigArr = new EGLConfig[1];
        egl10.eglChooseConfig(eGLDisplayEglGetDisplay, new int[]{12324, 8, 12323, 8, 12322, 8, 12321, 8, 12352, 4, 12344, 0, 12344}, eGLConfigArr, 1, new int[1]);
        EGLConfig eGLConfig = eGLConfigArr[0];
        EGLContext eGLContextEglCreateContext = egl10.eglCreateContext(eGLDisplayEglGetDisplay, eGLConfig, EGL10.EGL_NO_CONTEXT, new int[]{12440, 2, 12344});
        EGLSurface eGLSurfaceEglCreateWindowSurface = egl10.eglCreateWindowSurface(eGLDisplayEglGetDisplay, eGLConfig, surface, new int[]{12344});
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface, eGLSurfaceEglCreateWindowSurface, eGLContextEglCreateContext);
        GLES20.glClearColor(0.0f, 0.0f, 0.0f, 1.0f);
        GLES20.glClear(16384);
        egl10.eglSwapBuffers(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        egl10.eglDestroySurface(eGLDisplayEglGetDisplay, eGLSurfaceEglCreateWindowSurface);
        EGLSurface eGLSurface = EGL10.EGL_NO_SURFACE;
        egl10.eglMakeCurrent(eGLDisplayEglGetDisplay, eGLSurface, eGLSurface, EGL10.EGL_NO_CONTEXT);
        egl10.eglDestroyContext(eGLDisplayEglGetDisplay, eGLContextEglCreateContext);
        egl10.eglTerminate(eGLDisplayEglGetDisplay);
    }

    public final String w(ze.f fVar, String str) {
        q1 q1Var;
        b bVar = this.f269655q;
        if (bVar == null) {
            return str;
        }
        ((z) bVar).getClass();
        if (!(fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b)) {
            return str;
        }
        if (!x8.K0(str) && str.startsWith("cloud://")) {
            return null;
        }
        l lVarL = fVar.l();
        if (x8.K0(str) || lVarL == null || lVarL.getFileSystem() == null || !lVarL.getFileSystem().accept(str)) {
            return (x8.K0(str) || (q1Var = (q1) n0.c(q1.class)) == null) ? str : q1Var.Q6(str);
        }
        r6 absoluteFile = lVarL.getFileSystem().getAbsoluteFile(str);
        if (absoluteFile != null) {
            str = "file://" + absoluteFile.o();
        }
        m2.j("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "convertVideoPath, videoPath:%s", str);
        return str;
    }

    public final void x(ze.f fVar) {
        e d0Var;
        boolean z16;
        m2.j(B(), "createMediaPlayer", null);
        b bVar = this.f269655q;
        if (bVar != null) {
            Handler handlerB = this.f269654p1.b();
            z zVar = (z) bVar;
            if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                w0 w0Var = (w0) n0.c(w0.class);
                d0Var = w0Var == null ? new d0() : w0Var.Sg(fVar, handlerB);
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                w81.a aVar = zVar.f362352c;
                kf.f fVarB = zVar.b();
                aVar.getClass();
                if (d0Var != null && fVarB != null) {
                    if (4 == d0Var.getPlayerType()) {
                        q0 q0Var = (q0) fVarB;
                        q0Var.a(1234L, 140L, 1L, false);
                        z16 = false;
                        q0Var.a(1234L, 141L, jCurrentTimeMillis2, false);
                        aVar.f389792a.f389795b = 3;
                    } else {
                        z16 = false;
                        if (aVar.b(d0Var)) {
                            q0 q0Var2 = (q0) fVarB;
                            q0Var2.a(1234L, 87L, 1L, false);
                            q0Var2.a(1234L, 88L, jCurrentTimeMillis2, false);
                            aVar.f389792a.f389795b = 2;
                        } else if (x1.c(d0Var)) {
                            q0 q0Var3 = (q0) fVarB;
                            q0Var3.a(1234L, 3L, 1L, false);
                            q0Var3.a(1234L, 4L, jCurrentTimeMillis2, false);
                            aVar.f389792a.f389795b = 1;
                        } else if (x1.d(d0Var)) {
                            q0 q0Var4 = (q0) fVarB;
                            q0Var4.a(1234L, 0L, 1L, false);
                            q0Var4.a(1234L, 1L, jCurrentTimeMillis2, false);
                            aVar.f389792a.f389795b = 0;
                        }
                    }
                    ((q0) fVarB).a(1234L, 6L, 1L, false);
                    aVar.f389792a.f389796c = jCurrentTimeMillis2;
                    i0 i0Var = (i0) d0Var.k(i0.class);
                    if (i0Var != null) {
                        w81.c cVar = aVar.f389792a;
                        o71.l0 l0Var = i0Var.f317027b0;
                        if (l0Var == null) {
                            int i16 = i0Var.Z;
                            oh5.g gVar = o71.g.f317016a;
                            o71.l0 l0Var2 = new o71.l0(i16, z16, z16, ((Boolean) ((oh5.n) o71.g.f317016a).getValue()).booleanValue());
                            m2.j("MicroMsg.SameLayer.ExoMediaPlayer", "getExtraInfo, extraInfo: " + l0Var2, null);
                            i0Var.f317027b0 = l0Var2;
                            l0Var = l0Var2;
                        }
                        cVar.f389811r = l0Var;
                        i0Var.f317028c0 = new a$$a(aVar);
                    }
                }
            } else {
                d0Var = null;
            }
            this.f269646h = d0Var;
        }
        if (this.f269646h == null) {
            m2.e(B(), "createMediaPlayer, create media player fail", null);
            return;
        }
        this.B = true;
        this.f269646h.q(new v(this));
        this.f269646h.o(new w(this));
        this.f269646h.x(new x(this));
        this.f269646h.i(new y(this));
        this.f269646h.g(new z(this));
        this.f269646h.p(new b0(this));
        this.f269646h.l(new c0(this));
        z0 z0Var = this.C1;
        if (z0Var != null) {
            ((e1) z0Var).a(this.f269675z);
        }
        this.f269646h.d(new e0(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0061 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean y(ze.f r4, boolean r5) {
        /*
            r3 = this;
            r3.B()
            r3.B()
            r0 = 1
            r1 = 0
            r2 = 0
            if (r4 != 0) goto L16
            java.lang.String r4 = r3.B()
            java.lang.String r5 = "disableBackgroundPlayAudioInternal, invokeContext is null"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r5, r1)
        L14:
            r4 = r2
            goto L2a
        L16:
            h81.f r4 = af.k.a(r4)
            if (r4 != 0) goto L26
            java.lang.String r4 = r3.B()
            java.lang.String r5 = "disableBackgroundPlayAudio, audioOfVideoBackgroundPlayManager is null"
            com.tencent.mm.sdk.platformtools.m2.s(r4, r5, r1)
            goto L14
        L26:
            r4.c(r3, r5)
            r4 = r0
        L2a:
            if (r4 == 0) goto L61
            java.util.concurrent.atomic.AtomicBoolean r4 = r3.K1
            r4.set(r2)
            java.lang.String r4 = r3.B()
            java.lang.String r5 = "mJustPlayAudio set false"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r1)
            r3.B()
            m71.e r4 = r3.f269646h
            if (r4 == 0) goto L55
            boolean r4 = r3.S
            if (r4 != 0) goto L55
            java.lang.String r4 = r3.B()
            java.lang.String r5 = "setSurface mSurface"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r5, r1)
            m71.e r4 = r3.f269646h
            android.view.Surface r5 = r3.f269645g
            r4.setSurface(r5)
        L55:
            r3.I1 = r2
            kf.e r4 = r3.f269647i
            if (r4 == 0) goto L60
            t81.b0 r4 = (t81.b0) r4
            r4.d(r2)
        L60:
            return r0
        L61:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: p003if.f.y(ze.f, boolean):boolean");
    }

    public final boolean z(ze.f fVar) {
        boolean z16;
        m2.j(B(), "exitFullscreen", null);
        b bVar = this.f269655q;
        if (bVar == null) {
            return false;
        }
        z zVar = (z) bVar;
        zVar.getClass();
        if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
            l lVarL = ((com.tencent.mm.plugin.appbrand.extendplugin.b) fVar).l();
            p5 p5VarL0 = lVarL instanceof p5 ? (p5) lVarL : lVarL instanceof t8 ? ((t8) lVarL).l0() : null;
            if (p5VarL0 == null) {
                m2.s("MicroMsg.SameLayer.AppBrandVideoCustomHandler", "exitFullscreen, page view is null", null);
                z16 = false;
            } else {
                p5VarL0.p(new w(zVar, p5VarL0, lVarL));
                z16 = true;
            }
        } else {
            z16 = false;
        }
        return z16;
    }
}
