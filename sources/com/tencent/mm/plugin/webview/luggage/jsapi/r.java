package com.tencent.mm.plugin.webview.luggage.jsapi;

import wq4.bs3;
import wq4.fr3;

/* loaded from: classes8.dex */
public class r implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ zc.b f172411a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f172412b;

    public r(s sVar, zc.b bVar, int i16) {
        this.f172411a = bVar;
        this.f172412b = i16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        fr3 fr3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        zc.b bVar = this.f172411a;
        if (i16 != 0 || i17 != 0) {
            bVar.c("fail", null);
            return;
        }
        if (this.f172412b == 2) {
            bVar.c("fail", null);
            return;
        }
        bs3 bs3Var = (bs3) oVar.f66621b.f66604a;
        if (bs3Var == null || (fr3Var = bs3Var.f395897d) == null) {
            bVar.c("fail", null);
            return;
        }
        int i18 = fr3Var.f399330d;
        String str2 = fr3Var.f399331e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "jsErrcode = %d", Integer.valueOf(i18));
        if (i18 == 0) {
            bVar.a();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "ERROR = %s", str2);
            bVar.c("fail", null);
        }
    }
}
