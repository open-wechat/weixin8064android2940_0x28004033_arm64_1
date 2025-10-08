package c41;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class n {

    /* renamed from: a */
    public final com.tencent.mm.plugin.appbrand.jsapi.l f19507a;

    /* renamed from: b */
    public final int f19508b;

    /* renamed from: c */
    public View f19509c;

    public n(com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f19507a = lVar;
        this.f19508b = i16;
    }

    public void a(String str) throws JSONException {
        View view = this.f19509c;
        if (view != null && (view instanceof l)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                com.tencent.mm.plugin.appbrand.jsapi.webview.o oVar = (com.tencent.mm.plugin.appbrand.jsapi.webview.o) ((l) this.f19509c);
                oVar.getClass();
                try {
                    jSONObject.put("webviewId", oVar.hashCode());
                } catch (JSONException unused) {
                }
                str = jSONObject.toString();
            } catch (JSONException unused2) {
            }
        }
        this.f19507a.a(this.f19508b, str);
    }
}
