package com.tencent.mm.plugin.appbrand.jsapi;

import android.os.Bundle;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class m4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f76775d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f76776e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f76777f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m4(JSONObject jSONObject, Bundle bundle, com.tencent.mm.ipcinvoker.r rVar) {
        super(0);
        this.f76775d = jSONObject;
        this.f76776e = bundle;
        this.f76777f = rVar;
    }

    @Override // di5.a
    public Object invoke() {
        JSONArray jSONArrayOptJSONArray;
        b64.f fVarM;
        ((ia0.f1) ((ja0.k0) bv4.n0.c(ja0.k0.class))).getClass();
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = this.f76775d;
        if (jSONObject2 != null) {
            try {
                jSONArrayOptJSONArray = jSONObject2.optJSONArray("arrStrangerContact");
            } catch (Throwable unused) {
            }
        } else {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray != null) {
            JSONArray jSONArray = new JSONArray();
            String strA = p64.f1.a();
            int length = jSONArrayOptJSONArray.length();
            for (int i16 = 0; i16 < length; i16++) {
                String strOptString = jSONArrayOptJSONArray.optString(i16);
                String strGa = ((vx2.q) ((wx2.e) bv4.n0.c(wx2.e.class))).ga(strOptString, 1);
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("hashName", strOptString);
                    JSONObject jSONObject4 = new JSONObject();
                    if (strGa != null) {
                        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
                        String strC = nt0.x1.c(strGa);
                        if (kotlin.jvm.internal.o.b(strC, strGa)) {
                            strC = "";
                        }
                        jSONObject4.put(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, strC);
                        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strGa, true);
                        if (d3VarN.u2() && !d3VarN.r2() && !d3VarN.B2()) {
                            if (!(cw3.q0.f() != null ? ((com.tencent.mm.plugin.sns.storage.m2) cw3.q0.f()).d1(strGa, 5L) : false) && (fVarM = r44.f0.f341985a.M(strGa)) != null) {
                                jSONObject4.put("statusId", fVarM.field_StatusID);
                                if (kotlin.jvm.internal.o.b(strA, strGa)) {
                                    jSONObject4.put("isSelf", true);
                                }
                            }
                        }
                    }
                    jSONObject3.put("info", jSONObject4);
                } catch (Throwable unused2) {
                }
                jSONArray.put(jSONObject3);
            }
            jSONObject.put("arrFriendContact", jSONArray);
        }
        String string = jSONObject.toString();
        Bundle bundle = this.f76776e;
        bundle.putString("resJo", string);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.IPCCheckStrangerRequest", "invoke: resultData:" + jSONObject, null);
        this.f76777f.a(bundle);
        return oh5.f0.f319900a;
    }
}
