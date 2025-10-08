package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.wxmm.v2helper;

/* loaded from: classes.dex */
public final class o0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final o0 f175189d = new o0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("productId");
        String str = obj instanceof String ? (String) obj : null;
        boolean z16 = str == null || str.length() == 0;
        gj4.g gVar = env.f247399d;
        if (z16) {
            gVar.c(msg.f247558c, "invokeMiniProgramAPI:fail empty productId", null);
        } else {
            vj.c0 c0Var = new vj.c0(str);
            c0Var.f383170a = 12;
            c0Var.f383223f = 12;
            com.tencent.mm.feature.emoji.api.p6 p6Var = (com.tencent.mm.feature.emoji.api.p6) bv4.n0.c(com.tencent.mm.feature.emoji.api.p6.class);
            if (p6Var == null) {
                gVar.c(msg.f247558c, "invokeMiniProgramAPI:fail internal error", null);
                return true;
            }
            ((com.tencent.mm.feature.emoji.t3) p6Var).aa(env.f247396a, c0Var);
            gVar.c(msg.f247558c, "openStoreEmoticonDetailPage:ok", null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return v2helper.EMethodOutputVolumeScaleEnable;
    }

    @Override // gj4.q2
    public String c() {
        return "openStoreEmoticonDetailPage";
    }
}
