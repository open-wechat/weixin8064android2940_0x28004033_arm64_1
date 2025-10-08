package qv2;

import android.webkit.JavascriptInterface;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f340487a;

    public m(String str) {
        this.f340487a = str;
    }

    @JavascriptInterface
    public void postMessage(String str) {
        if (str == null) {
            return;
        }
        try {
            r rVar = new r(this.f340487a, new JSONObject(str).optJSONObject("params"));
            if (j.d() != null) {
                j.d().c(rVar);
            }
        } catch (JSONException unused) {
        }
    }
}
