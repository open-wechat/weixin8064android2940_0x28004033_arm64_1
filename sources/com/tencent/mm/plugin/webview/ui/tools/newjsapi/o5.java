package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import com.tencent.tmassistantsdk.openSDK.QQDownloader.AssistantStore;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class o5 extends jj4.a implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public static final o5 f176285d = new o5();

    /* renamed from: e, reason: collision with root package name */
    public static gj4.j f176286e;

    /* renamed from: f, reason: collision with root package name */
    public static gj4.y2 f176287f;

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        f176286e = env;
        f176287f = msg;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenCTID", "jsapi call, params:%s", msg.f247333a);
        Intent intent = new Intent();
        intent.setComponent(new ComponentName("cn.cyberIdentity.certification", "cn.wh.project.view.v.authorization.WAuthActivity"));
        intent.setFlags(8388608);
        Object obj = msg.f247333a.get("orgID");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        intent.putExtra("orgID", (String) obj);
        Object obj2 = msg.f247333a.get("appID");
        kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.String");
        intent.putExtra("appID", (String) obj2);
        Object obj3 = msg.f247333a.get("bizSeq");
        kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.String");
        intent.putExtra("bizSeq", (String) obj3);
        Object obj4 = msg.f247333a.get("type");
        kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type kotlin.String");
        intent.putExtra("type", (String) obj4);
        intent.putExtra(AssistantStore.DownloadInfos.DownloadInfoColumns.PACKAGENAME, com.tencent.mm.sdk.platformtools.a3.f181961b);
        Context context = env.f247396a;
        if (!(context instanceof MMActivity)) {
            return true;
        }
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context).mmSetOnActivityResultCallback(this);
        Context context2 = env.f247396a;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context2).startActivityForResult(intent, 212);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.v.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "openCTID";
    }

    public final void e(gj4.y2 y2Var, int i16, Map map) {
        gj4.g gVar;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenCTID", "callbackJsApi, msg:" + y2Var + ", errCode:" + i16 + "\uff0c retMap:" + map, null);
        if (f176286e == null || y2Var == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("err_code", Integer.valueOf(i16));
        if (map != null) {
            linkedHashMap.put("result", map);
        }
        String str = i16 == 0 ? "ok" : "unknown error";
        gj4.j jVar = f176286e;
        if (jVar != null && (gVar = jVar.f247399d) != null) {
            gVar.c(y2Var.f247558c, y2Var.f247564i + ':' + str, linkedHashMap);
        }
        f176286e = null;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 212) {
            return;
        }
        StringBuilder sb6 = new StringBuilder("JsApiOpenCTID onActivityResult requestCode: ");
        sb6.append(i16);
        sb6.append(", resultCode: ");
        sb6.append(i17);
        sb6.append(", data: ");
        sb6.append(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenCTID", sb6.toString(), null);
        if (i17 != -1 || intent == null) {
            e(f176287f, -1, null);
            return;
        }
        HashMap map = new HashMap();
        String stringExtra = intent.getStringExtra("resultCode");
        if (stringExtra == null) {
            stringExtra = "";
        }
        map.put("resultCode", stringExtra);
        String stringExtra2 = intent.getStringExtra("resultDesc");
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        map.put("resultDesc", stringExtra2);
        String stringExtra3 = intent.getStringExtra("idCardAuthData");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        map.put("idCardAuthData", stringExtra3);
        String stringExtra4 = intent.getStringExtra("certPwdData");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        map.put("certPwdData", stringExtra4);
        String stringExtra5 = intent.getStringExtra("resultData");
        map.put("resultData", stringExtra5 != null ? stringExtra5 : "");
        e(f176287f, 0, map);
    }
}
