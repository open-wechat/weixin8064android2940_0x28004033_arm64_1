package bn3;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wk5.n0;

/* loaded from: classes.dex */
public final class g extends cn3.c {

    /* renamed from: e */
    public static final g f17130e = new g();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("phoneNum");
        if (str == null) {
            str = "";
        }
        String string = n0.q0(str).toString();
        m2.j("MicroMsg.JsApiOpenDialPad", "ScanJsApi-Call doOpenDialPad phoneNum: " + string, null);
        boolean z16 = false;
        boolean z17 = string == null || n0.K(string);
        gj4.g gVar = env.f247399d;
        if (z17) {
            m2.e("MicroMsg.JsApiOpenDialPad", "ScanJsApi-Call doOpenDialPad param is empty", null);
            HashMap map = new HashMap();
            map.put("ret", "1");
            gVar.c(msg.f247558c, msg.f247564i + ":param invalid", map);
        } else {
            Intent intent = new Intent("android.intent.action.DIAL");
            intent.setFlags(268435456);
            intent.setData(Uri.parse("tel:" + string));
            try {
                Context context = env.f247396a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/scanner/box/jsapi/JsApiOpenDialPad", "doOpenDialPad", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/scanner/box/jsapi/JsApiOpenDialPad", "doOpenDialPad", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                z16 = true;
            } catch (Exception e16) {
                m2.n("MicroMsg.JsApiOpenDialPad", e16, "", new Object[0]);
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
        return "openDialPad";
    }
}
