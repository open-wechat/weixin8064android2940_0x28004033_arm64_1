package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import org.webrtc.EglBase;
import org.webrtc.GlRectDrawer;
import org.webrtc.IRenderer;
import org.webrtc.SurfaceViewRenderer;
import org.webrtc.TextureViewRenderer;

/* loaded from: classes8.dex */
public class i extends c41.d {
    public static final int CTRL_INDEX = 1117;
    public static final String NAME = "insertWebRTCRendererView";

    @Override // c41.i
    public void C(com.tencent.mm.plugin.appbrand.jsapi.l component, JSONObject jSONObject) {
        kotlin.jvm.internal.o.g(component, "component");
        ((h7) ((com.tencent.luggage.sdk.jsapi.component.b) component)).c1().L.t0();
    }

    @Override // c41.i
    public Boolean G(JSONObject jSONObject) {
        Boolean boolValueOf;
        if (jSONObject != null) {
            try {
                boolValueOf = Boolean.valueOf(jSONObject.getBoolean("underGameView"));
            } catch (JSONException unused) {
            }
        } else {
            boolValueOf = null;
        }
        m2.j("MicroMsg.JsApiInsertWebRTCRendererView", "getUnderView " + boolValueOf, null);
        return boolValueOf;
    }

    @Override // c41.i
    public int H(JSONObject data) {
        kotlin.jvm.internal.o.g(data, "data");
        return data.getInt("viewId");
    }

    @Override // c41.d
    public View K(com.tencent.mm.plugin.appbrand.jsapi.t tVar, JSONObject jSONObject) {
        com.tencent.luggage.sdk.jsapi.component.b bVar = (com.tencent.luggage.sdk.jsapi.component.b) tVar;
        if (bVar == null) {
            return null;
        }
        Context context = bVar.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        c cVar = new c(this, context);
        cVar.setBackgroundColor(-1);
        return cVar;
    }

    public e P() {
        return e.f78875e;
    }

    public void Q(com.tencent.luggage.sdk.jsapi.component.b component, int i16) {
        kotlin.jvm.internal.o.g(component, "component");
        m2.j("MicroMsg.JsApiInsertWebRTCRendererView", "hy: on first frame rendered " + i16, null);
        d dVar = new d();
        dVar.p(((h7) component).c1());
        dVar.s("viewId", Integer.valueOf(i16));
        dVar.m();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [org.webrtc.TextureViewRenderer] */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.tencent.mm.plugin.appbrand.jsapi.webrtc.i] */
    @Override // c41.d
    /* renamed from: R, reason: merged with bridge method [inline-methods] */
    public void N(com.tencent.luggage.sdk.jsapi.component.b bVar, int i16, View view, JSONObject jSONObject) {
        SurfaceViewRenderer surfaceViewRenderer;
        com.tencent.mm.plugin.appbrand.jsruntime.t jsRuntime;
        com.tencent.mm.plugin.appbrand.jsruntime.f0 f0Var;
        m2.j("MicroMsg.JsApiInsertWebRTCRendererView", "hy: try insert webrtc view " + i16, null);
        if (bVar != null) {
            int[] iArr = EglBase.CONFIG_PLAIN;
            EglBase eglBaseCreate = EglBase.EglBaseStatic.create(null, iArr);
            int iOrdinal = P().ordinal();
            if (iOrdinal == 0) {
                surfaceViewRenderer = new SurfaceViewRenderer(bVar.getContext());
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                surfaceViewRenderer = new TextureViewRenderer(bVar.getContext());
            }
            kotlin.jvm.internal.o.d(eglBaseCreate);
            surfaceViewRenderer.init(eglBaseCreate.getEglBaseContext(), new h(this, bVar, i16), iArr, new GlRectDrawer());
            S(bVar, surfaceViewRenderer, i16);
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.webrtc.JsApiInsertWebRTCRendererView.HolderView");
            c cVar = (c) view;
            cVar.setVideoSink(surfaceViewRenderer);
            cVar.addView(surfaceViewRenderer, new ViewGroup.LayoutParams(-1, -1));
            com.tencent.mm.plugin.appbrand.service.c0 c0VarC1 = ((h7) bVar).c1();
            if (c0VarC1 == null || (jsRuntime = c0VarC1.getJsRuntime()) == null || (f0Var = (com.tencent.mm.plugin.appbrand.jsruntime.f0) jsRuntime.r0(com.tencent.mm.plugin.appbrand.jsruntime.f0.class)) == null) {
                return;
            }
            f0Var.post(new f(view, jSONObject, bVar));
        }
    }

    public void S(com.tencent.luggage.sdk.jsapi.component.b bVar, IRenderer renderView, int i16) {
        kotlin.jvm.internal.o.g(renderView, "renderView");
    }
}
