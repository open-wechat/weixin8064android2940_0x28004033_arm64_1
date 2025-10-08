package bn3;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gj4.y2;
import java.util.HashMap;
import wk5.n0;

/* loaded from: classes.dex */
public final class k extends cn3.c {

    /* renamed from: e */
    public static final k f17134e = new k();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        boolean z16;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("open_url");
        if (str == null) {
            str = "";
        }
        String str2 = (String) msg.f247333a.get("a8keyScene");
        if (str2 == null) {
            str2 = "";
        }
        int iY1 = x8.y1(str2);
        m2.j("MicroMsg.JsApiOpenWebView", "ScanJsApi-Call doOpenWebView open_url: " + str + "  a8keyScene:" + iY1, null);
        boolean zK = n0.K(str);
        gj4.g gVar = env.f247399d;
        if (zK) {
            m2.e("MicroMsg.JsApiOpenWebView", "ScanJsApi-Call doOpenWebView param is empty", null);
            HashMap map = new HashMap();
            map.put("ret", "1");
            gVar.c(msg.f247558c, msg.f247564i + ":param invalid", map);
        } else {
            try {
                Intent intent = new Intent();
                intent.putExtra("rawUrl", str);
                if (iY1 > 0) {
                    intent.putExtra("geta8key_scene", iY1);
                }
                intent.putExtra("key_enable_teen_mode_check", true);
                intent.putExtra("key_enable_fts_quick", true);
                oq4.l.j(env.f247396a, "webview", ".ui.tools.WebViewUI", intent, null);
                z16 = true;
            } catch (Exception e16) {
                z16 = false;
                m2.n("MicroMsg.JsApiOpenWebView", e16, "", new Object[0]);
            }
            if (z16) {
                HashMap map2 = new HashMap();
                map2.put("ret", "0");
                gVar.c(msg.f247558c, msg.f247564i + ":ok", map2);
            } else {
                HashMap map3 = new HashMap();
                map3.put("ret", "1");
                gVar.c(msg.f247558c, msg.f247564i + ":fail", map3);
            }
        }
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return "openWebView";
    }
}
