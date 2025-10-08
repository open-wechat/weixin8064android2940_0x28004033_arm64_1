package com.tencent.mm.plugin.appbrand.skyline.nativeview;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import ke.z1;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class r0 extends lf.a implements ga1.f {

    /* renamed from: g */
    public re.b f83745g;

    /* renamed from: h */
    public Runnable f83746h;

    /* renamed from: i */
    public ze.f f83747i;

    /* renamed from: m */
    public final a f83748m = new a();

    @Override // ga1.f
    public void a(int i16, String event, String params) {
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(params, "params");
        StringBuilder sb6 = new StringBuilder("onNativeViewEvent component:");
        ze.f fVar = this.f83747i;
        sb6.append(fVar != null ? fVar.l() : null);
        sb6.append(" viewId:");
        sb6.append(i16);
        sb6.append(" event:");
        sb6.append(event);
        sb6.append(" params:");
        sb6.append(params);
        m2.j("SkylineNativeViewPluginHandler", sb6.toString(), null);
        ze.f fVar2 = this.f83747i;
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar2 != null ? fVar2.l() : null;
        h7 h7Var = lVarL instanceof h7 ? (h7) lVarL : null;
        if (h7Var != null) {
            Integer numValueOf = Integer.valueOf(i16);
            a aVar = this.f83748m;
            aVar.s("viewId", numValueOf);
            aVar.s("event", event);
            try {
                aVar.s("param", new JSONObject(params));
            } catch (Exception unused) {
                aVar.s("param", params);
            }
            h7Var.j(aVar, null);
        }
    }

    @Override // lf.b
    public String b(ze.f invokeContext) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        m2.j("SkylineNativeViewPluginHandler", "@@@handleJsApi invokeContext:" + invokeContext, null);
        if (invokeContext instanceof com.tencent.mm.plugin.appbrand.extendplugin.b) {
            com.tencent.mm.plugin.appbrand.extendplugin.b bVar = (com.tencent.mm.plugin.appbrand.extendplugin.b) invokeContext;
            com.tencent.mm.plugin.appbrand.jsapi.l lVarL = bVar.l();
            com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = bVar.f73600c;
            JSONObject jSONObject = bVar.f73599b;
            int i16 = bVar.f73598a;
            m2.j("SkylineNativeViewPluginHandler", "*** handler(%s) handleJsApi(%s), data:%s", q(), j0Var.k(), jSONObject.toString());
            q0 q0Var = new q0(j0Var, this, invokeContext, lVarL, i16, jSONObject);
            synchronized (this) {
                if (this.f83745g == null) {
                    this.f83746h = q0Var;
                    return null;
                }
                q0Var.run();
            }
        }
        return null;
    }

    @Override // lf.a, lf.b
    public void c(MotionEvent motionEvent) {
        if (motionEvent != null) {
            k0 k0Var = k0.f83707a;
        }
    }

    @Override // ga1.f
    public void e(String event, String data) {
        com.tencent.mm.plugin.appbrand.service.c0 c0VarC1;
        kotlin.jvm.internal.o.g(event, "event");
        kotlin.jvm.internal.o.g(data, "data");
        ze.f fVar = this.f83747i;
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar != null ? fVar.l() : null;
        h7 h7Var = lVarL instanceof h7 ? (h7) lVarL : null;
        m2.j("SkylineNativeViewPluginHandler", "onPublishEvent event:" + event + " data:" + data + " pageViewWC:" + h7Var, null);
        if (h7Var == null || (c0VarC1 = h7Var.c1()) == null) {
            return;
        }
        c0VarC1.e(event, data, 0);
    }

    @Override // lf.b
    public void f() {
    }

    @Override // lf.b
    public boolean g(ze.f fVar) {
        return true;
    }

    @Override // lf.a, lf.b
    public void j(Surface surface) {
    }

    @Override // ga1.f
    public void k() {
        z1 z1Var;
        StringBuilder sb6 = new StringBuilder("component:");
        ze.f fVar = this.f83747i;
        sb6.append(fVar != null ? fVar.l() : null);
        sb6.append(" onRenderCompleted id:");
        sb6.append(this.f298014d);
        m2.j("SkylineNativeViewPluginHandler", sb6.toString(), null);
        ze.f fVar2 = this.f83747i;
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar2 != null ? fVar2.l() : null;
        h7 h7Var = lVarL instanceof h7 ? (h7) lVarL : null;
        if (h7Var != null) {
            m2.j("MicroMsg.AppBrandPageViewWC", "restoreSkylineViewOnPause", null);
            if (h7Var.R) {
                m2.s("MicroMsg.AppBrandPageViewWC", "restoreSkylineViewOnPause ignore", null);
            } else {
                if (!(h7Var.Y0() instanceof ne.w) || (z1Var = ((ne.w) h7Var.Y0()).i0().f310641i) == null) {
                    return;
                }
                z1Var.pause();
            }
        }
    }

    @Override // lf.a, lf.b
    public void l(Bitmap bitmap) {
    }

    @Override // ga1.f
    public void m() {
        StringBuilder sb6 = new StringBuilder("component:");
        ze.f fVar = this.f83747i;
        sb6.append(fVar != null ? fVar.l() : null);
        sb6.append(" onRenderStart id:");
        sb6.append(this.f298014d);
        m2.j("SkylineNativeViewPluginHandler", sb6.toString(), null);
        ze.f fVar2 = this.f83747i;
        com.tencent.mm.plugin.appbrand.jsapi.l lVarL = fVar2 != null ? fVar2.l() : null;
        h7 h7Var = lVarL instanceof h7 ? (h7) lVarL : null;
        if (h7Var != null) {
            m2.j("MicroMsg.AppBrandPageViewWC", "skipSkylineViewOnPauseOnce", null);
            if (h7Var.Y0() instanceof ne.w) {
                ((ne.w) h7Var.Y0()).i0().f310642m = true;
            }
        }
    }

    @Override // lf.b
    public void p(SurfaceTexture surfaceTexture) {
        synchronized (this) {
            kotlin.jvm.internal.o.e(surfaceTexture, "null cannot be cast to non-null type com.tencent.luggage.skyline.wxa.nativeview.SkylineSurfaceTexture");
            this.f83745g = (re.b) surfaceTexture;
            Runnable runnable = this.f83746h;
            if (runnable != null) {
                ((q0) runnable).run();
            }
        }
        StringBuilder sb6 = new StringBuilder("id:");
        sb6.append(this.f298014d);
        sb6.append(" handlePluginReady width:");
        re.b bVar = this.f83745g;
        sb6.append(bVar != null ? Integer.valueOf(bVar.f344554a) : null);
        sb6.append(" height:");
        re.b bVar2 = this.f83745g;
        sb6.append(bVar2 != null ? Integer.valueOf(bVar2.f344555b) : null);
        m2.j("SkylineNativeViewPluginHandler", sb6.toString(), null);
    }
}
