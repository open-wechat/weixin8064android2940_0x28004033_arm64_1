package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class p0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final p0 f176302d = new p0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("md5");
        String str = obj instanceof String ? (String) obj : null;
        Object obj2 = msg.f247333a.get("opType");
        Object obj3 = msg.f247333a.get("emojiInfoBuf");
        String str2 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = msg.f247333a.get("emotionScene");
        Integer num = obj4 instanceof Integer ? (Integer) obj4 : null;
        if (num == null) {
            num = 9;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiEmoticonSingleOperation", "handleMsg: md5:" + str + ", opType:" + obj2 + ", emojiInfoBuf:" + str2, null);
        gj4.g gVar = env.f247399d;
        if (str == null) {
            gVar.c(msg.f247558c, msg.f247564i + ":fail_missing arguments", null);
            return true;
        }
        com.tencent.mm.feature.emoji.api.o6 o6Var = (com.tencent.mm.feature.emoji.api.o6) bv4.n0.c(com.tencent.mm.feature.emoji.api.o6.class);
        if (kotlin.jvm.internal.o.b(obj2, "1")) {
            ((com.tencent.mm.feature.emoji.r3) o6Var).aa(env.f247396a, str, str2, num.intValue(), false);
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        } else {
            gVar.c(msg.f247558c, msg.f247564i + ":fail_missing arguments", null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 528;
    }

    @Override // gj4.q2
    public String c() {
        return "emoticonSingleOperation";
    }
}
