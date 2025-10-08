package s91;

import ah0.v;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.appstorage.f2;
import com.tencent.mm.plugin.appbrand.appstorage.i3;
import com.tencent.mm.plugin.appbrand.appstorage.t1;
import com.tencent.mm.plugin.appbrand.jsapi.f;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import t91.i;
import t91.q;
import wk5.i0;

/* loaded from: classes8.dex */
public final class b extends f {
    public static final int CTRL_INDEX = 1276;
    public static final String NAME = "insertMagicBrushFrame";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject data, int i16) throws JSONException {
        String str;
        com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.a aVarM2;
        i iVar;
        y env = (y) lVar;
        o.g(env, "env");
        o.g(data, "data");
        this.f76531e = false;
        if (!data.has("frameId")) {
            String str2 = TextUtils.isEmpty(null) ? "fail:jsapi invalid request data" : null;
            str = str2 != null ? str2 : "";
            String str3 = z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 101);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            env.a(i16, u(str, jSONObject));
            return;
        }
        int iOptInt = data.optInt("frameId", 0);
        String strOptString = data.optString(WxaLiteAppInfo.KEY_EXTRA_DATA);
        String strOptString2 = data.optString("fsPath");
        if (strOptString2 != null) {
            t1 fileSystem = env.getFileSystem();
            f2 f2Var = fileSystem instanceof f2 ? (f2) fileSystem : null;
            t1 t1VarA = f2Var != null ? f2Var.a(strOptString2) : null;
            i3 i3Var = t1VarA instanceof i3 ? (i3) t1VarA : null;
            String str4 = i3Var != null ? i3Var.f71818e : null;
            if (!(str4 == null || str4.length() == 0)) {
                strOptString2 = i0.u(strOptString2, str4, "", false);
            }
        } else {
            strOptString2 = null;
        }
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("position");
        int iOptInt2 = data.optInt("biz");
        int iOptInt3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("width", 0) : 0;
        int iOptInt4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height", 0) : 0;
        ICommLibReader iCommLibReaderZ = env.z();
        if (iCommLibReaderZ == null) {
            String str5 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str = str5 != null ? str5 : "";
            String str6 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e17) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            env.a(i16, u(str, jSONObject2));
            return;
        }
        AppBrandRuntime runtime = env.getRuntime();
        k6 k6Var = runtime instanceof k6 ? (k6) runtime : null;
        if (k6Var == null || (aVarM2 = k6Var.m2()) == null) {
            String str7 = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str = str7 != null ? str7 : "";
            String str8 = z.f182616a;
            JSONObject jSONObject3 = new JSONObject();
            try {
                jSONObject3.put("errno", 4);
            } catch (Exception e18) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
            }
            env.a(i16, u(str, jSONObject3));
            return;
        }
        com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b bVar = (com.tencent.mm.plugin.appbrand.magicbrush_frame.appbrand_host.b) aVarM2;
        SparseArray sparseArray = bVar.f80807c;
        int iIndexOfKey = sparseArray.indexOfKey(iOptInt2);
        if (iIndexOfKey >= 0) {
            Object objValueAt = sparseArray.valueAt(iIndexOfKey);
            o.d(objValueAt);
            iVar = (i) objValueAt;
        } else {
            t91.z zVar = new t91.z(bVar.f80805a, iOptInt2, strOptString2, iCommLibReaderZ);
            sparseArray.put(iOptInt2, zVar);
            iVar = zVar;
        }
        t91.z zVar2 = (t91.z) iVar;
        zVar2.e(new q(zVar2, iOptInt, strOptString, iOptInt3, iOptInt4));
        String strOptString3 = data.optString("appId");
        h0 h0Var = new h0();
        com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b bVarA = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.a(data.optString("envVersion"), com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.RELEASE);
        h0Var.f292782d = bVarA;
        if (bVarA == com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.DEVELOP) {
            h0Var.f292782d = com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.b.TRIAL;
        }
        v.V(new a(iVar, strOptString3, h0Var, data.optString("appPath")));
        String str9 = TextUtils.isEmpty(null) ? "ok" : null;
        str = str9 != null ? str9 : "";
        String str10 = z.f182616a;
        JSONObject jSONObject4 = new JSONObject();
        try {
            jSONObject4.put("errno", 0);
        } catch (Exception e19) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
        }
        env.a(i16, u(str, jSONObject4));
    }
}
