package cs3;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask;

/* loaded from: classes4.dex */
public final class r2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ AdLandingPageChattingTask f205826d;

    /* renamed from: e */
    public final /* synthetic */ WxaExposedParams f205827e;

    /* renamed from: f */
    public final /* synthetic */ String f205828f;

    /* renamed from: g */
    public final /* synthetic */ Context f205829g;

    /* renamed from: h */
    public final /* synthetic */ String f205830h;

    /* renamed from: i */
    public final /* synthetic */ int f205831i;

    /* renamed from: m */
    public final /* synthetic */ String f205832m;

    /* renamed from: n */
    public final /* synthetic */ String f205833n;

    /* renamed from: o */
    public final /* synthetic */ String f205834o;

    public r2(AdLandingPageChattingTask adLandingPageChattingTask, WxaExposedParams wxaExposedParams, String str, Context context, String str2, int i16, String str3, String str4, String str5) {
        this.f205826d = adLandingPageChattingTask;
        this.f205827e = wxaExposedParams;
        this.f205828f = str;
        this.f205829g = context;
        this.f205830h = str2;
        this.f205831i = i16;
        this.f205832m = str3;
        this.f205833n = str4;
        this.f205834o = str5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bd  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws org.json.JSONException {
        /*
            r13 = this;
            java.lang.String r0 = "run"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.ServiceChatHelper$doEnterChatting$1$2"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r3 = r13.f205830h
            java.lang.String r4 = "uxInfo"
            r2.put(r4, r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "toString(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            android.content.Intent r3 = new android.content.Intent
            r3.<init>()
            r4 = 67108864(0x4000000, float:1.5046328E-36)
            android.content.Intent r3 = r3.setFlags(r4)
            com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageChattingTask r4 = r13.f205826d
            java.lang.String r5 = r4.f155263g
            java.lang.String r6 = "Chat_User"
            android.content.Intent r3 = r3.putExtra(r6, r5)
            java.lang.String r5 = "app_brand_chatting_from_scene"
            r6 = 3
            android.content.Intent r3 = r3.putExtra(r5, r6)
            java.lang.String r5 = "app_brand_chatting_expose_params"
            com.tencent.mm.plugin.appbrand.config.WxaExposedParams r6 = r13.f205827e
            android.content.Intent r3 = r3.putExtra(r5, r6)
            java.lang.String r5 = "key_temp_session_from"
            java.lang.String r6 = r13.f205828f
            android.content.Intent r3 = r3.putExtra(r5, r6)
            java.lang.String r5 = "finish_direct"
            r6 = 1
            android.content.Intent r3 = r3.putExtra(r5, r6)
            java.lang.String r5 = "app_brand_chatting_from_scene_new"
            r7 = 4
            android.content.Intent r3 = r3.putExtra(r5, r7)
            java.lang.String r5 = com.tencent.mm.sdk.platformtools.z.f182616a
            boolean r5 = vs4.c.a()
            java.lang.Class<iw1.e0> r7 = iw1.e0.class
            bv4.m r7 = bv4.n0.c(r7)
            iw1.e0 r7 = (iw1.e0) r7
            if (r7 == 0) goto L72
            iw1.d0 r8 = iw1.d0.clicfg_android_appbrand_contact_support_send_video
            oy1.e r7 = (oy1.e) r7
            boolean r5 = r7.Na(r8, r5)
        L72:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r8 = "isSupportSendVideo#get, "
            r7.<init>(r8)
            r7.append(r5)
            java.lang.String r7 = r7.toString()
            java.lang.String r8 = "MicroMsg.AppBrandContactABTests"
            r9 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r8, r7, r9)
            r7 = 0
            if (r5 != 0) goto L90
            java.lang.String r5 = "key_need_send_video"
            r3.putExtra(r5, r7)
        L90:
            java.lang.String r5 = "showMessageCard"
            int r8 = r13.f205831i
            if (r8 != r6) goto Lbd
            java.lang.String r8 = r13.f205832m
            java.lang.String r10 = r13.f205833n
            java.lang.String r11 = r13.f205834o
            java.lang.String[] r12 = new java.lang.String[]{r8, r10, r11}
            boolean r12 = com.tencent.mm.sdk.platformtools.x8.N0(r12)
            if (r12 != 0) goto Lbd
            r3.putExtra(r5, r6)
            java.lang.String r5 = "sendMessageTitle"
            r3.putExtra(r5, r8)
            java.lang.String r5 = "sendMessagePath"
            r3.putExtra(r5, r11)
            java.lang.String r5 = "sendMessageImg"
            r3.putExtra(r5, r10)
            goto Lc0
        Lbd:
            r3.putExtra(r5, r7)
        Lc0:
            java.lang.String r5 = "sns_landing_pages_ux_info"
            r3.putExtra(r5, r2)
            java.lang.String r5 = "open ServiceChattingUI\uff0c uxInfo = "
            java.lang.String r2 = r5.concat(r2)
            java.lang.String r5 = "SnsAdJs.ServiceChat"
            com.tencent.mm.sdk.platformtools.m2.j(r5, r2, r9)
            android.content.Context r2 = r13.f205829g
            boolean r5 = r2 instanceof bt3.b
            if (r5 == 0) goto Le3
            r5 = r2
            bt3.b r5 = (bt3.b) r5
            cs3.q2 r7 = new cs3.q2
            r7.<init>(r2, r4)
            r5.D0(r6, r7)
        Le3:
            java.lang.String r4 = ".ui.chatting.AppBrandServiceChattingUI"
            oq4.l.v(r2, r4, r3, r6)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: cs3.r2.run():void");
    }
}
