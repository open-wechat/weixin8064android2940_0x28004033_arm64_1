package com.tencent.mm.plugin.lite.jsapi.comms;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class o5 extends com.tencent.mm.plugin.lite.api.p {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v19, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r9v32 */
    /* JADX WARN: Type inference failed for: r9v33 */
    /* JADX WARN: Type inference failed for: r9v38, types: [int] */
    /* JADX WARN: Type inference failed for: r9v39, types: [int] */
    /* JADX WARN: Type inference failed for: r9v44, types: [qc.c] */
    /* JADX WARN: Type inference failed for: r9v45 */
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        ?? r96;
        com.tencent.mm.sdk.platformtools.m2.j("StartDownloadChatFile", "invoke %s.", this.f335422d);
        String strOptString = jSONObject.optString("messageSvrId");
        String strOptString2 = jSONObject.optString("chatName");
        String strOptString3 = jSONObject.optString("extInfo");
        if (strOptString.isEmpty() || strOptString2.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", "invalid param %s", jSONObject.toString());
            this.f134946e.b("invalid param");
            return;
        }
        h00.f fVar = new h00.f(strOptString2, Long.parseLong(strOptString));
        fVar.f257213e = new h00.a(strOptString3);
        fVar.f257214f = h00.b.f257191g;
        fVar.f257211c = new m5(this);
        fVar.f257212d = new n5(this);
        int i16 = 1;
        if (!this.f335422d.equals("queryChatFileStatus")) {
            if (!this.f335422d.equals("startDownloadChatFile")) {
                com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", "unknown jsapi name %s", this.f335422d);
                this.f134946e.b("invoke jsapi error.");
                return;
            }
            ((d00.e) ((e00.i) bv4.n0.c(e00.i.class))).Fa(fVar);
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("complete", false);
                this.f134946e.f(jSONObject2, true);
                return;
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", "%s json exception: %s", this.f335422d, e16.toString());
                this.f134946e.b("start download json exception");
                return;
            }
        }
        h00.g gVarIa = ((d00.e) ((e00.i) bv4.n0.c(e00.i.class))).Ia(fVar);
        int i17 = gVarIa.f257215a;
        if (i17 == 102) {
            r96 = 0;
            i16 = 0;
        } else {
            ((com.tencent.mm.pluginsdk.model.app.a3) ((vr.x1) bv4.n0.c(vr.x1.class))).aa(false);
            if (i17 == 101) {
                long j16 = gVarIa.f257217c;
                r96 = j16 != 0 ? (int) ((gVarIa.f257216b / j16) * 100.0d) : false;
                z = true;
            } else {
                i16 = i17 == 199 ? 2 : -1;
                r96 = 0;
            }
        }
        try {
            ?? jSONObject3 = new JSONObject();
            jSONObject3.put("status", i16);
            jSONObject3.put("progress", r96);
            this.f134946e.f(jSONObject3, z);
        } catch (JSONException e17) {
            com.tencent.mm.sdk.platformtools.m2.e("StartDownloadChatFile", "%s json exception: %s", this.f335422d, e17.toString());
            this.f134946e.b("file status json exception");
        }
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
