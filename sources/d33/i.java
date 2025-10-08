package d33;

import android.content.Context;
import bv4.n0;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import l23.a0;
import l23.b0;
import l23.x;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class i extends b0 {
    @Override // l23.c0
    public String f() {
        return "openEcsJumpInfo";
    }

    @Override // l23.c0
    public boolean n() {
        return true;
    }

    @Override // l23.b0
    public void s(a0 param) throws JSONException {
        Context contextB;
        kotlin.jvm.internal.o.g(param, "param");
        String strOptString = param.optString("ecsJumpInfo", "");
        kotlin.jvm.internal.o.d(strOptString);
        JSONObject jSONObject = null;
        if (strOptString.length() == 0) {
            m2.e("MBJsApiOpenEcsJumpInfo", "error: ecsJumpInfo is empty", null);
            r().invoke(j(x.f295370d, "ecsJumpInfo is empty"));
            return;
        }
        String strOptString2 = param.optString(WxaLiteAppInfo.KEY_EXTRA_DATA);
        m2.j("MBJsApiOpenEcsJumpInfo", "jump, ecsJumpInfo: " + strOptString + ", extraData: " + strOptString2, null);
        kotlin.jvm.internal.o.d(strOptString2);
        if (strOptString2.length() > 0) {
            try {
                JSONObject jSONObject2 = new JSONObject(strOptString2);
                jSONObject2.put("nativeExtraData", new JSONObject(jSONObject2.toString()));
                jSONObject = jSONObject2;
            } catch (Exception e16) {
                m2.e("MBJsApiOpenEcsJumpInfo", "failed to parse extraData: " + e16, null);
            }
        }
        l23.e eVar = this.f295323a;
        if (eVar == null || (contextB = eVar.B()) == null) {
            contextB = a3.f181960a;
        }
        kotlin.jvm.internal.o.d(contextB);
        np.a aVar = new np.a(contextB);
        aVar.c(jSONObject);
        aVar.d(jSONObject);
        bv4.m mVarC = n0.c(np.m.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        np.m.J4((np.m) mVarC, aVar, strOptString, null, 4, null);
        r().invoke(k());
    }
}
