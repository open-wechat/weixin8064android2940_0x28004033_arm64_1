package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gf5.vc0;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class u7 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final u7 f176432d = new u7();

    public static final void e(u7 u7Var, JSONObject jSONObject, com.tencent.mm.ipcinvoker.r rVar) {
        u7Var.getClass();
        int iOptInt = jSONObject.optInt("type", 0);
        vc0 vc0VarI = vc0.i(jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, -1));
        vc0 vc0VarI2 = vc0.i(vc0VarI != null ? vc0VarI.f245476d : 2000);
        kotlin.jvm.internal.o.f(vc0VarI2, "forNumber(...)");
        Integer numValueOf = jSONObject.has("highlighted_line_type") ? Integer.valueOf(jSONObject.optInt("highlighted_line_type", 0)) : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenTingView", "openProfile type " + iOptInt + ", scene " + vc0VarI2.f245476d, null);
        x74.e eVar = new x74.e(null, 0, vc0VarI2.f245476d, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
        eVar.f421317w = true;
        f74.k8 k8Var = (f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class));
        vj.h9.b(k8Var.Ka(), k8Var.Ma(), vc0VarI2, eVar, iOptInt, numValueOf, null, 32, null);
        if (rVar != null) {
            rVar.a(new IPCBoolean(true));
        }
    }

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenTingView", "OpenTingView", null);
        String string = msg.f247559d.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        com.tencent.mm.ipcinvoker.extension.l.a(com.tencent.mm.sdk.platformtools.z9.f182649a, new IPCString(string), r7.class, new s7(env, msg));
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 489;
    }

    @Override // gj4.q2
    public String c() {
        return "openTingView";
    }
}
