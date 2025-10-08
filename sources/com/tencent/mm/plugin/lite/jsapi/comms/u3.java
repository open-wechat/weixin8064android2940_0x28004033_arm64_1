package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z7;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class u3 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String strOptString = jSONObject.optString("url");
        if (((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Jc(strOptString)) {
            strOptString = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Qb(str, this.f134946e.f335423a, strOptString);
            z7 z7VarA = z7.a(strOptString);
            String str2 = z7VarA.f199965f;
            if (str2 != null) {
                String strK = e8.k(str2, false, false);
                if (!str2.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (z2VarO.a() ? z2VarO.f199952a.B(z2VarO.f199953b) : false) {
                com.tencent.mm.sdk.platformtools.m2.e("LiteAppJsApiPreloadVideo", "no need preload, file exist:%s", strOptString);
                this.f134946e.d();
                return;
            }
        }
        String str3 = strOptString;
        qc.c cVar = this.f134946e;
        if (nr2.y.f313530d.a().f313533b.b(LiteAppCenter.getCacheKeyByUrl(str, cVar.f335423a, cVar.f335425c, str3), jSONObject.optInt("ratio")) == 0) {
            this.f134946e.d();
        } else {
            this.f134946e.b("preload video fail.");
        }
    }
}
