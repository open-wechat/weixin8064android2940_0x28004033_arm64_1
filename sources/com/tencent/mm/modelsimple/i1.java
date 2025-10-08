package com.tencent.mm.modelsimple;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.LinkedList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.nc6;
import wq4.oc6;
import wq4.v9;

/* loaded from: classes9.dex */
public class i1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, p90.h {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f67204d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f67205e;

    /* renamed from: f, reason: collision with root package name */
    public String f67206f;

    public i1(String str, int i16, LinkedList linkedList) {
        M(str, i16, linkedList, "", "", 0, null);
    }

    public final JSONObject K(int i16, JSONObject jSONObject) throws JSONException {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("jumpType", i16);
            jSONObject2.put("wording", jSONObject.optString("wording"));
            jSONObject2.put("extra", jSONObject.optString("extra"));
            if (i16 == 1) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("appusername", jSONObject.optString(d4.COL_USERNAME) + "@app");
                jSONObject3.put(ConstantsKinda.INTENT_LITEAPP_PATH, jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH));
                jSONObject2.put("miniAppInfo", jSONObject3);
            } else {
                if (i16 != 2) {
                    return null;
                }
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", jSONObject.optString("url"));
                jSONObject2.put("html5Info", jSONObject4);
            }
            return jSONObject2;
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneTranslateLink", e16, "parseFinderComponentJumpInfo exception", new Object[0]);
            return null;
        }
    }

    public oc6 L() {
        com.tencent.mm.protobuf.f fVar;
        com.tencent.mm.modelbase.o oVar = this.f67205e;
        if (oVar == null || (fVar = oVar.f66621b.f66604a) == null) {
            return null;
        }
        return (oc6) fVar;
    }

    public final void M(String str, int i16, LinkedList linkedList, String str2, String str3, int i17, v9 v9Var) {
        m2.j("MicroMsg.NetSceneTranslateLink", "ticket link = " + str + "; scene = " + i16 + "; token = " + str2 + "; sdkVersion = " + str3 + "; authenticationResult = " + i17, null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nc6();
        lVar.f66575b = new oc6();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/translatelink";
        lVar.f66577d = 1200;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f67205e = oVarA;
        nc6 nc6Var = (nc6) oVarA.f66620a.f66594a;
        nc6Var.f405584d = str;
        nc6Var.f405585e = i16;
        nc6Var.f405587g = linkedList;
        nc6Var.f405588h = str2;
        nc6Var.f405589i = str3;
        nc6Var.f405591n = i17;
        nc6Var.f405592o = v9Var;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67204d = u0Var;
        return dispatch(sVar, this.f67205e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1200;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f67204d.onSceneEnd(i17, i18, str, this);
    }

    public i1(String str, int i16, LinkedList linkedList, String str2, String str3, int i17, v9 v9Var) {
        M(str, i16, linkedList, str2, str3, i17, v9Var);
    }
}
