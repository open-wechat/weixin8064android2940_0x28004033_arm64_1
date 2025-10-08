package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.tavkit.component.TAVPlayer;

/* loaded from: classes.dex */
public final class pc extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final pc f176329d = new pc();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Object obj = msg.f247333a.get("mask");
        int iD1 = com.tencent.mm.sdk.platformtools.x8.D1(obj instanceof String ? (String) obj : null, 0);
        Object obj2 = msg.f247333a.get("business");
        String str = obj2 instanceof String ? (String) obj2 : null;
        gj4.g gVar = env.f247399d;
        if (str == null) {
            gVar.c(msg.f247558c, "SimAuth:fail key[business] is null", null);
            return true;
        }
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        if (iD1 == 1) {
            h0Var.f292782d = dr.l0.f215647d;
        } else {
            if (iD1 != 2) {
                gVar.c(msg.f247558c, "SimAuth:fail key[mask] must be mask(1) or pure(2)", null);
                return true;
            }
            h0Var.f292782d = dr.l0.f215648e;
        }
        kotlinx.coroutines.l.d(us4.m.f375432a, kotlinx.coroutines.p1.f293214a, null, new oc(env, h0Var, str, msg, null), 2, null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return TAVPlayer.VIDEO_PLAYER_WIDTH;
    }

    @Override // gj4.q2
    public String c() {
        return "SimAuth";
    }
}
