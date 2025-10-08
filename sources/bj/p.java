package bj;

import android.view.View;
import android.widget.FrameLayout;
import b43.r0;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$PerformanceScene;
import com.tencent.mm.sdk.platformtools.m2;
import j23.c0;
import j23.e0;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import p23.p0;

/* loaded from: classes8.dex */
public final class p extends hx0.a implements c0, j23.q {

    /* renamed from: d, reason: collision with root package name */
    public e0 f16411d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f16412e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f16413f;

    /* renamed from: g, reason: collision with root package name */
    public fx0.a f16414g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f16415h;

    /* renamed from: i, reason: collision with root package name */
    public b43.q f16416i;

    /* renamed from: m, reason: collision with root package name */
    public final List f16417m = ph5.c0.i(new cj.c(), new cj.b());

    @Override // hx0.a
    public FrameLayout C() {
        return this.f16412e;
    }

    @Override // hx0.a
    public fx0.a D() {
        return this.f16414g;
    }

    @Override // j23.q
    public void F3(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onJSException msg:".concat(msg), null);
    }

    @Override // j23.c0
    public void J2(int i16, View view, int i17, int i18, int i19, int i26) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onCanvasViewLayout canvasId:" + i16 + " left:" + i17 + " top:" + i18 + " width:" + i19 + " height:" + i26, null);
    }

    @Override // j23.q
    public void S7() {
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onConnException", null);
        fx0.a aVar = this.f16414g;
        if (aVar != null) {
            fx0.b[] bVarArr = fx0.b.f233977d;
            fx0.a.a(aVar, 2, "android connException", null, 4, null);
        }
    }

    @Override // j23.q
    public void b() {
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onMainScriptInjected", null);
        this.f16415h = true;
    }

    @Override // j23.c0
    public void j7(int i16, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onCanvasViewDestroy canvasId:" + i16, null);
        FrameLayout frameLayout = this.f16412e;
        if (frameLayout != null) {
            frameLayout.removeView(view);
        }
    }

    @Override // j23.q
    public void onCreated() throws IOException {
        String strD;
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onCreated", null);
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "injectPlayableLibrary", null);
        boolean z16 = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_magic_playable_lib_use_native_js, 0) == 1;
        if (z16) {
            strD = zc1.h.e("playable/wxgame-playable-lib.js");
        } else {
            bv4.m mVarC = n0.c(j4.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            t1 t1VarB = j4.R8((j4) mVarC, "MagicAdPlayableBasic", null, 2, null).b();
            strD = t1VarB != null ? r0.d(t1VarB, "/wxgame-playable-lib.js") : null;
        }
        if (strD != null) {
            kotlin.jvm.internal.o.f(strD.substring(0, 200), "substring(...)");
        }
        e0 e0Var = this.f16411d;
        if (e0Var == null) {
            kotlin.jvm.internal.o.o("magicBrush");
            throw null;
        }
        if (strD == null) {
            strD = "";
        }
        ((p23.r0) e0Var).q(strD, new n(z16));
        e0 e0Var2 = this.f16411d;
        if (e0Var2 == null) {
            kotlin.jvm.internal.o.o("magicBrush");
            throw null;
        }
        p23.r0 r0Var = (p23.r0) e0Var2;
        r0Var.w(new p0(r0Var));
    }

    @Override // j23.q
    public void onDestroy(int i16) {
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onDestroy", null);
    }

    @Override // j23.q
    public void onPause() {
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onPause", null);
    }

    @Override // j23.q
    public void onResume() {
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onResume", null);
    }

    @Override // j23.c0
    public void p(int i16, boolean z16) {
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onCanvasViewFirstFrameRendered canvasId:" + i16, null);
        fx0.a aVar = this.f16414g;
        if (aVar != null) {
            fx0.b[] bVarArr = fx0.b.f233977d;
            fx0.a.a(aVar, 1, "", null, 4, null);
        }
        if (this.f16415h) {
            e0 e0Var = this.f16411d;
            if (e0Var == null) {
                kotlin.jvm.internal.o.o("magicBrush");
                throw null;
            }
            ((p23.r0) e0Var).r();
        }
        m mVar = m.f16407a;
        String sessionId = String.valueOf(hashCode());
        synchronized (mVar) {
            kotlin.jvm.internal.o.g(sessionId, "sessionId");
            long jCurrentTimeMillis = System.currentTimeMillis();
            ConcurrentHashMap concurrentHashMap = m.f16408b;
            l lVar = (l) concurrentHashMap.get(sessionId);
            if (lVar != null && lVar.f16405a > 0) {
                m2.j("MagicPlayableReporter", "reportRenderFinish sessionId:" + sessionId + " time:" + jCurrentTimeMillis + " currentTime:" + (jCurrentTimeMillis - lVar.f16405a), null);
                bv4.m mVarC = n0.c(y33.i.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                y33.i.K8((y33.i) mVarC, sessionId, "MagicPlayable", "", IMagicBrushMonitor$PerformanceScene.FirstFrameFromStart, jCurrentTimeMillis - lVar.f16405a, null, null, 96, null);
            }
            concurrentHashMap.remove(sessionId);
        }
    }

    @Override // j23.c0
    public void z6(int i16, View view) {
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "onCanvasViewCreated canvasId:" + i16, null);
        FrameLayout frameLayout = this.f16413f;
        if (frameLayout != null) {
            frameLayout.addView(view);
        }
    }
}
