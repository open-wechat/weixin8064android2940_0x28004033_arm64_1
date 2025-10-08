package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class i0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final i0 f175063d = new i0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetRedPacketDone", "do get red packet done: " + msg.f247333a, null);
        boolean zB = kotlin.jvm.internal.o.b(msg.f247333a.get("shouldShowRedDot"), "1");
        boolean zB2 = kotlin.jvm.internal.o.b(msg.f247333a.get("isNeedRefresh"), "1");
        boolean zB3 = kotlin.jvm.internal.o.b(msg.f247333a.get("shouldOpenSelectSkinPage"), "1");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiGetRedPacketDone", "isNeedRefresh: " + msg.f247333a.get("isNeedRefresh") + ", shouldShowRedDot: " + msg.f247333a.get("shouldShowRedDot") + ", shouldOpenSelectSkinPage: " + zB3 + ", packageId: " + msg.f247333a.get("packetId"), null);
        Bundle bundle = new Bundle();
        bundle.putBoolean("shouldShowRedDot", zB);
        bundle.putBoolean("isNeedRefresh", zB2);
        String str = z9.f182649a;
        com.tencent.mm.ipcinvoker.d0.f(str, bundle, g0.class);
        if (!zB3) {
            com.tencent.mm.ipcinvoker.d0.f(str, bundle, f0.class);
            env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
            return true;
        }
        Intent intent = new Intent();
        Object obj = msg.f247333a.get("packetId");
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type kotlin.String");
        intent.putExtra("packetId", (String) obj);
        Context context = env.f247396a;
        if (context instanceof MMActivity) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).mmSetOnActivityResultCallback(new h0(env, msg));
        }
        oq4.l.n(env.f247396a, "luckymoney", ".ui.LuckyMoneyPickEnvelopeUI", intent, 207);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 365;
    }

    @Override // gj4.q2
    public String c() {
        return "getRedPacketDone";
    }
}
