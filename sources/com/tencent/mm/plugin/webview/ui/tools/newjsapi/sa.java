package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes.dex */
public final class sa extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final sa f176392d = new sa();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        String str = (String) msg.f247333a.get("subTitle");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSetPageSubTitle", "handleMsg subTitle: " + str + " context valid: " + (env.f247396a instanceof MMActivity), null);
        Context context = env.f247396a;
        boolean z16 = context instanceof MMActivity;
        gj4.g gVar = env.f247399d;
        if (z16) {
            if (str == null || wk5.n0.K(str)) {
                ((MMActivity) context).setMMSubTitle((String) null);
            } else {
                ((MMActivity) context).setMMSubTitle(str);
            }
            gVar.c(msg.f247558c, msg.f247564i + ":ok", null);
        } else {
            gVar.c(msg.f247558c, msg.f247564i + ":failed", null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return q51.o.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "setPageSubTitle";
    }
}
