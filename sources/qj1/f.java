package qj1;

import android.webkit.JavascriptInterface;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import dl.jx;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes6.dex */
public class f {

    /* renamed from: a */
    public final pj1.d f337600a;

    public f(pj1.d dVar) {
        this.f337600a = dVar;
    }

    public void a(String str, int i16, String str2, String str3) throws JSONException {
        m2.j("MicroMsg.Box.BoxWebViewJSApi", "onDataReady %s %s %s", str, Integer.valueOf(i16), str2);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("requestId", str);
            jSONObject.put("ret", i16);
            jSONObject.put("data", str3);
            x3.h(new e(this, jSONObject));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void closePage() {
        m2.j("MicroMsg.Box.BoxWebViewJSApi", "closePage", null);
        this.f337600a.dismiss();
    }

    @JavascriptInterface
    public void log(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            m2.j("MicroMsg.Box.BoxWebViewJSApi", "[%s][%s]", jSONObject.optString(oa.b.LEVEL, ""), jSONObject.optString("msg", ""));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void openWeAppPage(String str) {
        m2.j("MicroMsg.Box.BoxWebViewJSApi", "openWeAppPage %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString("userName", "");
            String strOptString2 = jSONObject.optString("relativeURL", "");
            String strOptString3 = jSONObject.optString("sceneNote", "");
            StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
            jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
            jxVar.f213336a = strOptString;
            jxVar.f213337b = strOptString2;
            jxVar.f213339d = jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 1000);
            jxVar.f213340e = strOptString3;
            startAppBrandUIFromOuterEvent.e();
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void reportKV(String str) {
        m2.j("MicroMsg.Box.BoxWebViewJSApi", "reportKV %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            ql3.f.INSTANCE.kvStat(jSONObject.optInt("logid", 0), jSONObject.optString("msg", ""));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void request(String str) {
        m2.j("MicroMsg.Box.BoxWebViewJSApi", "request %s", str);
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.f337600a.L().a(jSONObject.optString("requestId", ""), jSONObject.optString("data", ""));
        } catch (Exception unused) {
        }
    }

    @JavascriptInterface
    public void webviewUIReady() {
        m2.j("MicroMsg.Box.BoxWebViewJSApi", "webviewUIReady", null);
        ((t0) t0.f344539d).B(new d(this));
    }
}
