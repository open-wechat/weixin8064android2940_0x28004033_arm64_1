package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.plugin.appbrand.utils.d5;
import wq4.zr5;

/* loaded from: classes6.dex */
public final class w0 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f78420a;

    /* renamed from: b */
    public final /* synthetic */ int f78421b;

    /* renamed from: c */
    public final /* synthetic */ x0 f78422c;

    /* renamed from: d */
    public final /* synthetic */ q0 f78423d;

    public w0(com.tencent.mm.plugin.appbrand.y yVar, int i16, x0 x0Var, q0 q0Var) {
        this.f78420a = yVar;
        this.f78421b = i16;
        this.f78422c = x0Var;
        this.f78423d = q0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        String str2 = "fail:convert openId to username fail";
        x0 x0Var = this.f78422c;
        int i18 = this.f78421b;
        com.tencent.mm.plugin.appbrand.y yVar = this.f78420a;
        if (i16 == 0 && i17 == 0) {
            boolean z16 = true;
            if (!(oVar == null)) {
                com.tencent.mm.protobuf.f fVar = oVar.f66621b.f66604a;
                if (!(fVar == null) && (fVar instanceof zr5)) {
                    kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.ShareTransIdResponse");
                    zr5 zr5Var = (zr5) fVar;
                    if (zr5Var.f416353d.f414596d != 0) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "shareTransId fail, response errcode:" + zr5Var.f416353d.f414596d, null);
                        String str3 = zr5Var.f416353d.f414597e;
                        if (str3 != null && str3.length() != 0) {
                            z16 = false;
                        }
                        if (z16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "shareTransId fail, response errmsg:" + zr5Var.f416353d.f414597e, null);
                        } else {
                            str2 = "fail:" + zr5Var.f416353d.f414597e + ' ';
                        }
                        yVar.a(i18, x0Var.o(str2));
                        return;
                    }
                    String str4 = zr5Var.f416354e;
                    if (str4 != null && str4.length() != 0) {
                        z16 = false;
                    }
                    if (z16) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "shareTransId fail, response username is null", null);
                        yVar.a(i18, x0Var.o("fail:response username is null"));
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "shareTransId success, username:" + zr5Var.f416354e, null);
                    String username = zr5Var.f416354e;
                    kotlin.jvm.internal.o.f(username, "username");
                    q0 q0Var = this.f78423d;
                    q0Var.getClass();
                    q0Var.f78348d = username;
                    x0Var.getClass();
                    d5.b(yVar, q0Var.f78345a, null, new r0(yVar, i18, x0Var, q0Var));
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "shareTransId fail, convert openId to username fail", null);
        yVar.a(i18, x0Var.o("fail:convert openId to username fail"));
    }
}
