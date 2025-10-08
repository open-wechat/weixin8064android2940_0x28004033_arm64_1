package com.tencent.mm.plugin.appbrand.jsapi.contact;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.jsapi.share.j2;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import h21.f5;

/* loaded from: classes8.dex */
public class l0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JsApiChattingTask f75849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f75850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m0 f75851f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ n0 f75852g;

    public l0(n0 n0Var, JsApiChattingTask jsApiChattingTask, h7 h7Var, m0 m0Var) {
        this.f75852g = n0Var;
        this.f75849d = jsApiChattingTask;
        this.f75850e = h7Var;
        this.f75851f = m0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact go to the customized chattingUI", null);
        Intent intent = new Intent();
        intent.setFlags(67108864);
        JsApiChattingTask jsApiChattingTask = this.f75849d;
        intent.putExtra("Chat_User", jsApiChattingTask.f75764h);
        intent.putExtra("app_brand_chatting_from_scene", 2);
        intent.putExtra("key_temp_session_from", jsApiChattingTask.f75762f);
        intent.putExtra("finish_direct", true);
        f5 f5Var = new f5();
        n0 n0Var = this.f75852g;
        f5Var.f258179a = n0Var.f75855h;
        f5Var.f258182d = n0Var.f75861q;
        f5Var.f258188j = 5;
        intent.putExtra("app_brand_chatting_expose_params", f5Var.a());
        intent.putExtra("keyPrivateAppId", n0Var.f75855h);
        intent.putExtra("keyPrivateUserName", n0Var.f75856i);
        intent.putExtra("keyPrivateTitle", n0Var.f75857m);
        intent.putExtra("keyPrivateSubTitle", n0Var.f75858n);
        intent.putExtra("keyPrivateHeadImage", n0Var.f75859o);
        if (n0Var.f75866v) {
            intent.putExtra("sendMessageTitle", n0Var.f75863s);
            intent.putExtra("sendMessagePath", n0Var.f75864t);
            intent.putExtra("sendMessageImg", n0Var.f75865u);
            intent.putExtra("sendMessageLocalImg", j2.b(n0Var.f75867w));
            intent.putExtra("needDelThumb", n0Var.f75868x);
        }
        intent.putExtra("showMessageCard", n0Var.f75866v);
        Activity activityU = this.f75850e.T1().U();
        if (activityU != null) {
            ue.h.a(activityU).f(new k0(this));
            oq4.l.v(activityU, ".ui.chatting.AppBrandServiceChattingUI", intent, n0Var.f75869y);
        } else {
            m0 m0Var = this.f75851f;
            if (m0Var != null) {
                ((f0) m0Var).a(false, "fail:internal error invalid android context", null);
            }
            m2.e("MicroMsg.JsApiPrivateEnterContact", "privateEnterContact mmActivity is null, invoke fail!", null);
        }
    }
}
