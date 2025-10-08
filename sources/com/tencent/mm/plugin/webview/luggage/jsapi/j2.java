package com.tencent.mm.plugin.webview.luggage.jsapi;

import java.util.HashMap;
import wq4.fr3;
import wq4.hs3;

/* loaded from: classes8.dex */
public class j2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ zc.b f172322a;

    /* renamed from: b */
    public final /* synthetic */ String f172323b;

    /* renamed from: c */
    public final /* synthetic */ l2 f172324c;

    public j2(l2 l2Var, zc.b bVar, String str) {
        this.f172324c = l2Var;
        this.f172322a = bVar;
        this.f172323b = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        fr3 fr3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        zc.b bVar = this.f172322a;
        if (i16 != 0 || i17 != 0) {
            bVar.c("fail", null);
            return;
        }
        hs3 hs3Var = (hs3) oVar.f66621b.f66604a;
        if (hs3Var == null || (fr3Var = hs3Var.f400994d) == null) {
            bVar.c("fail", null);
            return;
        }
        int i18 = fr3Var.f399330d;
        String str2 = fr3Var.f399331e;
        String str3 = hs3Var.f401003p;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "NetSceneJSLogin jsErrcode %d", Integer.valueOf(i18));
        if (i18 == -12000) {
            com.tencent.mm.sdk.platformtools.x3.h(new i2(this, str3, hs3Var.f400996f, hs3Var.f400997g, hs3Var.f400998h));
        } else if (i18 == 0) {
            new HashMap().put("code", hs3Var.f400995e);
            bVar.a();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "onSceneEnd NetSceneJSLogin %s", str2);
            bVar.c("fail", null);
        }
    }
}
