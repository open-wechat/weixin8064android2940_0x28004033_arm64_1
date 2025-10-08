package com.tencent.mm.plugin.game.luggage.jsapi;

import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import dl.x20;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class d1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f131198d;

    /* renamed from: e */
    public final /* synthetic */ int f131199e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.plugin.webview.luggage.jsapi.q5 f131200f;

    /* renamed from: g */
    public final /* synthetic */ g1 f131201g;

    public d1(g1 g1Var, String str, int i16, com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var) {
        this.f131201g = g1Var;
        this.f131198d = str;
        this.f131199e = i16;
        this.f131200f = q5Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g1 g1Var = this.f131201g;
        String str = this.f131198d;
        int i16 = this.f131199e;
        com.tencent.mm.plugin.webview.luggage.jsapi.q5 q5Var = this.f131200f;
        JSONObject jSONObjectF = g1Var.f(str);
        if (i16 != 0) {
            if (i16 == 1) {
                q5Var.a(null, jSONObjectF);
                return;
            }
        } else if (jSONObjectF != null) {
            q5Var.a(null, jSONObjectF);
            return;
        }
        e1 e1Var = new e1(g1Var, str, q5Var);
        g1Var.f131234e = e1Var;
        com.tencent.mm.plugin.wepkg.event.h.f178116a.add(new WeakReference(e1Var));
        ((rd5.t0) rd5.t0.f344539d).k(new f1(g1Var, q5Var), 60000L, "MicroMsg.JsApiGetWepkgFileList");
        ArrayList arrayList = new ArrayList();
        arrayList.add(str);
        WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
        x20 x20Var = wepkgNotifyEvent.f52338g;
        x20Var.f214538a = 8;
        x20Var.f214544g = 0;
        x20Var.f214545h = arrayList;
        wepkgNotifyEvent.e();
    }
}
