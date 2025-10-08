package o34;

import aa0.v;
import aa0.w;
import android.app.Activity;
import android.content.Context;
import bv4.n0;
import c70.h3;
import com.tencent.mm.autogen.mmdata.rpt.WACanvasJSExceptionReportStruct;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.feature.performance.r2;
import com.tencent.mm.magicbrush.plugin.scl.view.MagicSclViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0;
import com.tencent.mm.plugin.appbrand.jsapi.o8;
import com.tencent.mm.plugin.appbrand.jsapi.ua;
import com.tencent.mm.plugin.appbrand.service.h4;
import com.tencent.mm.plugin.downloader.model.k2;
import com.tencent.mm.plugin.finder.live.plugin.ji;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.j4;
import com.tencent.mm.plugin.magicbrush.k5;
import com.tencent.mm.plugin.magicbrush.n4;
import com.tencent.mm.plugin.magicbrush.r3;
import com.tencent.mm.plugin.magicbrush.r4;
import com.tencent.mm.plugin.magicbrush.w3;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import gx.e2;
import hx.i1;
import j23.e0;
import j23.t;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import nk0.x;
import org.json.JSONException;
import org.json.JSONObject;
import p23.r0;
import ph5.c0;
import ph5.p1;
import pk0.f0;
import pk0.j0;
import rd5.t0;
import yr.n3;

/* loaded from: classes8.dex */
public final class p extends j0 {
    public t A;
    public w B;
    public v C;
    public e D;
    public final oh5.g E;

    /* renamed from: x */
    public final p f316356x;

    /* renamed from: y */
    public final Collection f316357y;

    /* renamed from: z */
    public final HashSet f316358z;

    public p() {
        super(null, 1, null);
        this.f316356x = this;
        bv4.m mVarC = n0.c(h4.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        h4 h4Var = (h4) mVarC;
        r3 r3Var = (r3) n0.c(r3.class);
        com.tencent.mm.plugin.appbrand.jsapi.j0 j0VarAb = h4Var.Ab(764);
        kotlin.jvm.internal.o.e(j0VarAb, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandAsyncJsApi<*>");
        this.f316357y = ph5.n0.r0(c0.i(new m34.b(), new m34.a(), new j34.a(), new j34.c(), new j34.b(), new sk0.g(), ((r4) r3Var).fa((com.tencent.mm.plugin.appbrand.jsapi.f) j0VarAb, "wxe208ce76dfa39515"), new n34.a(), new l34.a(), new l34.b()), ((k5) ((w3) n0.c(w3.class))).ma("MagicLiveCard"));
        String name = d34.d.class.getName();
        String name2 = d34.c.class.getName();
        String name3 = r41.v.class.getName();
        ((xr.k) ((n3) n0.c(n3.class))).getClass();
        new ua();
        String name4 = ua.class.getName();
        ((yj0.k) ((yj0.i) n0.c(yj0.i.class))).getClass();
        new o8();
        this.f316358z = p1.b(name, name2, name3, name4, o8.class.getName(), h4Var.Ab(251).getClass().getName(), h4Var.Ab(969).getClass().getName(), h4Var.Ab(970).getClass().getName(), h4Var.Ab(984).getClass().getName(), h4Var.Ab(1065).getClass().getName(), h4Var.Ab(com.tencent.mm.plugin.appbrand.jsapi.channels.r.CTRL_INDEX).getClass().getName(), g0.class.getName(), h4Var.Ab(m0.CTRL_INDEX).getClass().getName());
        this.E = oh5.h.a(new o(this));
    }

    @Override // l23.e
    public Activity B() {
        ConcurrentHashMap concurrentHashMap;
        Collection collectionValues;
        x xVar;
        MagicSclViewContainer magicSclViewContainer;
        Collection collectionValues2 = this.f327893p.values();
        kotlin.jvm.internal.o.f(collectionValues2, "<get-values>(...)");
        f0 f0Var = (f0) ph5.n0.W(collectionValues2);
        Context context = (f0Var == null || (concurrentHashMap = f0Var.f327877f) == null || (collectionValues = concurrentHashMap.values()) == null || (xVar = (x) ph5.n0.W(collectionValues)) == null || (magicSclViewContainer = xVar.f312505l) == null) ? null : magicSclViewContainer.getContext();
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            return activity;
        }
        ((c2) ((h3) n0.c(h3.class))).getClass();
        WeakReference weakReference = r2.f63707d;
        return weakReference != null ? (Activity) weakReference.get() : null;
    }

    @Override // l23.s
    public j23.i E(String containerTag) {
        kotlin.jvm.internal.o.g(containerTag, "containerTag");
        return new bk0.l();
    }

    @Override // pk0.j0, j23.q
    public void F3(String envId, String msg) {
        kotlin.jvm.internal.o.g(envId, "envId");
        kotlin.jvm.internal.o.g(msg, "msg");
        super.F3(envId, msg);
        p34.a aVar = p34.a.f324097a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1740, p34.a.f324100d);
        WACanvasJSExceptionReportStruct wACanvasJSExceptionReportStruct = new WACanvasJSExceptionReportStruct();
        wACanvasJSExceptionReportStruct.f58980e = wACanvasJSExceptionReportStruct.b("AppId", "wx2f3fb5db9f226462", true);
        wACanvasJSExceptionReportStruct.f58981f = 0L;
        wACanvasJSExceptionReportStruct.f58984i = wACanvasJSExceptionReportStruct.b("ErrorMessage", msg, true);
        wACanvasJSExceptionReportStruct.f58979d = 1L;
        m2.j("MagicLiveCardReporter", "reportJsException report appId:" + wACanvasJSExceptionReportStruct.f58980e + " ErrMsg:" + wACanvasJSExceptionReportStruct.f58984i, null);
        wACanvasJSExceptionReportStruct.k();
    }

    @Override // pk0.j0
    public void I() {
        super.I();
        this.B = null;
        this.C = null;
        this.D = null;
        ((e2) ((hx.p1) n0.c(hx.p1.class))).getClass();
        i1 i1Var = k2.f91714a;
        if (i1Var != null) {
            ((CopyOnWriteArraySet) com.tencent.mm.plugin.downloader.event.c.f91548f).remove(i1Var);
        } else {
            com.tencent.mm.plugin.downloader.event.c cVar = com.tencent.mm.plugin.downloader.event.c.f91546d;
        }
        k2.f91714a = null;
        i0();
    }

    @Override // pk0.j0
    public String L() {
        return "MagicLiveCard";
    }

    @Override // pk0.j0
    public void P() {
        super.P();
        bv4.m mVarC = n0.c(j4.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        e0 e0Var = this.f327887g;
        kotlin.jvm.internal.o.d(e0Var);
        this.A = j4.R8((j4) mVarC, ((r0) e0Var).f323881b, null, 2, null);
        MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
        p bizContext = this.f316356x;
        kotlin.jvm.internal.o.g(bizContext, "bizContext");
        mBBuildConfig.f139142v = bizContext;
        mBBuildConfig.f139131h = vs4.c.a();
        mBBuildConfig.f139140t = ((y33.i) n0.c(y33.i.class)).ah(0.01f);
        n4.a(mBBuildConfig, this.f316358z);
        mBBuildConfig.a(this.f316357y);
        f0(mBBuildConfig);
        g0();
    }

    @Override // pk0.j0, j23.q
    public void S7() {
        super.S7();
        v vVar = this.C;
        if (vVar != null) {
            ((ji) vVar).a("dynamicCardServerLost", new JSONObject());
        }
        w wVar = this.B;
        if (wVar != null) {
            wVar.a("dynamicCardServerLost", new JSONObject());
        }
        if (this.D != null) {
            q[] qVarArr = q.f316359d;
            m mVar = m.f316349a;
            m2.j("MicroMsg.SurfaceApp.MagicLiveCardMgr", "cleanUpService", null);
            p pVar = m.f316350b;
            if (pVar != null) {
                pVar.I();
            }
            m.f316350b = null;
        }
        p34.a aVar = p34.a.f324097a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1740, p34.a.f324101e);
        ((IListener) ((oh5.n) this.E).getValue()).dead();
    }

    @Override // pk0.j0
    public void T(f0 root, x frameSet, String info) throws JSONException {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(frameSet, "frameSet");
        kotlin.jvm.internal.o.g(info, "info");
        p34.a.f324097a.b(frameSet.f312494a);
        if (frameSet.f312505l == null) {
            m2.e("MicroMsg.SurfaceApp.MagicLiveCardService", "sclView empty, addCustomView error", null);
        }
        MagicSclViewContainer magicSclViewContainer = frameSet.f312505l;
        kotlin.jvm.internal.o.d(magicSclViewContainer);
        frameSet.f312509p = C(magicSclViewContainer);
        super.T(root, frameSet, info);
    }

    @Override // pk0.j0, j23.q
    public void b() {
        super.b();
        ((t0) t0.f344539d).p(new n(this));
    }

    public final t h0() {
        t tVar = this.A;
        if (tVar != null) {
            return tVar;
        }
        kotlin.jvm.internal.o.o("pkg");
        throw null;
    }

    public final void i0() {
        p34.a aVar = p34.a.f324097a;
        m2.j("MagicLiveCardReporter", "resetReport", null);
        p34.a.f324098b.clear();
        p34.a.f324099c.clear();
    }

    @Override // pk0.j0, j23.q
    public void onCreated() {
        super.onCreated();
        ((IListener) ((oh5.n) this.E).getValue()).alive();
    }

    @Override // pk0.j0, j23.q
    public void onDestroy(int i16) {
        super.onDestroy(i16);
        ((IListener) ((oh5.n) this.E).getValue()).dead();
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x00e0  */
    @Override // pk0.j0, j23.c0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p(int r25, boolean r26) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 334
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o34.p.p(int, boolean):void");
    }
}
