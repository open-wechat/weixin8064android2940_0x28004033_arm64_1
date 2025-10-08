package df;

import af.f0;
import af.g0;
import af.l0;
import af.m0;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.view.Surface;
import androidx.lifecycle.b0;
import bf.i1;
import bf.o0;
import bf.o1;
import com.tencent.live2.jsplugin.V2TXJSAdapterConstants;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.media.r7;
import com.tencent.mm.plugin.appbrand.jsapi.media.t7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tav.core.AssetExtension;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import o51.m1;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import wk5.n0;

/* loaded from: classes8.dex */
public class b extends lf.a implements af.w, af.q, androidx.lifecycle.y {

    /* renamed from: p0 */
    public static volatile boolean f210827p0;

    /* renamed from: x0 */
    public static volatile boolean f210828x0;
    public volatile boolean A;
    public final af.o B;
    public final xd5.a C;
    public final q3 D;
    public boolean E;
    public volatile boolean F;
    public AtomicBoolean G;
    public volatile ze.f H;
    public final af.c I;

    /* renamed from: J */
    public final af.d f210830J;
    public String K;
    public m0 L;
    public int M;
    public volatile boolean N;
    public boolean P;
    public boolean Q;
    public boolean R;
    public final af.q S;
    public final AtomicBoolean T;
    public volatile String U;
    public volatile String V;
    public volatile af.m W;
    public volatile Bitmap X;
    public volatile o1 Y;
    public volatile boolean Z;

    /* renamed from: g */
    public Surface f210831g;

    /* renamed from: h */
    public Surface f210832h;

    /* renamed from: i */
    public a f210833i;

    /* renamed from: m */
    public ef.c f210834m;

    /* renamed from: n */
    public ef.b f210835n;

    /* renamed from: o */
    public ef.a f210836o;

    /* renamed from: p */
    public ze.f f210837p;

    /* renamed from: q */
    public int f210838q;

    /* renamed from: r */
    public int f210839r;

    /* renamed from: u */
    public boolean f210842u;

    /* renamed from: v */
    public boolean f210843v;

    /* renamed from: z */
    public final t7 f210847z;

    /* renamed from: y0 */
    public static final af.n f210829y0 = f0.b(g0.f2797e);

    /* renamed from: l1 */
    public static bf.i f210826l1 = n81.a.f309387a;

    /* renamed from: s */
    public int f210840s = 0;

    /* renamed from: t */
    public int f210841t = 0;

    /* renamed from: w */
    public o61.c f210844w = null;

    /* renamed from: x */
    public String f210845x = null;

    /* renamed from: y */
    public final b0 f210846y = new b0(this);

    public b() {
        di5.a aVar = new di5.a() { // from class: df.b$$k
            @Override // di5.a
            public final Object invoke() {
                ze.f fVar = this.f210864d.f210837p;
                if (fVar != null) {
                    return fVar.l();
                }
                return null;
            }
        };
        this.f210847z = new t7(new r7(aVar), new i(this));
        this.A = false;
        this.D = new q3(Looper.getMainLooper());
        this.E = false;
        this.F = false;
        this.G = null;
        this.H = null;
        this.I = new o(this, this, new n(this));
        this.f210830J = new p(this);
        this.K = "";
        this.L = null;
        this.M = -1;
        this.N = false;
        this.P = false;
        this.Q = false;
        this.R = false;
        this.S = new l0();
        this.T = new AtomicBoolean(false);
        this.U = null;
        this.V = null;
        this.W = null;
        this.X = null;
        this.Y = null;
        this.Z = false;
        ((t0) t0.f344539d).B(new Runnable() { // from class: df.b$$l
            @Override // java.lang.Runnable
            public final void run() {
                this.f210865d.f210846y.i(androidx.lifecycle.n.STARTED);
            }
        });
        af.o oVarA = ((f0) f210829y0).a();
        this.B = oVarA;
        oVarA.start();
        this.C = oVarA.getHandler();
        m1.a();
        r rVar = new r(a3.f181960a);
        this.f210833i = rVar;
        rVar.setPlayListener(new j(this));
        ((r) this.f210833i).n(new k(this));
    }

    public static void r(final b bVar) {
        m2.j(bVar.w(), "muteIfIsUnMuted", null);
        if (bVar.y()) {
            return;
        }
        bVar.C("mute", new Runnable() { // from class: df.b$$q
            @Override // java.lang.Runnable
            public final void run() {
                b bVar2 = this.f210871d;
                m2.j(bVar2.w(), "muteIfIsUnMuted, set passive mute", null);
                bVar2.A = true;
            }
        });
    }

    public final void A(boolean z16, boolean z17) {
        AtomicBoolean atomicBoolean = this.T;
        if (!z16) {
            m2.e("MicroMsg.SameLayer.LivePlayerPluginHandler", "JustPlayAudio set: false", null);
            atomicBoolean.set(false);
            a aVar = this.f210833i;
            if (aVar != null) {
                aVar.setSurface(this.f210831g);
            }
            this.R = false;
            ef.b bVar = this.f210835n;
            if (bVar != null) {
                ((m81.k) bVar).b(this.f298014d, false);
                return;
            }
            return;
        }
        a aVar2 = this.f210833i;
        if (aVar2 != null && !aVar2.isPlaying()) {
            m2.e("MicroMsg.SameLayer.LivePlayerPluginHandler", "JustPlayAudio set: true", null);
            atomicBoolean.set(true);
            this.f210833i.setSurface(null);
        } else if (z17) {
            atomicBoolean.set(true);
        }
        this.R = true;
        ef.b bVar2 = this.f210835n;
        if (bVar2 != null) {
            ((m81.k) bVar2).b(this.f298014d, true);
        }
    }

    public final void B(String str) {
        boolean z16 = true;
        if (str.equalsIgnoreCase("pause")) {
            m0 m0Var = this.L;
            if (m0Var != null) {
                m0Var.onPause();
            } else {
                this.M = 4;
            }
            ef.a aVar = this.f210836o;
            if (aVar != null) {
                ((m81.e) aVar).b(this.f298014d, TXLiveConstants.PLAY_EVT_PLAY_END, null);
            }
        } else if (str.equalsIgnoreCase("stop")) {
            m0 m0Var2 = this.L;
            if (m0Var2 != null) {
                m0Var2.onStop();
            } else {
                this.M = 6;
            }
            ef.a aVar2 = this.f210836o;
            if (aVar2 != null) {
                ((m81.e) aVar2).b(this.f298014d, TXLiveConstants.PLAY_EVT_PLAY_END, null);
            }
        } else {
            z16 = false;
            if (str.equalsIgnoreCase("mute")) {
                m2.j(w(), "operate, reset passive mute", null);
                this.A = false;
            }
        }
        if (z16) {
            m2.j(w(), "operate " + str + ", abandonFocus", null);
            this.f210847z.a();
        }
    }

    public final void C(final String str, final Runnable runnable) {
        L(new Runnable() { // from class: df.b$$b
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = this.f210850d;
                a aVar = bVar.f210833i;
                if (aVar == null) {
                    m2.s(bVar.w(), "run#operate, adapter is null", null);
                    return;
                }
                String str2 = str;
                aVar.r(str2, null);
                bVar.B(str2);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:319:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x045b  */
    /* JADX WARN: Removed duplicated region for block: B:455:0x0463  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x04fe  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x0525  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void D(ze.f r26) {
        /*
            Method dump skipped, instructions count: 1460
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: df.b.D(ze.f):void");
    }

    public final void E(ze.f fVar) {
        String strOptString = fVar.a().optString("type");
        m2.j(w(), "operateBackground, type:%s", strOptString);
        if (x8.K0(strOptString) || this.f210833i == null) {
            fVar.h(f51.f.f225949d);
            return;
        }
        boolean z16 = false;
        if (strOptString.equals("stop")) {
            u(fVar, false);
            if (this.E) {
                m2.j(w(), "operateBackground, isRuntimeInBackground, setPlayingWhenEnterBackground false", null);
                this.G = new AtomicBoolean(false);
                return;
            }
            return;
        }
        if (!f210827p0 || (!strOptString.equalsIgnoreCase("pause") && !strOptString.equalsIgnoreCase("resume") && !strOptString.equalsIgnoreCase(AssetExtension.SCENE_PLAY))) {
            m2.j(w(), "call operate", null);
            D(fVar);
            return;
        }
        m2.j(w(), "operateBackground call backgroundManager:".concat(strOptString), null);
        h81.f fVarA = af.k.a(fVar);
        if (fVarA == null) {
            m2.s(w(), "operateBackground PAUSE, audioOfVideoBackgroundPlayManager is null. use demote logic.", null);
            D(fVar);
            return;
        }
        if (strOptString.equalsIgnoreCase("pause")) {
            fVarA.v(strOptString);
            m2.j(w(), "operateBackground pauseBackgroundAudioPlay:".concat(strOptString), null);
            A(false, true);
        } else {
            boolean zIsPlaying = ((r) this.f210833i).isPlaying();
            boolean zI = ((r) this.f210833i).i();
            if ((strOptString.equalsIgnoreCase("resume") && zIsPlaying) || (strOptString.equalsIgnoreCase(AssetExtension.SCENE_PLAY) && !zI)) {
                z16 = true;
            }
            m2.j(w(), "operateBackground startBackgroundAudioPlay:%s, isPlaying:%b, isPause:%b", strOptString, Boolean.valueOf(zIsPlaying), Boolean.valueOf(zI));
            if (z16) {
                fVarA.x(strOptString);
                A(true, true);
            } else {
                D(fVar);
            }
        }
        fVar.h(f51.f.f225946a);
    }

    public final void F(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (!jSONObject.has("position") || (jSONObjectOptJSONObject = jSONObject.optJSONObject("position")) == null) {
            return;
        }
        this.f210838q = zc1.z.c(jSONObjectOptJSONObject.optInt("width", 0));
        this.f210839r = zc1.z.c(jSONObjectOptJSONObject.optInt("height", 0));
        m2.j(w(), "parseHtmlPosition, size:[%d, %d]", Integer.valueOf(this.f210838q), Integer.valueOf(this.f210839r));
        s();
    }

    public final void G(ze.f fVar, JSONObject jSONObject) {
        if (jSONObject.has("needEvent")) {
            jSONObject.optBoolean("needEvent", false);
            ef.b bVar = this.f210835n;
            if (bVar != null) {
                m81.k kVar = (m81.k) bVar;
                kVar.getClass();
                if (fVar instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
                    kVar.f303322a = (com.tencent.mm.plugin.appbrand.extendplugin.b) fVar;
                }
            }
        }
    }

    public void H() {
        a aVar = this.f210833i;
        if (aVar == null || aVar.isPlaying()) {
            return;
        }
        C(AssetExtension.SCENE_PLAY, null);
    }

    public final void I(JSONObject jSONObject) throws JSONException {
        if (!this.F || this.f210830J.a(this.f210837p)) {
            return;
        }
        m2.j(w(), "insert, webView in background", null);
        try {
            jSONObject.put(V2TXJSAdapterConstants.PLAYER_KEY_CAN_AUTO_PLAY, false);
        } catch (JSONException e16) {
            m2.s(w(), "insert, put isInForeground fail since " + e16.toString(), null);
        }
        this.G = new AtomicBoolean(jSONObject.optBoolean(V2TXJSAdapterConstants.PLAYER_KEY_AUTO_PLAY, false));
    }

    public final void J() {
        ((t0) t0.f344539d).B(new Runnable() { // from class: df.b$$p
            @Override // java.lang.Runnable
            public final void run() {
                this.f210870d.f210846y.i(androidx.lifecycle.n.DESTROYED);
            }
        });
        ef.a aVar = this.f210836o;
        if (aVar != null) {
            m81.e eVar = (m81.e) aVar;
            AppBrandRuntime appBrandRuntimeA = h81.h.a(this.f210837p);
            if (appBrandRuntimeA != null) {
                appBrandRuntimeA.M.c(eVar.f303321f);
                l81.i iVar = (l81.i) appBrandRuntimeA.Y(l81.i.class);
                if (iVar != null) {
                    b bVar = eVar.f303316a;
                    iVar.f296582g.remove(bVar);
                    m2.j(iVar.f296579d, "unregisterLivePlayer:%s", bVar.h());
                }
                if (eVar.f303319d) {
                    m2.s("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "markVideoPlayerRelease, is voip mode", null);
                } else if (eVar.f303316a == null) {
                    m2.s("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "markVideoPlayerRelease, pluginHandler is null", null);
                } else {
                    h81.f fVar = (h81.f) appBrandRuntimeA.Y(h81.f.class);
                    if (fVar == null) {
                        m2.s("MicroMsg.SameLayer.AppBrandLivePlayerCustomHandler", "markVideoPlayerRelease, audioOfVideoBackgroundPlayManager is null", null);
                    } else {
                        fVar.p(eVar.f303316a);
                    }
                }
            }
            eVar.f303320e = true;
        }
        a aVar2 = this.f210833i;
        if (aVar2 != null) {
            ((r) aVar2).k();
            this.f210833i = null;
        }
        o1 o1Var = this.Y;
        this.Y = null;
        if (o1Var != null) {
            m2.j("MicroMsg.MediaCastHandler", "handleDestroy", null);
            o0 o0VarQ = o1Var.q();
            e4 e4Var = o0VarQ.f14948h;
            if (!e4Var.e()) {
                e4Var.d();
                o0VarQ.f14947g = true;
            }
            o1Var.q().b();
            o1Var.s(bf.b.f14854d);
        }
        Surface surface = this.f210831g;
        if (surface != null) {
            surface.release();
            this.f210831g = null;
        }
        ze.f fVar2 = this.f210837p;
        if (fVar2 != null) {
            fVar2.d();
        }
        m2.j(w(), "LivePlayer release handler thread", null);
        this.C.removeCallbacksAndMessages(null);
        this.B.a();
        m2.j(w(), "release, abandonFocus", null);
        this.f210847z.a();
        nf.c cVar = this.f298016f;
        if (cVar == null) {
            return;
        }
        ((nf.a) cVar).i(this.f298015e, this.f298014d);
    }

    public final void K(int i16) {
        if (this.f210834m != null) {
            ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).c(976L, i16, 1L, false);
        }
    }

    public final void L(Runnable runnable) {
        this.C.post(runnable);
    }

    public void M(Class cls, af.r rVar) {
        m2.j(w(), "setAddOn for ".concat(cls.getSimpleName()), null);
        Map map = ((l0) this.S).f2824d;
        if (rVar == null) {
            ((ConcurrentHashMap) map).remove(cls);
        } else {
            ((ConcurrentHashMap) map).put(cls, rVar);
        }
    }

    public final boolean N(Surface surface) {
        a aVar = this.f210833i;
        if (aVar != null) {
            aVar.setSurface(surface);
            return true;
        }
        m2.s(w(), "setSurface, Adapter is null", null);
        return false;
    }

    public final void O(ze.f fVar, JSONObject jSONObject) {
        boolean zOptBoolean = jSONObject.optBoolean("enableCasting", this.Z);
        this.Z = zOptBoolean;
        o1 o1VarA = this.Y;
        if (zOptBoolean && o1VarA == null) {
            o1VarA = f210826l1.a(this.f298014d, fVar);
            this.Y = o1VarA;
        }
        if (o1VarA != null) {
            m2.j("MicroMsg.MediaCastHandler", "toggleCastEnableState, enable: " + zOptBoolean, null);
            o1VarA.s(zOptBoolean ? bf.b.f14855e : bf.b.f14854d);
            String value = this.K;
            kotlin.jvm.internal.o.g(value, "value");
            String str = o1VarA.f14959h;
            o1VarA.f14959h = value;
            m2.j("MicroMsg.MediaCastHandler", "onVideoPathUpdate, old: " + str + ", new: " + value, null);
            if (kotlin.jvm.internal.o.b(value, str) || n0.K(value) || bf.b.f14856f != o1VarA.r()) {
                return;
            }
            o1VarA.s(bf.b.f14857g);
            o0 o0VarQ = o1VarA.q();
            i1 i1Var = new i1(o1VarA);
            o0VarQ.getClass();
            o0VarQ.f14945e.c().e(new bf.n0(o0VarQ, i1Var));
            o0 o0VarQ2 = o1VarA.q();
            if (o0VarQ2.f14951k != null) {
                m2.j("MicroMsg.MediaCastController", "onCastSrcChange, curAction not null", null);
            } else {
                o0VarQ2.f14951k = bf.a.f14847n;
            }
        }
    }

    public final void P() {
        m2.j(w(), "unMuteIfIsMuted", null);
        if (y()) {
            C("mute", null);
        }
    }

    @Override // lf.b
    public String b(final ze.f fVar) {
        L(new Runnable() { // from class: df.b$$i
            /* JADX WARN: Removed duplicated region for block: B:102:0x027c  */
            /* JADX WARN: Removed duplicated region for block: B:103:0x028a  */
            /* JADX WARN: Removed duplicated region for block: B:112:0x02d9  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00ec  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 1095
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: df.b$$i.run():void");
            }
        });
        return null;
    }

    @Override // lf.b
    public void f() {
        L(new Runnable() { // from class: df.b$$n
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = this.f210868d;
                m2.j(bVar.w(), "*** handler(%s) handlePluginDestroy", bVar.q());
            }
        });
    }

    @Override // lf.b
    public boolean g(ze.f fVar) {
        return true;
    }

    @Override // androidx.lifecycle.y
    public androidx.lifecycle.o getLifecycle() {
        return this.f210846y;
    }

    @Override // af.q
    public String getName() {
        return v();
    }

    @Override // af.w
    public String h() {
        return String.format("%s_%s", this.f298015e, Integer.valueOf(this.f298014d));
    }

    @Override // af.q
    public af.r i(Class cls) {
        m2.j(w(), "getAddOn for ".concat(cls.getSimpleName()), null);
        return ((l0) this.S).i(cls);
    }

    @Override // lf.a, lf.b
    public void j(final Surface surface) {
        L(new Runnable() { // from class: df.b$$m
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = this.f210866d;
                m2.j(bVar.w(), "*** handler(%s) handlePluginReady", bVar.q());
                bVar.f210831g = surface;
                if (bVar.f210833i != null) {
                    if (bVar.T.get()) {
                        m2.j(bVar.w(), "setSurface, JustPlayAudio", null);
                    } else {
                        bVar.f210833i.setSurface(bVar.f210831g);
                    }
                    bVar.s();
                }
            }
        });
    }

    @Override // lf.a, lf.b
    public void l(Bitmap bitmap) {
        m2.j(w(), "*** handler(%s) handlePluginScreenshotTaken", q());
        ze.f fVar = this.H;
        if (fVar == null) {
            m2.s(w(), "handlePluginScreenshotTaken4JsApiCall, invokeContext is null", null);
            return;
        }
        this.H = null;
        ef.a aVar = this.f210836o;
        if (aVar == null) {
            m2.s(w(), "handlePluginScreenshotTaken4JsApiCall, customHandler is null", null);
        } else {
            ((m81.e) aVar).c(fVar, bitmap);
        }
    }

    @Override // af.w
    public void n() {
        L(new Runnable() { // from class: df.b$$o
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = this.f210869d;
                a aVar = bVar.f210833i;
                if (aVar != null) {
                    aVar.r("stop", null);
                    bVar.B("stop");
                    bVar.f210833i.a();
                }
            }
        });
    }

    @Override // af.w
    public boolean o() {
        m2.j(w(), "startIfForeground", null);
        if (this.F || this.E) {
            m2.j(w(), "startIfForeground, not in foregound", null);
            return false;
        }
        L(new Runnable() { // from class: df.b$$d
            @Override // java.lang.Runnable
            public final void run() {
                b bVar = this.f210855d;
                if (bVar.f210833i != null) {
                    m2.j(bVar.w(), "startIfForeground, do start", null);
                    bVar.f210833i.r(AssetExtension.SCENE_PLAY, null);
                    bVar.B(AssetExtension.SCENE_PLAY);
                }
            }
        });
        return true;
    }

    @Override // lf.b
    public void p(SurfaceTexture surfaceTexture) {
        j(new Surface(surfaceTexture));
    }

    public final void s() {
        if (this.f210838q == 0 || this.f210839r == 0 || this.f210833i == null) {
            return;
        }
        m2.j(w(), "adjustHtmlSize, size:[%d, %d]", Integer.valueOf(this.f210838q), Integer.valueOf(this.f210839r));
        if (this.f210830J.a(this.f210837p) && this.F) {
            m2.j(w(), "adjustHtmlSize, i am pip player, isWebViewInBackground", null);
            return;
        }
        ((r) this.f210833i).setSurfaceSize(this.f210838q, this.f210839r);
    }

    public final boolean t() {
        ze.f fVar = this.f210837p;
        if (fVar == null) {
            m2.s(w(), "amIBackgroundAudioPlayer, mInsertInvokeContext is null", null);
            return false;
        }
        h81.f fVarA = af.k.a(fVar);
        if (fVarA != null) {
            return fVarA.a(this);
        }
        m2.s(w(), "amIBackgroundAudioPlayer, audioOfVideoBackgroundPlayManager is null", null);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void u(ze.f r5, boolean r6) {
        /*
            r4 = this;
            r4.w()
            boolean r0 = r4.P
            r1 = 0
            if (r0 == 0) goto L17
            java.lang.String r6 = r4.w()
            java.lang.String r0 = "disableBackgroundPlayAudio, mIsRTCMode"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r0, r1)
            f51.d r6 = f51.g.f225972k
            r5.h(r6)
            return
        L17:
            r4.w()
            r0 = 1
            r2 = 0
            if (r5 != 0) goto L29
            java.lang.String r6 = r4.w()
            java.lang.String r3 = "disableBackgroundPlayAudioInternal, invokeContext is null"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r3, r1)
        L27:
            r6 = r2
            goto L3d
        L29:
            h81.f r3 = af.k.a(r5)
            if (r3 != 0) goto L39
            java.lang.String r6 = r4.w()
            java.lang.String r3 = "disableBackgroundPlayAudio, audioOfVideoBackgroundPlayManager is null"
            com.tencent.mm.sdk.platformtools.m2.s(r6, r3, r1)
            goto L27
        L39:
            r3.c(r4, r6)
            r6 = r0
        L3d:
            if (r6 == 0) goto L43
            r4.A(r2, r0)
            goto L44
        L43:
            r0 = r2
        L44:
            java.lang.String r6 = r4.w()
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r2 = "disableBackgroundPlayAudio, result:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r1)
            if (r0 == 0) goto L5a
            f51.d r6 = f51.f.f225946a
            goto L5c
        L5a:
            f51.d r6 = f51.f.f225949d
        L5c:
            r5.h(r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: df.b.u(ze.f, boolean):void");
    }

    public String v() {
        return q() + "@" + hashCode();
    }

    public final String w() {
        return String.format("%s(%s)", "MicroMsg.SameLayer.LivePlayerPluginHandler", q());
    }

    public final void x(af.m mVar) {
        m2.j(w(), "getSnapshotAsync", null);
        if (this.f210833i == null) {
            m2.s(w(), "getSnapshotAsync, mAdapter is null", null);
            mVar.a(null);
        } else {
            this.W = mVar;
            this.f210833i.p(true, new f(this));
        }
    }

    public final boolean y() {
        a aVar = this.f210833i;
        return aVar != null && aVar.isMuted();
    }

    public final boolean z() {
        a aVar = this.f210833i;
        return aVar != null && aVar.isPlaying();
    }
}
