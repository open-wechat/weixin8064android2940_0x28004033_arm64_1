package nc0;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xwebutil.i0;
import com.tencent.mm.xwebutil.j0;
import com.tencent.mm.xwebutil.k0;
import com.tencent.mm.xwebutil.x0;
import com.tencent.xweb.WebView;
import com.tencent.xweb.f0;
import com.tencent.xweb.f1;
import com.tencent.xweb.g0;
import com.tencent.xweb.h0;
import com.tencent.xweb.k1;
import java.util.ArrayList;
import java.util.regex.Pattern;

@cv4.b
/* loaded from: classes6.dex */
public class y extends bv4.w implements oc0.t {
    public boolean aa(Context context) {
        int i16;
        try {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!vs4.c.a()) {
                m2.j("XWeb.MM.XWebDebugProxyUtil", "setProxyOverride, not debug or red or purple environment", null);
                return false;
            }
            boolean z16 = WebView.f204181q;
            f1 f1Var = f1.WV_KIND_PINUS;
            if (!z16) {
                m2.j("XWeb.MM.XWebDebugProxyUtil", "setProxyOverride, xweb core is not init", null);
                x0.b(f1Var, null);
            }
            k0.a();
            m2.j("XWeb.MM.XWebDebugProxyUtil", "setProxyOverride, ip: %s, port: %d", k0.f201471a, Integer.valueOf(k0.f201472b));
            String str2 = k0.f201471a;
            if (str2 != null && (i16 = k0.f201472b) != 0) {
                if (!(Pattern.compile("^((25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$").matcher(str2).matches() && (i16 >= 1 && i16 <= 65535))) {
                    m2.j("XWeb.MM.XWebDebugProxyUtil", "setProxyOverride, ip or port is invalid", null);
                    return false;
                }
                if (!WebView.f204181q) {
                    m2.j("XWeb.MM.XWebDebugProxyUtil", "setProxyOverride, xweb core is not init", null);
                    WebView.H0(context, f1Var, a3.q() ? "mm" : "tools", null);
                }
                if (!k1.a("PROXY_OVERRIDE")) {
                    m2.j("XWeb.MM.XWebDebugProxyUtil", "setProxyOverride, WebViewFeature.PROXY_OVERRIDE is not supported", null);
                    return false;
                }
                if (!WebView.f204181q) {
                    m2.j("XWeb.MM.XWebDebugProxyUtil", "setProxyOverride, xweb core is not init", null);
                    return false;
                }
                String str3 = "http://" + k0.f201471a + ":" + k0.f201472b;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                arrayList.add(new com.tencent.xweb.d0("*", str3));
                arrayList.add(new com.tencent.xweb.d0("*", "direct://"));
                com.tencent.xweb.e0 e0Var = new com.tencent.xweb.e0(arrayList, arrayList2, false);
                if (!k1.a("PROXY_OVERRIDE")) {
                    throw new UnsupportedOperationException("Proxy override not supported");
                }
                (WebView.J0() ? g0.f204272a : WebView.K0() ? h0.f204277a : f0.f204262a).a(e0Var, new i0(), new j0());
                return true;
            }
            m2.j("XWeb.MM.XWebDebugProxyUtil", "setProxyOverride, ip or port is null", null);
            return false;
        } catch (Exception e16) {
            m2.e("XWeb.MM.XWebDebugProxyUtil", "setDebugProxyOverride, exception", e16);
            return false;
        }
    }
}
