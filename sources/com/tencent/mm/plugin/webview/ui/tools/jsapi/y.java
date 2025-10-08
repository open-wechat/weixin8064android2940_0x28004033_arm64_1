package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Intent;
import com.tencent.mm.sdk.event.IListener;

/* loaded from: classes.dex */
public final class y extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final y f175422d = new y();

    /* renamed from: e, reason: collision with root package name */
    public static IListener f175423e;

    public static final void e(y yVar, gj4.j jVar, gj4.y2 y2Var, int i16, int i17, Intent intent) {
        yVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChoosePassport", "request to open file chooser for passport image, result code = " + i17, null);
        if (i17 == -1) {
            new u(intent, jVar, y2Var).invoke();
        } else if (i17 != 0) {
            jVar.f247399d.c(y2Var.f247558c, "choosePassport:fail", null);
        } else {
            jVar.f247399d.c(y2Var.f247558c, "choosePassport:cancel", null);
        }
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(32227, "1,0,0,0");
        new com.tencent.mm.ui.tools.m5(env.f247396a).a(null, new v(env), new w(env, msg), new x(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 507;
    }

    @Override // gj4.q2
    public String c() {
        return "choosePassport";
    }
}
