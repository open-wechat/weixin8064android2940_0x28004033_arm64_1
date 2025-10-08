package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class fa extends jj4.a implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public static final fa f175974d = new fa();

    /* renamed from: e, reason: collision with root package name */
    public static gj4.j f175975e;

    /* renamed from: f, reason: collision with root package name */
    public static gj4.y2 f175976f;

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiRequestVertifyPwd", "JsApiRequestVerifyPwd", null);
        f175975e = env;
        f175976f = msg;
        Context context = env.f247396a;
        if (context instanceof MMActivity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).mmSetOnActivityResultCallback(this);
        }
        Intent intent = new Intent();
        intent.setClassName(env.f247396a, "com.tencent.mm.plugin.account.ui.VerifyPwdUI");
        intent.putExtra("key_scenen", 0);
        Context context2 = env.f247396a;
        if (!(context2 instanceof MMActivity)) {
            return true;
        }
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) context2).startActivityForResult(intent, 208);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 398;
    }

    @Override // gj4.q2
    public String c() {
        return "verifiyWXPassword";
    }

    public final void e(gj4.j jVar, gj4.y2 y2Var, int i16, Map map) {
        if (jVar == null || y2Var == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("err_code", Integer.valueOf(i16));
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        String str = i16 == 0 ? "ok" : "unknown error";
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ':' + str, linkedHashMap);
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i17 != -1 || intent == null || i16 != 208) {
            e(f175975e, f175976f, -1, null);
            return;
        }
        String stringExtra = intent.getStringExtra("key_ticket");
        HashMap map = new HashMap();
        if (stringExtra == null) {
            stringExtra = "";
        }
        map.put("ticket", stringExtra);
        map.put("sucessful", "true");
        e(f175975e, f175976f, 0, map);
    }
}
