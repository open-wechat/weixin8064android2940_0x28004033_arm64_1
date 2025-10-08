package jh4;

import android.webkit.JavascriptInterface;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.h0;
import org.json.JSONException;
import org.json.JSONObject;
import rd5.t0;
import vn.w0;

/* loaded from: classes6.dex */
public final class v extends a {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w context) {
        super("wxPrefetcherClient", context);
        kotlin.jvm.internal.o.g(context, "context");
    }

    @JavascriptInterface
    public final String getId() {
        return ((w) this.f280076b).getId();
    }

    @JavascriptInterface
    public final int getUserHash() {
        return Math.abs((rg0.m.i() + '-' + w0.g(true)).hashCode() % 10000);
    }

    @JavascriptInterface
    public final void request(String requestUrl, String str, String str2, String str3, String callback) {
        kotlin.jvm.internal.o.g(requestUrl, "requestUrl");
        kotlin.jvm.internal.o.g(callback, "callback");
        h0 h0Var = new h0();
        if (str == null) {
            str = "GET";
        }
        h0Var.f292782d = str;
        HashMap map = new HashMap();
        try {
            if (!x8.K0(str2)) {
                JSONObject jSONObject = new JSONObject(str2);
                Iterator<String> itKeys = jSONObject.keys();
                kotlin.jvm.internal.o.f(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    kotlin.jvm.internal.o.e(next, "null cannot be cast to non-null type kotlin.String");
                    String str4 = next;
                    String strOptString = jSONObject.optString(str4);
                    kotlin.jvm.internal.o.d(strOptString);
                    map.put(str4, strOptString);
                }
            }
        } catch (JSONException e16) {
            m2.o(this.f280077c, "", e16);
        }
        ((t0) t0.f344539d).h(new u(h0Var, requestUrl, map, str3, this, callback), "WxPrefetcherRequest");
    }

    @JavascriptInterface
    public final void setMinBizPkgVersion(int i16) {
        ((w) this.f280076b).m(i16);
    }
}
