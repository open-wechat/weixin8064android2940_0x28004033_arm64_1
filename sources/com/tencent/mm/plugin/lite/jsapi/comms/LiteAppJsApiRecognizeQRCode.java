package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileFailedEvent;
import com.tencent.mm.autogen.events.RecogQBarOfImageFileResultEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.dq;
import dl.fq;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class LiteAppJsApiRecognizeQRCode extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public final IListener f134987g;

    /* renamed from: h, reason: collision with root package name */
    public final IListener f134988h;

    public LiteAppJsApiRecognizeQRCode() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f134987g = new IListener<RecogQBarOfImageFileResultEvent>(b0Var) { // from class: com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiRecognizeQRCode.2
            {
                this.__eventId = 812146647;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                fq fqVar = ((RecogQBarOfImageFileResultEvent) iEvent).f52010g;
                com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiRecognizeQRCode", "recognize qr code success, count: %d", Integer.valueOf(fqVar.f212847b.size()));
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (int i16 = 0; i16 < fqVar.f212847b.size(); i16++) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("codeType", fqVar.f212848c.get(i16));
                        jSONObject2.put("codeVersion", fqVar.f212850e.get(i16));
                        jSONObject2.put("x", fqVar.f212854i.get(i16));
                        jSONObject2.put("y", fqVar.f212855j.get(i16));
                        jSONObject2.put("codeString", fqVar.f212847b.get(i16));
                        jSONArray.put(jSONObject2);
                    } catch (JSONException e16) {
                        com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiRecognizeQRCode", e16.toString(), null);
                    }
                }
                jSONObject.put("count", fqVar.f212847b.size());
                jSONObject.put("items", jSONArray);
                LiteAppJsApiRecognizeQRCode liteAppJsApiRecognizeQRCode = LiteAppJsApiRecognizeQRCode.this;
                liteAppJsApiRecognizeQRCode.f134947f.d(jSONObject, false);
                liteAppJsApiRecognizeQRCode.f134987g.dead();
                liteAppJsApiRecognizeQRCode.f134988h.dead();
                return false;
            }
        };
        this.f134988h = new IListener<RecogQBarOfImageFileFailedEvent>(b0Var) { // from class: com.tencent.mm.plugin.lite.jsapi.comms.LiteAppJsApiRecognizeQRCode.3
            {
                this.__eventId = 1700407223;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) throws JSONException {
                JSONObject jSONObject = new JSONObject();
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiRecognizeQRCode", "recognize qr code failed. path: %s", ((RecogQBarOfImageFileFailedEvent) iEvent).f52009g.f212733a);
                try {
                    jSONObject.put("count", 0);
                } catch (JSONException e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiRecognizeQRCode", e16.toString(), null);
                }
                LiteAppJsApiRecognizeQRCode liteAppJsApiRecognizeQRCode = LiteAppJsApiRecognizeQRCode.this;
                liteAppJsApiRecognizeQRCode.f134947f.d(jSONObject, false);
                liteAppJsApiRecognizeQRCode.f134987g.dead();
                liteAppJsApiRecognizeQRCode.f134988h.dead();
                return false;
            }
        };
    }

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiRecognizeQRCode", "Invoke recognizeQRCode", null);
        String strOptString = jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jc(strOptString)) {
            strOptString = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, strOptString);
        } else if (strOptString.startsWith("http")) {
            Object objC = c();
            if (!(objC instanceof sf5.b)) {
                this.f134946e.b("not found flutter activity");
                return;
            }
            sf5.b bVar = (sf5.b) objC;
            int f27495f = bVar.getF27495f();
            HashMap map = new HashMap();
            map.put("url", strOptString);
            map.put("pageName", bVar.getFlutterViewName());
            qf5.n.i().l(f27495f, "getImageLocalInfo", map, new c4(this));
            return;
        }
        if (strOptString == null || strOptString.isEmpty()) {
            this.f134947f.a("path is empty");
            return;
        }
        RecogQBarOfImageFileEvent recogQBarOfImageFileEvent = new RecogQBarOfImageFileEvent();
        this.f134987g.alive();
        this.f134988h.alive();
        long jNanoTime = System.nanoTime();
        dq dqVar = recogQBarOfImageFileEvent.f52008g;
        dqVar.f212627a = jNanoTime;
        dqVar.f212628b = strOptString;
        recogQBarOfImageFileEvent.e();
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
