package vi4;

import android.net.Uri;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.l1;
import com.tencent.mm.plugin.appbrand.jsapi.zb;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashSet;
import vj.l9;

@cv4.b
/* loaded from: classes.dex */
public class v0 extends bv4.w implements l9 {

    /* renamed from: d, reason: collision with root package name */
    public static final HashSet f382909d;

    static {
        HashSet hashSet = new HashSet();
        f382909d = hashSet;
        hashSet.add("preVerifyJSAPI");
        hashSet.add("openUrlWithExtraWebview");
        hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.g0.NAME);
        hashSet.add("launchApplication");
        hashSet.add("getBrandWCPayRequest");
        hashSet.add("geoLocation");
        hashSet.add(Scopes.PROFILE);
        hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.m0.NAME);
        hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.h1.NAME);
        hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.NAME);
        hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.v.NAME);
        hashSet.add(zb.NAME);
        hashSet.add(l1.NAME);
        hashSet.add(com.tencent.mm.plugin.appbrand.jsapi.appdownload.x.NAME);
        hashSet.add("addContact");
        hashSet.add("quicklyAddBrandContact");
        hashSet.add("requestBindPhoneNumber");
        hashSet.add("openWeApp");
        hashSet.add("checkJsApi");
        hashSet.add(x61.z.NAME);
        hashSet.add("launchAppByScheme");
        hashSet.add("jumpToBizProfile");
        hashSet.add("openCustomerServiceChat");
        hashSet.add("showOpenIMContactProfile");
    }

    public String aa(String str) {
        if (x8.K0(str)) {
            return null;
        }
        String strA = w9.a(R.string.fy9);
        Uri uri = Uri.parse(str);
        if (uri == null || !x8.D0(uri.getHost(), strA)) {
            return null;
        }
        String queryParameter = uri.getQueryParameter("__biz");
        if (queryParameter == null) {
            queryParameter = "";
        }
        String queryParameter2 = uri.getQueryParameter("mid");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        String queryParameter3 = uri.getQueryParameter("idx");
        String str2 = queryParameter3 != null ? queryParameter3 : "";
        if (queryParameter.length() <= 0 || queryParameter2.length() <= 0 || str2.length() <= 0) {
            return null;
        }
        return x8.z1("id://local/i.html?__biz=%s&mid=%s&idx=%s", queryParameter, queryParameter2, str2);
    }
}
