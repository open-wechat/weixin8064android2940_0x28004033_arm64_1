package com.tencent.mm.plugin.webview.luggage.jsapi;

import java.util.HashMap;
import wq4.fr3;
import wq4.fs3;

/* loaded from: classes8.dex */
public class k2 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc.b f172347a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f172348b;

    public k2(l2 l2Var, zc.b bVar, int i16) {
        this.f172347a = bVar;
        this.f172348b = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        fr3 fr3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        zc.b bVar = this.f172347a;
        if (i16 != 0 || i17 != 0) {
            bVar.c("fail", null);
            return;
        }
        if (this.f172348b == 2) {
            bVar.c("fail", null);
            return;
        }
        fs3 fs3Var = (fs3) oVar.f66621b.f66604a;
        if (fs3Var == null || (fr3Var = fs3Var.f399346d) == null) {
            bVar.c("fail", null);
            return;
        }
        int i18 = fr3Var.f399330d;
        String str2 = fr3Var.f399331e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiLogin", "jsErrcode = %d", Integer.valueOf(i18));
        if (i18 == 0) {
            new HashMap().put("code", fs3Var.f399347e);
            bVar.a();
        } else {
            bVar.c("fail", null);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiLogin", "errMsg = %s", str2);
        }
    }
}
