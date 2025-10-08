package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.jsapi.share.j2;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import h21.f5;

/* loaded from: classes8.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiChattingTask f75782d;

    /* renamed from: e */
    public final /* synthetic */ f5 f75783e;

    /* renamed from: f */
    public final /* synthetic */ h7 f75784f;

    /* renamed from: g */
    public final /* synthetic */ b0 f75785g;

    /* renamed from: h */
    public final /* synthetic */ c0 f75786h;

    public a0(c0 c0Var, JsApiChattingTask jsApiChattingTask, f5 f5Var, h7 h7Var, b0 b0Var) {
        this.f75786h = c0Var;
        this.f75782d = jsApiChattingTask;
        this.f75783e = f5Var;
        this.f75784f = h7Var;
        this.f75785g = b0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.JsApiEnterContact", "go to the chattingUI", null);
        Intent intent = new Intent();
        intent.setFlags(67108864);
        JsApiChattingTask jsApiChattingTask = this.f75782d;
        intent.putExtra("Chat_User", jsApiChattingTask.f75764h);
        intent.putExtra("app_brand_chatting_from_scene", 2);
        intent.putExtra("app_brand_chatting_expose_params", this.f75783e.a());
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
        c0 c0Var = this.f75786h;
        if (c0Var.f75813o) {
            intent.putExtra("sendMessageTitle", c0Var.f75810i);
            intent.putExtra("sendMessagePath", c0Var.f75811m);
            intent.putExtra("sendMessageImg", c0Var.f75812n);
            intent.putExtra("sendMessageLocalImg", j2.b(c0Var.f75814p));
            intent.putExtra("needDelThumb", c0Var.f75815q);
        }
        intent.putExtra("showMessageCard", c0Var.f75813o);
        h7 h7Var = this.f75784f;
        int i16 = h7Var.T1().w2() ? 2 : 1;
        String strF1 = h7Var.f1();
        String appId = h7Var.getAppId();
        m2.j("MicroMsg.JsApiEnterContact", "doEnterChatting, scene: %d, sceneNote: %s, fromAppId: %s", Integer.valueOf(i16), strF1, appId);
        intent.putExtra("app_brand_chatting_from_scene_new", i16);
        intent.putExtra("app_brand_chatting_from_scene_note_new", strF1);
        intent.putExtra("app_brand_chatting_from_app_id", appId);
        Activity activityU = h7Var.T1().U();
        if (activityU != null) {
            ue.h.a(activityU).f(new z(this));
            oq4.l.v(activityU, ".ui.chatting.AppBrandServiceChattingUI", intent, c0Var.f75816r);
        } else {
            b0 b0Var = this.f75785g;
            if (b0Var != null) {
                ((w) b0Var).a(false, "fail:internal error invalid android context", null);
            }
            m2.e("MicroMsg.JsApiEnterContact", "mmActivity is null, invoke fail!", null);
        }
    }
}
