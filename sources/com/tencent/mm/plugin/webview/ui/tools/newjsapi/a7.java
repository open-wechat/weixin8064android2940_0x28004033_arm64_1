package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

/* loaded from: classes.dex */
public final class a7 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final a7 f175868d = new a7();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        String string;
        String string2;
        String string3;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderTemplateSetView", "openFinderTemplateSetView", null);
        JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData = new JsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData();
        Object obj = msg.f247333a.get("templateTopicId");
        String str = "0";
        if (obj == null || (string = obj.toString()) == null) {
            string = "0";
        }
        jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData.f175834d = ah0.v.Y(string);
        Object obj2 = msg.f247333a.get("finderEntryScene");
        if (obj2 == null || (string2 = obj2.toString()) == null) {
            string2 = "0";
        }
        jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData.f175836f = com.tencent.mm.sdk.platformtools.x8.O(string2, 0);
        Object obj3 = msg.f247333a.get("templateEnterScene");
        if (obj3 != null && (string3 = obj3.toString()) != null) {
            str = string3;
        }
        int iO = com.tencent.mm.sdk.platformtools.x8.O(str, 0);
        jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData.f175835e = iO;
        if (iO != 0) {
            com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, jsApiOpenFinderTemplateSetView$OpenFinderTemplateTaskData, x6.class, new z6(env, msg));
            return true;
        }
        env.f247399d.c(msg.f247558c, msg.f247564i + ":no templateEnterScene", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return com.tencent.mm.plugin.appbrand.jsapi.storage.l.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "openFinderTemplateSetView";
    }
}
