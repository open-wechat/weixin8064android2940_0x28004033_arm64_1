package ff;

import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.ITXLivePushListener;
import com.tencent.rtmp.TXLiveConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class t0 implements ITXLivePushListener {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ i0 f228608b;

    public t0(i0 i0Var) {
        this.f228608b = i0Var;
    }

    @Override // com.tencent.rtmp.ITXLivePushListener
    public void onNetStatus(Bundle bundle) throws JSONException {
        i0 i0Var = this.f228608b;
        if (i0Var.H()) {
            gf.d dVar = i0Var.f228511n;
            int i16 = i0Var.f298014d;
            p81.q qVar = (p81.q) dVar;
            qVar.getClass();
            p81.p pVar = new p81.p(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewId", i16);
                JSONObject jSONObject2 = new JSONObject();
                if (bundle != null) {
                    for (String str : bundle.keySet()) {
                        jSONObject2.put(str, bundle.get(str));
                    }
                }
                jSONObject.put("info", jSONObject2);
                qVar.a(pVar, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherEventHandler", "onXWebLivePusherNetStatus fail", e16);
            }
        }
    }

    @Override // com.tencent.rtmp.ITXLivePushListener
    public void onPushEvent(int i16, Bundle bundle) throws JSONException {
        if (this.f228608b.H()) {
            i0 i0Var = this.f228608b;
            gf.d dVar = i0Var.f228511n;
            int i17 = i0Var.f298014d;
            p81.q qVar = (p81.q) dVar;
            qVar.getClass();
            p81.o oVar = new p81.o(null);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("viewId", i17);
                jSONObject.put("errCode", i16);
                jSONObject.put("errMsg", bundle == null ? "" : bundle.getString(TXLiveConstants.EVT_DESCRIPTION));
                qVar.a(oVar, jSONObject);
            } catch (JSONException e16) {
                m2.e("MicroMsg.SameLayer.AppBrandLivePusherEventHandler", "onXWebLivePusherEvent fail", e16);
            }
        }
        i0 i0Var2 = this.f228608b;
        gf.c cVar = i0Var2.f228512o;
        if (cVar != null) {
            if (i16 != 1002 && i16 != 1003 && i16 != 1018) {
                if (i16 == -1307) {
                    ((p81.h) cVar).e(i0Var2, i0Var2.f228513p);
                    return;
                }
                return;
            }
            if (i0Var2.G) {
                return;
            }
            i0 i0Var3 = this.f228608b;
            gf.c cVar2 = i0Var3.f228512o;
            ze.f fVar = i0Var3.f228513p;
            p81.h hVar = (p81.h) cVar2;
            hVar.f325766e = true;
            hVar.f325767f = h81.h.a(fVar);
            hVar.a();
            String strW = i0Var3.w();
            b41.e.f11854e.T(b41.d.f11851h, true, strW);
            String appId = fVar.getAppId();
            p81.a aVar = new p81.a(hVar, strW, i0Var3, fVar);
            hVar.f325769h = aVar;
            com.tencent.mm.plugin.appbrand.x0.a(appId, aVar);
            if (hVar.f325764c) {
                l81.i iVarC = hVar.c(fVar);
                if (iVarC != null) {
                    AppBrandRuntime appBrandRuntimeA = h81.h.a(fVar);
                    m2.j(iVarC.f296579d, "onPushBegin, runtime:%s, LivePusher:%s", appBrandRuntimeA.f70470m, i0Var3.h());
                    iVarC.c(appBrandRuntimeA, 1);
                }
            } else {
                m2.j("MicroMsg.SameLayer.AppBrandLivePusherCustomHandler", "pushBegin, not voip mode", null);
            }
            af.m0 m0Var = hVar.f325770i;
            if (m0Var == null) {
                hVar.f325771j = hVar.f325772k ? 2 : 3;
            } else {
                m0Var.l();
                hVar.f325770i.d(hVar.f325772k);
            }
        }
    }
}
