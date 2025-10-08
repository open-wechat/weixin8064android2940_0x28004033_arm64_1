package p41;

import android.view.View;
import cb1.w0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class m0 extends k0 {

    /* renamed from: i */
    public w0 f324165i;

    @Override // c41.d, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l component, JSONObject jSONObject, int i16) throws JSONException {
        kotlin.jvm.internal.o.g(component, "component");
        if ((component instanceof l31.o) || (component instanceof b31.p)) {
            Boolean boolFa = ((j20.u) ((j20.x) bv4.n0.c(j20.x.class))).fa(component.getAppId(), ((h21.o0) component.b(h21.o0.class)).f258277r.f71036d);
            kotlin.jvm.internal.o.f(boolFa, "isGameLiving(...)");
            if (boolFa.booleanValue()) {
                m2.j("MicroMsg.JsApiInsertCameraWC", "is game living", null);
                component.a(i16, o("fail: " + is4.a.r(component.getF139119d(), R.string.a0u)));
                return;
            }
        }
        B(component, jSONObject, i16, component.getF139120e());
    }

    @Override // p41.k0, c41.d
    public void O(com.tencent.mm.plugin.appbrand.jsapi.t tVar, int i16, View view, JSONObject jSONObject, c41.n nVar) throws JSONException {
        super.O(tVar, i16, view, jSONObject, nVar);
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer");
        Object objD = ((CoverViewContainer) view).d(View.class);
        kotlin.jvm.internal.o.e(objD, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.camera.ICameraView");
        ((a0) objD).setCameraLife(new l0(this, tVar));
    }
}
