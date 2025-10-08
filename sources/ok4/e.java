package ok4;

import com.tencent.mm.plugin.brandservice.api.TransferRequestInfo;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.core.r1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import gj4.j;
import gj4.y2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import kotlin.jvm.internal.o;
import oh5.n;
import org.json.JSONObject;
import rg0.j1;
import sj1.j0;
import sj1.y;
import vk1.m;
import wk5.i0;
import wq4.km3;
import wq4.us3;

/* loaded from: classes6.dex */
public abstract class e extends jj4.a {
    @Override // gj4.q2
    public boolean a(j env, y2 msg) {
        String url;
        o.g(env, "env");
        o.g(msg, "msg");
        try {
            if (r1.f171936a.a()) {
                co.a.makeText(env.f247396a, c() + " called", 0).show();
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.JsApiTransferRequestBase", e16, "showToast exception", new Object[0]);
        }
        TransferRequestInfo transferRequestInfo = new TransferRequestInfo();
        transferRequestInfo.f88494d = e();
        Object obj = msg.f247333a.get("scope");
        String str = obj instanceof String ? (String) obj : null;
        if (str == null) {
            str = "";
        }
        transferRequestInfo.f88496f = str;
        yb0.m2 m2VarA = env.a();
        if (m2VarA == null || (url = ((q0) m2VarA).a0()) == null) {
            MMWebView mMWebView = env.f247400e;
            url = mMWebView != null ? mMWebView.getUrl() : null;
            if (url == null) {
                url = "";
            }
        }
        j0 j0Var = j0.f356786a;
        if (url.length() == 0) {
            url = "";
        } else if (i0.w(url, "file", false)) {
            Iterator it = ((HashMap) ((n) j0.f356787b).getValue()).entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                if (i0.w(url, (String) entry.getKey(), false)) {
                    String str2 = (String) entry.getValue();
                    m2.j("TransferRequestUrlInterceptor", "transferRequest interceptUrl url: %s, result: %s", url, str2);
                    url = str2;
                    break;
                }
            }
        }
        transferRequestInfo.f88495e = url;
        us3 us3Var = new us3();
        Object obj2 = msg.f247333a.get("reqUrl");
        String str3 = obj2 instanceof String ? (String) obj2 : null;
        if (str3 == null) {
            str3 = "";
        }
        us3Var.f411925d = str3;
        Object obj3 = msg.f247333a.get("reqBody");
        String str4 = obj3 instanceof String ? (String) obj3 : null;
        if (str4 == null) {
            str4 = "";
        }
        us3Var.f411926e = str4;
        Object obj4 = msg.f247333a.get("cgiCmdId");
        us3Var.f411927f = x8.D1(obj4 instanceof String ? (String) obj4 : null, 0);
        Object obj5 = msg.f247333a.get(oa.b.METHOD);
        us3Var.f411929h = x8.D1(obj5 instanceof String ? (String) obj5 : null, 0);
        transferRequestInfo.f88498h = us3Var;
        transferRequestInfo.f88499i = Boolean.parseBoolean((String) msg.f247333a.get("is_security_check"));
        y yVar = (y) j1.s(y.class);
        Object obj6 = msg.f247333a.get("debug_env");
        String str5 = obj6 instanceof String ? (String) obj6 : null;
        if (str5 == null) {
            str5 = "";
        }
        String strB = ((m) yVar).b(str5);
        if (strB == null) {
            strB = "";
        }
        transferRequestInfo.f88505r = strB;
        try {
            Object obj7 = msg.f247333a.get("header");
            String str6 = obj7 instanceof String ? (String) obj7 : null;
            if (str6 == null) {
                str6 = "";
            }
            if (str6.length() > 0) {
                JSONObject jSONObject = new JSONObject(str6);
                Iterator<String> itKeys = jSONObject.keys();
                o.f(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next);
                    if (strOptString == null) {
                        strOptString = "";
                    }
                    LinkedList linkedList = transferRequestInfo.f88498h.f411928g;
                    km3 km3Var = new km3();
                    km3Var.f403255d = next;
                    km3Var.f403256e = strOptString;
                    linkedList.push(km3Var);
                }
            }
            Object obj8 = msg.f247333a.get("debug_cookies");
            String str7 = obj8 instanceof String ? (String) obj8 : null;
            if (str7 == null) {
                str7 = "";
            }
            if (str7.length() > 0) {
                transferRequestInfo.f88506s = new JSONObject(str7).optString("route_tag", "");
            }
        } catch (Exception e17) {
            m2.n("MicroMsg.JsApiTransferRequestBase", e17, "parseTransferRequestInfo exception", new Object[0]);
        }
        g0.INSTANCE.B(1454L, 183L, 1L);
        y yVar2 = (y) j1.s(y.class);
        String str8 = msg.f247558c;
        ((m) yVar2).c(transferRequestInfo, new d(str8 != null ? str8 : "", c(), new WeakReference(env.f247399d)));
        return true;
    }

    public abstract int e();
}
