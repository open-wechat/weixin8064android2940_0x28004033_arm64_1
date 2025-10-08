package s61;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import org.json.JSONObject;
import s65.a1;

/* loaded from: classes6.dex */
public class c extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 1460;
    private static final String NAME = "operateSnapshotWebView";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException {
        String str;
        String str2;
        y yVar = (y) lVar;
        m2.j("Luggage.JsApiOperateSnapshotWebView", "operateSnapshotWebView data: " + jSONObject, null);
        if (yVar == null) {
            m2.s("Luggage.JsApiOperateSnapshotWebView", "operateSnapshotWebView fail, env is null", null);
            return;
        }
        if (jSONObject == null) {
            m2.s("Luggage.JsApiOperateSnapshotWebView", "operateSnapshotWebView fail, data is null", null);
            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
            str2 = str != null ? str : "";
            String str3 = z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 4);
            } catch (Exception e16) {
                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            yVar.a(i16, u(str2, jSONObject2));
            return;
        }
        a aVar = (a) yVar.getRuntime().i1(a.class);
        String strOptString = jSONObject.optString("type");
        if (strOptString != null) {
            switch (strOptString.hashCode()) {
                case -1783761045:
                    if (strOptString.equals("takeSnapshot")) {
                        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("rect");
                        int iOptInt = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("x") : 0;
                        int iOptInt2 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("y") : 0;
                        int iOptInt3 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("width") : 0;
                        int iOptInt4 = jSONObjectOptJSONObject != null ? jSONObjectOptJSONObject.optInt("height") : 0;
                        long jOptLong = jSONObject.optLong("snapshotAfterScroll", 200L);
                        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("scrollTo");
                        int iOptInt5 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("x") : 0;
                        int iOptInt6 = jSONObjectOptJSONObject2 != null ? jSONObjectOptJSONObject2.optInt("y") : 0;
                        androidx.lifecycle.y lifecycleOwner = yVar.getLifecycleOwner();
                        x0 x0VarA = lifecycleOwner != null ? androidx.lifecycle.z.a(lifecycleOwner) : y0.b();
                        o0 o0Var = p1.f293214a;
                        kotlinx.coroutines.l.d(x0VarA, ((yk5.a) b0.f293133a).f437514h, null, new b(aVar, iOptInt5, iOptInt6, iOptInt, iOptInt2, iOptInt3, iOptInt4, jOptLong, yVar, i16, this, null), 2, null);
                        break;
                    }
                    break;
                case -449313604:
                    if (strOptString.equals("execScript")) {
                        String strOptString2 = jSONObject.optString("script", "");
                        if (aVar != null) {
                            o.d(strOptString2);
                            a1.f(new e(strOptString2, (k) aVar));
                        }
                        str = TextUtils.isEmpty(null) ? "ok" : null;
                        str2 = str != null ? str : "";
                        String str4 = z.f182616a;
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("errno", 0);
                        } catch (Exception e17) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
                        }
                        yVar.a(i16, u(str2, jSONObject3));
                        break;
                    }
                    break;
                case 3417674:
                    if (strOptString.equals("open")) {
                        if (yVar.getF139119d() != null) {
                            String strOptString3 = jSONObject.optString("html", "");
                            if (aVar != null) {
                                Context f139119d = yVar.getF139119d();
                                o.f(f139119d, "getContext(...)");
                                o.d(strOptString3);
                                a1.f(new i(f139119d, (k) aVar, strOptString3));
                            }
                            String strOptString4 = jSONObject.optString("script", "");
                            if (aVar != null) {
                                o.d(strOptString4);
                                a1.f(new e(strOptString4, (k) aVar));
                            }
                            str = TextUtils.isEmpty(null) ? "ok" : null;
                            str2 = str != null ? str : "";
                            String str5 = z.f182616a;
                            JSONObject jSONObject4 = new JSONObject();
                            try {
                                jSONObject4.put("errno", 0);
                            } catch (Exception e18) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e18);
                            }
                            yVar.a(i16, u(str2, jSONObject4));
                            break;
                        } else {
                            m2.s("Luggage.JsApiOperateSnapshotWebView", "operateSnapshotWebView open fail, context is null", null);
                            str = TextUtils.isEmpty(null) ? "fail:internal error" : null;
                            str2 = str != null ? str : "";
                            String str6 = z.f182616a;
                            JSONObject jSONObject5 = new JSONObject();
                            try {
                                jSONObject5.put("errno", 4);
                            } catch (Exception e19) {
                                m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e19);
                            }
                            yVar.a(i16, u(str2, jSONObject5));
                            break;
                        }
                    }
                    break;
                case 94756344:
                    if (strOptString.equals("close")) {
                        if (aVar != null) {
                            a1.f(new d((k) aVar));
                        }
                        str = TextUtils.isEmpty(null) ? "ok" : null;
                        str2 = str != null ? str : "";
                        String str7 = z.f182616a;
                        JSONObject jSONObject6 = new JSONObject();
                        try {
                            jSONObject6.put("errno", 0);
                        } catch (Exception e26) {
                            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e26);
                        }
                        yVar.a(i16, u(str2, jSONObject6));
                        break;
                    }
                    break;
            }
        }
    }
}
