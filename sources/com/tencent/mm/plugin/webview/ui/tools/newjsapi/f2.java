package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import com.tencent.stubs.logger.Log;
import java.util.HashMap;
import wq4.tl5;

/* loaded from: classes6.dex */
public final class f2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175964a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175965b;

    public f2(gj4.j jVar, gj4.y2 y2Var) {
        this.f175964a = jVar;
        this.f175965b = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        Log.i("MicroMsg.JsApiH5NativeWXPayCgiTunnel", "onGYNetEnd errType :" + i16 + " errCode: " + i17 + " errMsg :" + str);
        gj4.j jVar = this.f175964a;
        gj4.y2 y2Var = this.f175965b;
        if (i16 != 0 || i17 != 0 || oVar.f66621b.f66604a == null) {
            Log.e("MicroMsg.JsApiH5NativeWXPayCgiTunnel", "nativeWXPayCgiTunnel cgi failed");
            HashMap map = new HashMap();
            map.put("err_desc", "server system error");
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", map);
            return;
        }
        Log.i("MicroMsg.JsApiH5NativeWXPayCgiTunnel", "nativeWXPayCgiTunnel cgi success");
        ob0.m mVar = (ob0.m) bv4.n0.c(ob0.m.class);
        com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
        ((nb0.m) mVar).getClass();
        String str2 = ((tl5) fVar).f410864d;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", null);
            return;
        }
        HashMap map2 = new HashMap();
        kotlin.jvm.internal.o.d(str2);
        map2.put("respbuf", str2);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map2);
    }
}
