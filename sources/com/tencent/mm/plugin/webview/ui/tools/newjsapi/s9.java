package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import android.content.Intent;
import com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI;
import com.tencent.mm.R;
import com.tencent.mm.ext.ui.SwipeBackActivity;
import com.tencent.mm.ui.MMActivity;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class s9 extends jj4.a implements com.tencent.mm.ui.v9 {

    /* renamed from: d, reason: collision with root package name */
    public static final s9 f176389d = new s9();

    /* renamed from: e, reason: collision with root package name */
    public static gj4.j f176390e;

    /* renamed from: f, reason: collision with root package name */
    public static gj4.y2 f176391f;

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        if (((HashMap) msg.f247333a).isEmpty()) {
            env.f247399d.c(msg.f247558c, "quickSendRedPacket:fail missing arguments", null);
        }
        f176390e = env;
        f176391f = msg;
        String str = (String) ((HashMap) msg.f247333a).get("materialId");
        String str2 = (String) ((HashMap) msg.f247333a).get("sessionId");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQuickSendRedPacket", "[handleMsg] JsApiQuickSendRedPacket start Content: " + env.f247396a, null);
        Context context = env.f247396a;
        boolean z16 = context instanceof MMActivity;
        com.tencent.mm.plugin.webview.model.v3 v3Var = com.tencent.mm.plugin.webview.model.c4.f172774g;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQuickSendRedPacket", "[handleMsg] normal activity: " + str + " \u3001" + str2, null);
            v3Var.a(vk4.a0.f383974i);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27809, 1, str, str, "", str2, Long.valueOf(System.currentTimeMillis()), 10);
            Context context2 = env.f247396a;
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) context2;
            mMActivity.mmSetOnActivityResultCallback(this);
            d90.e1 e1Var = (d90.e1) bv4.n0.c(d90.e1.class);
            String string = env.f247396a.getString(R.string.gkc);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            Intent intentMa = ((c90.r0) e1Var).ma(mMActivity, string);
            intentMa.putExtra("KQuickSendRedPacketSessionId", str2);
            intentMa.putExtra("KQuickSendRedPacketMaterialId", str);
            intentMa.putExtra("key_from", 4);
            ((com.tencent.mm.feature.wxpay.j) ((gc0.n) bv4.n0.c(gc0.n.class))).getClass();
            ((com.tencent.mm.plugin.wxpay.g) ((qm4.f) bv4.n0.c(qm4.f.class))).getClass();
            d05.j0.a(intentMa, h13.e.class);
            d05.j0.a(intentMa, h13.b.class);
            mMActivity.startActivityForResult(intentMa, 215);
        } else if ((context instanceof SwipeBackActivity) && (context instanceof i40.z)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQuickSendRedPacket", "[handleMsg] liteapp: " + str + " \u3001" + str2, null);
            v3Var.a(vk4.a0.f383974i);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27809, 1, str, str, "", str2, Long.valueOf(System.currentTimeMillis()), 10);
            Object obj = env.f247396a;
            kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.feature.lite.api.ILiteAppFeatureService.ISetOnActivityResult");
            ((i40.z) obj).U2(q9.f176349a);
            Context context3 = env.f247396a;
            kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type com.tencent.mm.ext.ui.SwipeBackActivity");
            SwipeBackActivity swipeBackActivity = (SwipeBackActivity) context3;
            d90.e1 e1Var2 = (d90.e1) bv4.n0.c(d90.e1.class);
            String string2 = env.f247396a.getString(R.string.gkc);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            Intent intentMa2 = ((c90.r0) e1Var2).ma(swipeBackActivity, string2);
            intentMa2.putExtra("KQuickSendRedPacketSessionId", str2);
            intentMa2.putExtra("KQuickSendRedPacketMaterialId", str);
            intentMa2.putExtra("key_from", 4);
            ((pb0.d3) ((qb0.c0) bv4.n0.c(qb0.c0.class))).getClass();
            if (((qm4.f) bv4.n0.c(qm4.f.class)) != null) {
                d05.j0.a(intentMa2, h13.e.class);
                d05.j0.a(intentMa2, h13.b.class);
            }
            swipeBackActivity.startActivityForResult(intentMa2, 215);
        } else if ((context instanceof WxaLiteAppTransparentBaseUI) && (context instanceof i40.z)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQuickSendRedPacket", "[handleMsg] WxaLiteAppTransparentBaseUI: " + str + " \u3001" + str2, null);
            v3Var.a(vk4.a0.f383974i);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(27809, 1, str, str, "", str2, Long.valueOf(System.currentTimeMillis()), 10);
            Object obj2 = env.f247396a;
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type com.tencent.mm.feature.lite.api.ILiteAppFeatureService.ISetOnActivityResult");
            ((i40.z) obj2).U2(r9.f176368a);
            Context context4 = env.f247396a;
            kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type com.tencent.liteapp.ui.WxaLiteAppTransparentBaseUI");
            WxaLiteAppTransparentBaseUI wxaLiteAppTransparentBaseUI = (WxaLiteAppTransparentBaseUI) context4;
            d90.e1 e1Var3 = (d90.e1) bv4.n0.c(d90.e1.class);
            String string3 = env.f247396a.getString(R.string.gkc);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            Intent intentMa3 = ((c90.r0) e1Var3).ma(wxaLiteAppTransparentBaseUI, string3);
            intentMa3.putExtra("KQuickSendRedPacketSessionId", str2);
            intentMa3.putExtra("KQuickSendRedPacketMaterialId", str);
            intentMa3.putExtra("key_from", 4);
            ((pb0.d3) ((qb0.c0) bv4.n0.c(qb0.c0.class))).getClass();
            if (((qm4.f) bv4.n0.c(qm4.f.class)) != null) {
                d05.j0.a(intentMa3, h13.e.class);
                d05.j0.a(intentMa3, h13.b.class);
            }
            wxaLiteAppTransparentBaseUI.startActivityForResult(intentMa3, 215);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.j0.NAME;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        StringBuilder sb6 = new StringBuilder("[mmOnActivityResult] requestCode: ");
        sb6.append(i16);
        sb6.append(", resultCode: ");
        sb6.append(i17);
        sb6.append(", data: ");
        sb6.append(intent == null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQuickSendRedPacket", sb6.toString(), null);
        if (i16 != 215 || i17 != -1 || intent == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQuickSendRedPacket", "[mmOnActivityResult] unknow case", null);
            return;
        }
        String stringExtra = intent.getStringExtra("KEY_FINISH_ACTIVITY_REASON");
        if (kotlin.jvm.internal.o.b(stringExtra, "KEY_FINISH_ACTIVITY_FOR_BACK_PRESSED")) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQuickSendRedPacket", "[mmOnActivityResult] cancel", null);
            gj4.j jVar = f176390e;
            if (jVar != null) {
                gj4.y2 y2Var = f176391f;
                jVar.f247399d.c(y2Var != null ? y2Var.f247558c : null, "quickSendRedPacket:selectSessionCancel ", null);
                return;
            }
            return;
        }
        if (!kotlin.jvm.internal.o.b(stringExtra, "KEY_FINISH_ACTIVITY_FOR_PAY_SUCCESS")) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiQuickSendRedPacket", "[mmOnActivityResult] unknow error", null);
            gj4.j jVar2 = f176390e;
            if (jVar2 != null) {
                gj4.y2 y2Var2 = f176391f;
                jVar2.f247399d.c(y2Var2 != null ? y2Var2.f247558c : null, "quickSendRedPacket:unknown ", null);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiQuickSendRedPacket", "[mmOnActivityResult] pay success", null);
        gj4.j jVar3 = f176390e;
        if (jVar3 != null) {
            gj4.y2 y2Var3 = f176391f;
            jVar3.f247399d.c(y2Var3 != null ? y2Var3.f247558c : null, "quickSendRedPacket:ok", null);
            com.tencent.mm.plugin.webview.model.c4.f172774g.a(vk4.a0.f383975m);
        }
    }
}
