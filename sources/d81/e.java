package d81;

import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.sdk.platformtools.q3;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e {

    /* renamed from: a */
    public final n f208947a;

    public e(n view) {
        kotlin.jvm.internal.o.g(view, "view");
        this.f208947a = view;
    }

    public static void a(e eVar, String str, ValueCallback valueCallback, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            valueCallback = null;
        }
        eVar.getClass();
        if (str == null || str.length() == 0) {
            return;
        }
        s4.b(new d(eVar, str, valueCallback));
    }

    @JavascriptInterface
    public final String invokeHandler(String str, String str2, int i16) {
        String strZ = "";
        if (str == null) {
            return "";
        }
        r jsBridgeComponentDelegate = this.f208947a.getJsBridgeComponentDelegate();
        jsBridgeComponentDelegate.getClass();
        j0 j0Var = (j0) jsBridgeComponentDelegate.f208976i.get(str);
        if (j0Var == null) {
            strZ = a.f208940a;
        } else {
            JSONObject jSONObject = null;
            if (j0Var instanceof com.tencent.mm.plugin.appbrand.jsapi.f) {
                if (!(str2 == null || str2.length() == 0)) {
                    try {
                        jSONObject = new JSONObject(str2);
                    } catch (JSONException unused) {
                    }
                }
                if (jSONObject == null) {
                    return a.f208941b;
                }
                com.tencent.mm.plugin.appbrand.jsapi.f fVar = (com.tencent.mm.plugin.appbrand.jsapi.f) j0Var;
                if (fVar.z()) {
                    fVar.A(jsBridgeComponentDelegate, jSONObject, i16);
                } else {
                    ((q3) ((oh5.n) jsBridgeComponentDelegate.f208973f).getValue()).post(new o(j0Var, jsBridgeComponentDelegate, jSONObject, i16));
                }
            } else if (j0Var instanceof z0) {
                if (!(str2 == null || str2.length() == 0)) {
                    try {
                        jSONObject = new JSONObject(str2);
                    } catch (JSONException unused2) {
                    }
                }
                if (jSONObject == null) {
                    return a.f208941b;
                }
                strZ = ((z0) j0Var).z(jsBridgeComponentDelegate, jSONObject);
            } else {
                strZ = a.f208942c;
            }
        }
        return strZ;
    }
}
