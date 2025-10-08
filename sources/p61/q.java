package p61;

import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.appbrand.jsapi.rencentusage.JsApiOperateRecentUsageList$Companion$Parameter;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;
import gl.d4;
import java.util.HashMap;
import java.util.NoSuchElementException;
import org.json.JSONObject;
import ph5.c1;
import wk5.n0;

/* loaded from: classes8.dex */
public final class q extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 854;
    public static final String NAME = "operateRecentUsageList";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        boolean z16;
        c0 c0Var = (c0) lVar;
        if (c0Var == null || jSONObject == null) {
            return;
        }
        m2.j("MicroMsg.operateRecentUsageList", "data = " + jSONObject, null);
        l lVar2 = l.f324591e;
        HashMap mapH = c1.h(new oh5.l(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, 1));
        int iOptInt = jSONObject.optInt("actionType", -1);
        k[] kVarArrValues = k.values();
        int length = kVarArrValues.length;
        int i17 = 0;
        while (true) {
            if (i17 >= length) {
                z16 = true;
                break;
            }
            if (kVarArrValues[i17].f324590d == iOptInt) {
                z16 = false;
                break;
            }
            i17++;
        }
        if (z16) {
            C("fail:illegal actionType", ":" + iOptInt);
            c0Var.a(i16, r("fail:illegal actionType", mapH));
            return;
        }
        String strOptString = jSONObject.optString(d4.COL_USERNAME, "");
        if (strOptString == null || n0.K(strOptString)) {
            C("fail:username is empty", "");
            c0Var.a(i16, r("fail:username is empty", mapH));
            return;
        }
        String strOptString2 = jSONObject.optString("appId", "");
        if (strOptString2 == null || n0.K(strOptString2)) {
            C("fail:appId is empty", "");
            c0Var.a(i16, r("fail:appId is empty", mapH));
            return;
        }
        int iOptInt2 = jSONObject.optInt("versionType", -1);
        if (iOptInt2 == -1) {
            C("fail:versionType is empty", "");
            c0Var.a(i16, r("fail:versionType is empty", mapH));
            return;
        }
        String str = z9.f182649a;
        k.f324588e.getClass();
        for (k kVar : k.values()) {
            if (kVar.f324590d == iOptInt) {
                kotlin.jvm.internal.o.d(strOptString);
                kotlin.jvm.internal.o.d(strOptString2);
                d0.d(str, new JsApiOperateRecentUsageList$Companion$Parameter(kVar, strOptString, strOptString2, iOptInt2), o.class, new p(c0Var, i16, this));
                return;
            }
        }
        throw new NoSuchElementException("Array contains no element matching the predicate.");
    }

    public final String C(String str, String str2) {
        m2.s("MicroMsg.operateRecentUsageList", str + str2, null);
        return str;
    }
}
