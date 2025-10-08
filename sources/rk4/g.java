package rk4;

import android.os.Looper;
import android.webkit.URLUtil;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.repairer.config.webview.RepairerConfigThirdPartyDisclaimer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a */
    public boolean f346804a;

    /* renamed from: b */
    public JSONObject f346805b;

    /* renamed from: d */
    public boolean f346807d;

    /* renamed from: f */
    public Runnable f346809f;

    /* renamed from: c */
    public final Set f346806c = new HashSet();

    /* renamed from: e */
    public final Map f346808e = new HashMap();

    /* renamed from: g */
    public final q3 f346810g = new q3(Looper.getMainLooper());

    public final boolean a() {
        JSONObject jSONObject;
        if (qy1.d.g().c(new RepairerConfigThirdPartyDisclaimer()) != 1 || (jSONObject = this.f346805b) == null) {
            return false;
        }
        return jSONObject != null ? jSONObject.optBoolean("EnableWebHostShow", false) : false;
    }

    public final void b(WxUdrResource wxUdrResource) {
        if (wxUdrResource == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(w6.N(new r6(z7.a(wxUdrResource.getPath())).o()));
            this.f346805b = jSONObject;
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("WeiXinHostList");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                for (int i16 = 0; i16 < length; i16++) {
                    String strOptString = jSONArrayOptJSONArray.optString(i16);
                    if (strOptString != null) {
                        ((HashSet) this.f346806c).add(strOptString);
                    }
                }
            }
        } catch (IOException e16) {
            m2.e("WebViewThirdPartyDisclaimHelper", "read file error", e16);
        } catch (JSONException e17) {
            m2.e("WebViewThirdPartyDisclaimHelper", "read file error", e17);
        }
    }

    public final void c(WebViewUI webViewUI, String str, String rawUrl, String str2) {
        o.g(webViewUI, "webViewUI");
        o.g(rawUrl, "rawUrl");
        if (URLUtil.isHttpsUrl(str) || URLUtil.isHttpUrl(str)) {
            WeakReference weakReference = new WeakReference(webViewUI);
            Runnable runnable = this.f346809f;
            q3 q3Var = this.f346810g;
            if (runnable != null) {
                q3Var.removeCallbacks(runnable);
            }
            f fVar = new f(weakReference, str, this, str2, rawUrl);
            this.f346809f = fVar;
            q3Var.postDelayed(fVar, 2000L);
        }
    }
}
