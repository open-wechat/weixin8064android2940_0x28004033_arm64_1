package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import com.tencent.mm.ui.MMFragmentActivity;

/* loaded from: classes4.dex */
public final class v0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final v0 f175341d = new v0();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("miniProgramAppId");
        String string = obj != null ? obj.toString() : null;
        boolean z16 = string == null || string.length() == 0;
        gj4.g gVar = env.f247399d;
        if (z16) {
            gVar.c(msg.f247558c, "reportMiniProgramPageData:fail invalid appId", null);
        } else {
            e65.q qVarT1 = ((com.tencent.mm.plugin.appbrand.service.q4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.q4.class)).T1(string);
            gj4.m mVar = gVar instanceof gj4.m ? (gj4.m) gVar : null;
            Object objR = mVar != null ? mVar.r() : null;
            MMFragmentActivity mMFragmentActivity = objR instanceof MMFragmentActivity ? (MMFragmentActivity) objR : null;
            if (mMFragmentActivity != null) {
                qVarT1.m(mMFragmentActivity);
            }
            ((e65.q) qVarT1.b(new t0(env, msg))).p(new u0(env, msg));
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return j61.d2.CTRL_INDEX;
    }

    @Override // gj4.q2
    public String c() {
        return "reportMiniProgramPageData";
    }
}
