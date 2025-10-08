package h81;

import af.q;
import af.t;
import af.u;
import af.v;
import android.util.ArrayMap;
import android.view.Surface;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.backgroundrunning.g1;
import com.tencent.mm.plugin.appbrand.jsapi.xwebplugin.live.AppBrandBackgroundRunningOperationEvent;
import com.tencent.mm.plugin.appbrand.utils.t0;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class f extends g1 {

    /* renamed from: z, reason: collision with root package name */
    public static volatile boolean f259780z;

    /* renamed from: d, reason: collision with root package name */
    public final AppBrandRuntime f259781d;

    /* renamed from: e, reason: collision with root package name */
    public final String f259782e;

    /* renamed from: f, reason: collision with root package name */
    public final i f259783f;

    /* renamed from: g, reason: collision with root package name */
    public volatile boolean f259784g;

    /* renamed from: h, reason: collision with root package name */
    public volatile e f259785h = null;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f259786i = new ArrayList();

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f259787m = true;

    /* renamed from: n, reason: collision with root package name */
    public volatile q f259788n = null;

    /* renamed from: o, reason: collision with root package name */
    public final Object f259789o = new Object();

    /* renamed from: p, reason: collision with root package name */
    public boolean f259790p = false;

    /* renamed from: q, reason: collision with root package name */
    public final Set f259791q = new HashSet(8);

    /* renamed from: r, reason: collision with root package name */
    public boolean f259792r = true;

    /* renamed from: s, reason: collision with root package name */
    public final Map f259793s = new ArrayMap();

    /* renamed from: t, reason: collision with root package name */
    public final List f259794t = new ArrayList();

    /* renamed from: u, reason: collision with root package name */
    public final List f259795u = new ArrayList();

    /* renamed from: v, reason: collision with root package name */
    public final LinkedList f259796v = new LinkedList();

    /* renamed from: w, reason: collision with root package name */
    public final AtomicBoolean f259797w = new AtomicBoolean(false);

    /* renamed from: x, reason: collision with root package name */
    public final AtomicBoolean f259798x = new AtomicBoolean(false);

    /* renamed from: y, reason: collision with root package name */
    public Surface f259799y = null;

    public f(AppBrandRuntime appBrandRuntime) {
        this.f259781d = appBrandRuntime;
        String str = appBrandRuntime.f70470m;
        this.f259782e = str;
        this.f259783f = new i(this);
        this.f259784g = !appBrandRuntime.U;
        x0.a(str, new a(this));
    }

    public final void A(q qVar) {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "playVideo, videoPlayer:" + qVar.getName(), null);
        u uVar = (u) qVar.i(u.class);
        if (uVar == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "playVideo, videoPlayerAddOnPlayAudio is null", null);
        } else {
            uVar.h();
            n(qVar);
        }
    }

    public boolean a(q qVar) {
        boolean z16;
        boolean z17;
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "amIBackgroundAudioPlayer, videoPlayer: " + qVar.getName() + ", pauseType: " + x0.d(this.f259782e), null);
        synchronized (this.f259789o) {
            z16 = false;
            z17 = !this.f259796v.isEmpty() && qVar == this.f259796v.getFirst();
        }
        if (z17 && this.f259798x.getAndSet(false)) {
            m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "amIBackgroundAudioPlayer, ignore", null);
        } else {
            z16 = z17;
        }
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "amIBackgroundAudioPlayer, amIBackgroundAudioPlayer: " + z16, null);
        return z16;
    }

    public void b() {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "disableAppBrandBackgroundRun", null);
        AppBrandBackgroundRunningOperationEvent appBrandBackgroundRunningOperationEvent = new AppBrandBackgroundRunningOperationEvent();
        String str = this.f259782e;
        l81.a aVar = appBrandBackgroundRunningOperationEvent.f79004g;
        aVar.f296564a = str;
        aVar.f296565b = 64;
        aVar.f296566c = 2;
        appBrandBackgroundRunningOperationEvent.e();
    }

    public void c(q qVar, boolean z16) {
        boolean z17;
        boolean z18;
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "disableBackgroundPlayAudio, videoPlayer:" + qVar.getName() + ", isExitBackgroundPlay: " + z16, null);
        synchronized (this.f259789o) {
            ((ArrayMap) this.f259793s).remove(qVar);
            q qVarG = g();
            if (this.f259796v.contains(qVar) || qVarG == qVar) {
                if (!this.f259784g) {
                    this.f259796v.remove(qVar);
                }
                z17 = true;
                if (qVarG == qVar) {
                    z18 = false;
                } else {
                    z18 = true;
                    z17 = false;
                }
            } else {
                ((ArrayList) this.f259794t).remove(qVar);
                z18 = false;
                z17 = false;
            }
        }
        if (z17) {
            y();
            if (!this.f259784g) {
                b();
                this.f259788n = null;
            }
            this.f259783f.a();
        }
        if (f259780z && z16) {
            this.f259790p = false;
            ((HashSet) this.f259791q).clear();
        }
        if (!f259780z) {
            if (z18) {
                A(qVar);
            }
        } else {
            if (!z18 || this.f259784g) {
                return;
            }
            A(qVar);
        }
    }

    public final void d() {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "enableAppBrandBackgroundRun", null);
        AppBrandBackgroundRunningOperationEvent appBrandBackgroundRunningOperationEvent = new AppBrandBackgroundRunningOperationEvent();
        String str = this.f259782e;
        l81.a aVar = appBrandBackgroundRunningOperationEvent.f79004g;
        aVar.f296564a = str;
        aVar.f296565b = 64;
        aVar.f296566c = 1;
        appBrandBackgroundRunningOperationEvent.e();
        s(true);
    }

    public boolean e(q qVar) {
        boolean zIsPlaying;
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "enableBackgroundPlayAudio, videoPlayer: %s", qVar.getName());
        if (this.f259784g) {
            if (!f259780z) {
                m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "enableBackgroundPlayAudio, current is in background", null);
                return true;
            }
            if (!this.f259790p) {
                m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "enableBackgroundPlayAudio, current is in background and not enable float ball", null);
                return true;
            }
        }
        this.f259790p = true;
        synchronized (this.f259789o) {
            if (f259780z) {
                ((HashSet) this.f259791q).add(qVar);
            }
            ((ArrayMap) this.f259793s).put(qVar, Boolean.TRUE);
            if (((ArrayList) this.f259795u).contains(qVar)) {
                ((ArrayList) this.f259795u).remove(qVar);
                this.f259796v.remove(qVar);
                this.f259796v.addFirst(qVar);
                v vVar = (v) qVar.i(v.class);
                zIsPlaying = vVar != null ? vVar.isPlaying() : true;
            } else {
                ((ArrayList) this.f259794t).remove(qVar);
                ((ArrayList) this.f259794t).add(qVar);
                zIsPlaying = false;
            }
        }
        if (zIsPlaying) {
            z(qVar);
        }
        return true;
    }

    public void f() {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "exitBackgroundPlay", null);
        this.f259790p = false;
        q qVarG = g();
        if (qVarG != null && !this.f259796v.isEmpty() && qVarG == this.f259796v.getFirst()) {
            this.f259796v.removeFirst();
            m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "remove background player success", null);
        }
        if (f259780z) {
            ((HashSet) this.f259791q).clear();
            e eVar = this.f259785h;
            if (eVar != null) {
                eVar.d();
            }
            Iterator it = new ArrayList(this.f259786i).iterator();
            while (it.hasNext()) {
                ((e) it.next()).d();
            }
        }
    }

    public q g() {
        q qVar = this.f259788n;
        if (qVar == null || !this.f259798x.get()) {
            return qVar;
        }
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "getBackgroundAudioPlayer, ignore", null);
        return null;
    }

    public String h() {
        q qVarG = g();
        if (qVarG == null) {
            return null;
        }
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "getPosterPath, videoPlayer:" + qVarG.getName(), null);
        t tVar = (t) qVarG.i(t.class);
        if (tVar != null) {
            return tVar.e();
        }
        m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "getPosterPath, playerAddOnInfo is null", null);
        return null;
    }

    public String i() {
        q qVarG = g();
        if (qVarG == null) {
            return null;
        }
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "getTitle, videoPlayer:" + qVarG.getName(), null);
        t tVar = (t) qVarG.i(t.class);
        if (tVar != null) {
            return tVar.getTitle();
        }
        m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "getTitle, playerAddOnInfo is null", null);
        return null;
    }

    public float j() {
        q qVarG = g();
        if (qVarG == null) {
            return 1.0f;
        }
        v vVar = (v) qVarG.i(v.class);
        if (vVar == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "getVideoAspectRatio, playerAddOnVideoController is null", null);
            return 1.0f;
        }
        float fB = vVar.b();
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "ljd getVideoAspectRatio aspectRatio:%f", Float.valueOf(fB));
        return fB;
    }

    public void k(boolean z16) {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "ignoreRuntimeResumePauseOnce, ignoreBackgroundAudioPlayer: " + z16, null);
        this.f259797w.set(true);
        this.f259798x.set(z16);
    }

    public boolean l() {
        q qVarG = g();
        if (qVarG == null) {
            return true;
        }
        v vVar = (v) qVarG.i(v.class);
        if (vVar != null) {
            return vVar.isPlaying();
        }
        m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "startPlay, playerAddOnVideoController is null", null);
        return true;
    }

    public void m(q qVar, boolean z16) {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "markVideoPlayPauseOrStop, videoPlayer:" + qVar.getName(), null);
        synchronized (this.f259789o) {
            if (z16) {
                if (this.f259796v.contains(qVar)) {
                    this.f259796v.remove(qVar);
                    if (!f259780z || this.f259790p) {
                        ((ArrayList) this.f259794t).add(qVar);
                    }
                } else {
                    ((ArrayList) this.f259795u).remove(qVar);
                }
            } else if (!f259780z || this.f259790p) {
                ((ArrayList) this.f259794t).add(qVar);
            }
        }
        if (g() == qVar) {
            m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "markVideoPlayPauseOrStop, disableAppBrandBackgroundRun", null);
            if (this.f259787m) {
                return;
            }
            this.f259783f.a();
        }
    }

    public void n(q qVar) {
        boolean z16;
        boolean z17;
        v vVar;
        Boolean bool;
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "markVideoPlayStart, videoPlayer:" + qVar.getName(), null);
        synchronized (this.f259789o) {
            z16 = false;
            if (((ArrayList) this.f259794t).contains(qVar)) {
                ((ArrayList) this.f259794t).remove(qVar);
                this.f259796v.remove(qVar);
                this.f259796v.addFirst(qVar);
                z17 = true;
            } else {
                ((ArrayList) this.f259795u).remove(qVar);
                ((ArrayList) this.f259795u).add(qVar);
                z17 = false;
            }
        }
        if (this.f259784g && z17) {
            synchronized (this.f259789o) {
                bool = (Boolean) ((ArrayMap) this.f259793s).get(qVar);
            }
            if (bool != null && bool.booleanValue()) {
                z16 = true;
            }
            if (z16) {
                z(qVar);
            }
        }
        boolean z18 = this.f259790p;
        if (this.f259784g && g() != null && !z18) {
            d();
        }
        if (this.f259784g) {
            v vVar2 = (v) qVar.i(v.class);
            if (vVar2 == null) {
                m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "markVideoPlayStart, playerAddOnVideoController is null", null);
                return;
            }
            m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "ljd markVideoPlayStart onSetPlaybackSurface", null);
            q qVar2 = this.f259788n;
            if (qVar2 != qVar && qVar2 != null && (vVar = (v) qVar2.i(v.class)) != null) {
                m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "ljd markVideoPlayStart set prePlayer surface null", null);
                vVar.a(null);
                vVar.i();
            }
            if (this.f259799y != null) {
                m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "ljd markVideoPlayStart set current player surface", null);
                vVar2.a(this.f259799y);
            }
            this.f259788n = qVar;
            s(true);
        }
    }

    public void p(q qVar) {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "markVideoPlayerRelease, videoPlayer:" + qVar.getName(), null);
        synchronized (this.f259789o) {
            ((ArrayList) this.f259794t).remove(qVar);
            ((ArrayList) this.f259795u).remove(qVar);
            this.f259796v.remove(qVar);
        }
        if (g() == qVar) {
            m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "markVideoPlayerRelease, disableAppBrandBackgroundRun", null);
            b();
            if (this.f259787m) {
                return;
            }
            this.f259783f.a();
            this.f259788n = null;
        }
    }

    public final void q() {
        e eVar = this.f259785h;
        if (eVar != null) {
            eVar.e();
        }
        Iterator it = new ArrayList(this.f259786i).iterator();
        while (it.hasNext()) {
            ((e) it.next()).e();
        }
    }

    public final void r() {
        e eVar = this.f259785h;
        if (eVar != null) {
            eVar.b();
        }
        Iterator it = new ArrayList(this.f259786i).iterator();
        while (it.hasNext()) {
            ((e) it.next()).b();
        }
    }

    public void s(boolean z16) {
        q qVarG = g();
        if (qVarG == null) {
            return;
        }
        v vVar = (v) qVarG.i(v.class);
        if (vVar == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onBackgroundPlaybackChange, playerAddOnVideoController is null", null);
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onBackgroundPlaybackChange playInBackground:%b", Boolean.valueOf(z16));
        vVar.f(z16);
        x3.i(new d(this), 1000L);
    }

    public void t(w0 w0Var) {
        String strAa;
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onRuntimeBackground, pauseType: " + w0Var, null);
        this.f259784g = true;
        q qVarG = g();
        if (qVarG != null) {
            r();
            m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onRuntimeBackground, backgroundAudioPlayer: " + qVarG.getName(), null);
            return;
        }
        synchronized (this.f259789o) {
            if (!this.f259796v.isEmpty()) {
                qVarG = (q) this.f259796v.getFirst();
            }
            if (qVarG == null && this.f259790p && !((ArrayList) this.f259794t).isEmpty()) {
                m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onRuntimeBackground, has BackgroundAudioPlayEnabledPlayers", null);
                qVarG = (q) ((ArrayList) this.f259794t).get(0);
            }
            if (qVarG == null) {
                m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onRuntimeBackground, backgroundAudioPlayer is null", null);
                return;
            }
            this.f259788n = qVarG;
            p81.v vVar = (p81.v) this.f259781d.Y(p81.v.class);
            if (vVar == null) {
                m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "getBanBackgroundRunHint, helper is null", null);
                strAa = null;
            } else {
                strAa = ((t0) vVar).aa(this.f259781d.f70470m, this.f259781d.f70472o.f72851g);
                m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "getBanBackgroundRunHint, banHint: ", strAa);
            }
            if (!x8.K0(strAa)) {
                m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onRuntimeBackground, ban", null);
                y();
                ((rd5.t0) rd5.t0.f344539d).B(new b(this, strAa));
                return;
            }
            this.f259787m = false;
            m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "isEnableFloatBall:%b", Boolean.valueOf(this.f259790p));
            if (!this.f259790p) {
                y();
                return;
            }
            if (l()) {
                if (z(qVarG)) {
                    this.f259783f.f259806b.requestFocus();
                } else {
                    m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "playAudio fail", null);
                }
            }
            m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onRuntimeBackground, enableAppBrandBackgroundRun", null);
            d();
        }
    }

    public void u(Surface surface) {
        q qVarG = g();
        if (qVarG == null) {
            return;
        }
        v vVar = (v) qVarG.i(v.class);
        if (vVar == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "onSetPlaybackSurface, playerAddOnVideoController is null", null);
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "ljd onSetPlaybackSurface surface:%d", Integer.valueOf(surface.hashCode()));
        vVar.a(surface);
        this.f259799y = surface;
    }

    public void v(String str) {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "pauseBackgroundAudioPlay", null);
        q qVarG = g();
        if (qVarG == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "pauseBackgroundAudioPlay, mBackgroundAudioPlayer is null", null);
        } else if (w(qVarG, str)) {
            this.f259787m = true;
            q();
        }
    }

    public final boolean w(q qVar, String str) {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "pausePlay, videoPlayer:" + qVar.getName(), null);
        v vVar = (v) qVar.i(v.class);
        if (vVar == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "pausePlay, playerAddOnVideoController is null", null);
            return false;
        }
        if (str == null) {
            vVar.pause();
            return true;
        }
        vVar.c(str);
        return true;
    }

    public void x(String str) {
        boolean z16;
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "startBackgroundAudioPlay", null);
        q qVarG = g();
        if (qVarG == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "startBackgroundAudioPlay, backgroundAudioPlayer is null", null);
            return;
        }
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "startPlay, videoPlayer:" + qVarG.getName(), null);
        v vVar = (v) qVarG.i(v.class);
        if (vVar == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "startPlay, playerAddOnVideoController is null", null);
            z16 = false;
        } else {
            if (str == null) {
                vVar.start();
            } else {
                vVar.c(str);
            }
            z16 = true;
        }
        if (z16) {
            this.f259787m = false;
            this.f259783f.f259806b.requestFocus();
            e eVar = this.f259785h;
            if (eVar != null) {
                eVar.a();
            }
            Iterator it = new ArrayList(this.f259786i).iterator();
            while (it.hasNext()) {
                ((e) it.next()).a();
            }
        }
        this.f259792r = true;
    }

    public void y() {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "stopBackgroundAudioPlay", null);
        q qVarG = g();
        if (qVarG == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "stopBackgroundAudioPlay, backgroundAudioPlayer is null", null);
            return;
        }
        if (w(qVarG, null)) {
            this.f259787m = false;
            this.f259783f.a();
        }
        q();
    }

    public final boolean z(q qVar) {
        m2.j("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "playAudio, videoPlayer:" + qVar.getName(), null);
        u uVar = (u) qVar.i(u.class);
        if (uVar == null) {
            m2.s("MicroMsg.AppBrand.AppBrandRuntimeAudioOfVideoBackgroundPlayManager", "playAudio, videoPlayerAddOnPlayAudio is null", null);
            return false;
        }
        uVar.j();
        n(qVar);
        return true;
    }
}
