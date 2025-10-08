package com.tencent.mm.plugin.webview.luggage.jsapi;

import wq4.ds3;
import wq4.fr3;

/* loaded from: classes8.dex */
public class q implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ zc.b f172406a;

    /* renamed from: b */
    public final /* synthetic */ String f172407b;

    /* renamed from: c */
    public final /* synthetic */ s f172408c;

    public q(s sVar, zc.b bVar, String str) {
        this.f172408c = sVar;
        this.f172406a = bVar;
        this.f172407b = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        fr3 fr3Var;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "onSceneEnd errType = %d, errCode = %d ,errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        zc.b bVar = this.f172406a;
        if (i16 != 0 || i17 != 0) {
            bVar.c("fail", null);
            return;
        }
        ds3 ds3Var = (ds3) oVar.f66621b.f66604a;
        if (ds3Var == null || (fr3Var = ds3Var.f397597d) == null) {
            bVar.c("fail", null);
            return;
        }
        int i18 = fr3Var.f399330d;
        String str2 = fr3Var.f399331e;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAuthorize", "jsErrcode = %d", Integer.valueOf(i18));
        if (i18 == -12000) {
            com.tencent.mm.sdk.platformtools.x3.h(new p(this, ds3Var.f397598e, ds3Var.f397599f, ds3Var.f397600g));
        } else if (i18 == 0) {
            bVar.a();
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiAuthorize", "ERROR = %s", str2);
            bVar.c("fail", null);
        }
    }
}
