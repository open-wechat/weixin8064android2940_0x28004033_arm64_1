package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import h21.f5;

/* loaded from: classes8.dex */
public class h0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiChattingTask f75834d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f75835e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f75836f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n0 f75837g;

    public h0(n0 n0Var, JsApiChattingTask jsApiChattingTask, h7 h7Var, m0 m0Var) {
        this.f75837g = n0Var;
        this.f75834d = jsApiChattingTask;
        this.f75835e = h7Var;
        this.f75836f = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact go to the customized chattingUI", null);
        Intent intent = new Intent();
        intent.setFlags(67108864);
        JsApiChattingTask jsApiChattingTask = this.f75834d;
        intent.putExtra("Chat_User", jsApiChattingTask.f75764h);
        intent.putExtra("app_brand_chatting_from_scene", 2);
        intent.putExtra("key_temp_session_from", jsApiChattingTask.f75762f);
        intent.putExtra("finish_direct", true);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zA = vs4.c.a();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            zA = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_appbrand_contact_support_send_video, zA);
        }
        m2.j("MicroMsg.AppBrandContactABTests", "isSupportSendVideo#get, " + zA, null);
        if (!zA) {
            intent.putExtra("key_need_send_video", false);
        }
        f5 f5Var = new f5();
        n0 n0Var = this.f75837g;
        f5Var.f258179a = n0Var.f75855h;
        f5Var.f258182d = n0Var.f75856i;
        f5Var.f258188j = 5;
        intent.putExtra("app_brand_chatting_expose_params", f5Var.a());
        intent.putExtra("keyPrivateAppId", n0Var.f75855h);
        intent.putExtra("keyPrivateUserName", n0Var.f75856i);
        intent.putExtra("keyPrivateTitle", n0Var.f75857m);
        intent.putExtra("keyPrivateSubTitle", n0Var.f75858n);
        intent.putExtra("keyPrivateHeadImage", n0Var.f75859o);
        h7 h7Var = this.f75835e;
        int i16 = h7Var.T1().w2() ? 2 : 1;
        String strF1 = h7Var.f1();
        String appId = h7Var.getAppId();
        m2.j("MicroMsg.JsApiPrivateEnterContact", "doEnterChattingCustomized, scene: %d, sceneNote: %s, fromAppId: %s", Integer.valueOf(i16), strF1, appId);
        intent.putExtra("app_brand_chatting_from_scene_new", i16);
        intent.putExtra("app_brand_chatting_from_scene_note_new", strF1);
        intent.putExtra("app_brand_chatting_from_app_id", appId);
        Activity activityU = h7Var.T1().U();
        if (activityU != null) {
            ue.h.a(activityU).f(new g0(this));
            oq4.l.v(activityU, ".ui.chatting.AppBrandServiceChattingUI", intent, n0Var.f75869y);
        } else {
            m0 m0Var = this.f75836f;
            if (m0Var != null) {
                ((f0) m0Var).a(false, "fail:internal error invalid android context", null);
            }
            m2.e("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact mmActivity is null, invoke fail!", null);
        }
    }
}
