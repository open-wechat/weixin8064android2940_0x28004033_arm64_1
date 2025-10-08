package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.vfs.w6;
import java.util.Map;

/* loaded from: classes6.dex */
public final class r0 implements com.tencent.mm.plugin.appbrand.utils.q2 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f78360a;

    /* renamed from: b */
    public final /* synthetic */ int f78361b;

    /* renamed from: c */
    public final /* synthetic */ x0 f78362c;

    /* renamed from: d */
    public final /* synthetic */ q0 f78363d;

    public r0(com.tencent.mm.plugin.appbrand.y yVar, int i16, x0 x0Var, q0 q0Var) {
        this.f78360a = yVar;
        this.f78361b = i16;
        this.f78362c = x0Var;
        this.f78363d = q0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.q2
    public void a(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke, localPath: " + str, null);
        boolean z17 = str == null || str.length() == 0;
        x0 x0Var = this.f78362c;
        int i16 = this.f78361b;
        com.tencent.mm.plugin.appbrand.y yVar = this.f78360a;
        if (z17) {
            yVar.a(i16, x0Var.o("fail:get image data fail"));
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.y1.f(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke, %s is not image", str);
            w6.h(str);
            yVar.a(i16, x0Var.o("fail:get image data fail"));
            return;
        }
        q0 q0Var = this.f78363d;
        q0Var.f78351g = str;
        Context f139119d = yVar.getF139119d();
        if (!(f139119d instanceof Activity)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke, activity is null", null);
            yVar.a(i16, x0Var.o("fail:activity is null"));
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.y1.c(str)) {
            com.tencent.mm.plugin.appbrand.y yVar2 = this.f78360a;
            q0 q0Var2 = this.f78363d;
            Activity activity = (Activity) f139119d;
            x0Var.getClass();
            yVar2.p(new u0(activity, x0Var, new v0(x0Var, yVar2, i16, activity), q0Var2, yVar2));
            return;
        }
        Activity activity2 = (Activity) f139119d;
        x0Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiShareImageMessageToSpecificContact", "invoke, gif", null);
        String str2 = q0Var.f78351g;
        if (str2 == null) {
            str2 = "";
        }
        ShareGifToConversationRequest shareGifToConversationRequest = new ShareGifToConversationRequest(str2, q0Var.f78348d);
        s0 s0Var = new s0(activity2, yVar, i16, x0Var);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(activity2, AppBrandProcessProxyUI.class, shareGifToConversationRequest, s0Var, null);
    }
}
