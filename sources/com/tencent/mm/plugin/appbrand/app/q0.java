package com.tencent.mm.plugin.appbrand.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes4.dex */
public final class q0 implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a */
    public final /* synthetic */ String f70886a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.d5 f70887b;

    /* renamed from: c */
    public final /* synthetic */ int f70888c;

    /* renamed from: d */
    public final /* synthetic */ String f70889d;

    /* renamed from: e */
    public final /* synthetic */ Context f70890e;

    public q0(String str, com.tencent.mm.plugin.appbrand.service.d5 d5Var, int i16, String str2, Context context) {
        this.f70886a = str;
        this.f70887b = d5Var;
        this.f70888c = i16;
        this.f70889d = str2;
        this.f70890e = context;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(h21.b5 b5Var) {
        com.tencent.mm.plugin.appbrand.service.d5 d5Var = this.f70887b;
        if (b5Var == null) {
            if (d5Var != null) {
                d5Var.onResult(-2, "Invalid wxaAttributes");
                return;
            }
            return;
        }
        com.tencent.mm.storage.o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa();
        String str = this.f70886a;
        com.tencent.mm.storage.d3 d3VarN = o3VarFa.n(str, true);
        if (d3VarN == null || ((int) d3VarN.f61774x2) == 0) {
            h9.Pa().c2(b5Var);
        }
        Intent intent = new Intent();
        intent.putExtra("Chat_User", str);
        intent.putExtra("app_brand_chatting_from_scene", 2);
        intent.putExtra("finish_direct", true);
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zA = vs4.c.a();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            zA = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_appbrand_contact_support_send_video, zA);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandContactABTests", "isSupportSendVideo#get, " + zA, null);
        if (!zA) {
            intent.putExtra("key_need_send_video", false);
        }
        intent.putExtra("enableAnimation", true);
        intent.putExtra("app_brand_chatting_from_scene_new", this.f70888c);
        h21.f5 f5Var = new h21.f5();
        f5Var.f258179a = this.f70889d;
        f5Var.f258182d = str;
        f5Var.f258186h = 0;
        intent.putExtra("app_brand_chatting_expose_params", f5Var.a());
        intent.putExtra("showMessageCard", false);
        Context context = this.f70890e;
        Activity activityA = mt4.a.a(context);
        if (activityA == null) {
            intent.addFlags(268435456);
        }
        if (activityA != null) {
            context = activityA;
        } else if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        oq4.l.u(context, ".ui.chatting.AppBrandServiceChattingUI", intent, null);
        if (d5Var != null) {
            d5Var.onResult(0, null);
        }
    }
}
