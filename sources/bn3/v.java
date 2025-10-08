package bn3;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import tw4.e1;
import wk5.n0;

/* loaded from: classes.dex */
public final class v extends cn3.c {

    /* renamed from: e */
    public static final v f17150e = new v();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) {
        String message;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("emailAddr");
        if (str == null) {
            str = "";
        }
        String string = n0.q0(str).toString();
        m2.j("MicroMsg.JsApiStartSendMail", "ScanJsApi-Call doStartSendMail emailAddr: " + string, null);
        boolean z16 = string == null || n0.K(string);
        gj4.g gVar = env.f247399d;
        if (z16) {
            m2.e("MicroMsg.JsApiStartSendMail", "ScanJsApi-Call doStartSendMail param is empty", null);
            HashMap map = new HashMap();
            map.put("ret", "1");
            gVar.c(msg.f247558c, msg.f247564i + ":param invalid", map);
            return true;
        }
        List listB0 = n0.b0(string, new String[]{";"}, false, 0, 6, null);
        if (listB0.isEmpty()) {
            m2.e("MicroMsg.JsApiStartSendMail", "ScanJsApi-Call doStartSendMail emailReceivers is empty", null);
            HashMap map2 = new HashMap();
            map2.put("ret", "1");
            gVar.c(msg.f247558c, msg.f247564i + ":param invalid", map2);
            return true;
        }
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            m2.j("MicroMsg.JsApiStartSendMail", "ScanJsApi-Call doStartSendMail emailReceiver:" + ((String) it.next()), null);
        }
        Intent intent = new Intent("android.intent.action.SENDTO");
        intent.setData(Uri.parse("mailto:"));
        intent.putExtra("android.intent.extra.EMAIL", (String[]) listB0.toArray(new String[0]));
        HashMap map3 = new HashMap();
        try {
            Context context = env.f247396a;
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/scanner/box/jsapi/JsApiStartSendMail", "doStartSendMail", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/scanner/box/jsapi/JsApiStartSendMail", "doStartSendMail", "(Lcom/tencent/mm/plugin/webview/jsapi/JsApiEnv;Lcom/tencent/mm/plugin/webview/jsapi/MsgWrapper;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            message = "ok";
            map3.put("ret", "0");
        } catch (ActivityNotFoundException e16) {
            m2.n("MicroMsg.JsApiStartSendMail", e16, "", new Object[0]);
            e1.m(env.f247396a, R.string.i_n, R.string.yv, u.f17149d);
            map3.put("ret", "1");
            message = "no email app";
        } catch (Exception e17) {
            m2.n("MicroMsg.JsApiStartSendMail", e17, "", new Object[0]);
            message = e17.getMessage();
            if (message == null) {
                message = "fail";
            }
            map3.put("ret", "1");
        }
        gVar.c(msg.f247558c, msg.f247564i + ':' + message, map3);
        return true;
    }

    @Override // gj4.q2
    public String c() {
        return "startSendMail";
    }
}
