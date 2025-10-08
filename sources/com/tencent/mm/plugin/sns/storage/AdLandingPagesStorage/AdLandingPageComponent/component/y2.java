package com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component;

import android.content.Intent;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.MMActivity;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class y2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLandingPageChattingTask f156120d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h21.f5 f156121e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ nx3.r f156122f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z2 f156123g;

    public y2(z2 z2Var, AdLandingPageChattingTask adLandingPageChattingTask, h21.f5 f5Var, nx3.r rVar) {
        this.f156123g = z2Var;
        this.f156120d = adLandingPageChattingTask;
        this.f156121e = f5Var;
        this.f156122f = rVar;
    }

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        String string;
        z2 z2Var = this.f156123g;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$7");
        Intent intent = new Intent();
        intent.setFlags(67108864);
        AdLandingPageChattingTask adLandingPageChattingTask = this.f156120d;
        intent.putExtra("Chat_User", adLandingPageChattingTask.f155263g);
        intent.putExtra("app_brand_chatting_from_scene", 3);
        intent.putExtra("app_brand_chatting_expose_params", this.f156121e.a());
        intent.putExtra("key_temp_session_from", adLandingPageChattingTask.f155262f);
        intent.putExtra("finish_direct", true);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        boolean zA = vs4.c.a();
        iw1.e0 e0Var = (iw1.e0) bv4.n0.c(iw1.e0.class);
        if (e0Var != null) {
            zA = ((oy1.e) e0Var).Na(iw1.d0.clicfg_android_appbrand_contact_support_send_video, zA);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandContactABTests", "isSupportSendVideo#get, " + zA, null);
        if (!zA) {
            intent.putExtra("key_need_send_video", false);
        }
        intent.putExtra("app_brand_chatting_from_scene_new", 4);
        try {
            nx3.r rVar = this.f156122f;
            boolean z16 = rVar.f315215w1 == 1;
            String str2 = rVar.f315216x1;
            String str3 = rVar.f315218z1;
            String str4 = rVar.f315217y1;
            if (!z16 || com.tencent.mm.sdk.platformtools.x8.N0(str2, str4, str3)) {
                intent.putExtra("showMessageCard", false);
            } else {
                intent.putExtra("showMessageCard", true);
                intent.putExtra("sendMessageTitle", str2);
                intent.putExtra("sendMessagePath", str3);
                intent.putExtra("sendMessageImg", str4);
            }
        } catch (Throwable th6) {
            intent.putExtra("showMessageCard", false);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Sns.AdLandingPageBtnComponent", th6.toString(), null);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uxInfo", z2Var.s().o());
            string = jSONObject.toString();
        } catch (Exception unused) {
            string = "";
        }
        intent.putExtra("sns_landing_pages_ux_info", string);
        MMActivity mMActivity = (MMActivity) z2Var.f155306d;
        mMActivity.mmSetOnActivityResultCallback(new x2(this));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Sns.AdLandingPageBtnComponent", "open ServiceChattingUI\uff0c uxInfo=" + string, null);
        oq4.l.v(mMActivity, ".ui.chatting.AppBrandServiceChattingUI", intent, 1);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.AdLandingPageBtnComponent$7");
    }
}
