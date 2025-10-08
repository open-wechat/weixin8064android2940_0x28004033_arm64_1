package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchModeParams;
import com.tencent.mm.plugin.appbrand.shortlink.AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams;
import com.tencent.mm.plugin.appbrand.shortlink.cgi.WxaShortLinkInfo;
import com.tencent.mm.plugin.wallet_core.utils.WCPaySessionInfoRecorder$JsApiPayInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes8.dex */
public final class f1 extends ac1.m {

    /* renamed from: b */
    public final /* synthetic */ WxaShortLinkInfo f84467b;

    /* renamed from: c */
    public final /* synthetic */ AppBrandCheckWxaShortLinkUI f84468c;

    /* renamed from: d */
    public final /* synthetic */ String f84469d;

    /* renamed from: e */
    public final /* synthetic */ int f84470e;

    public f1(WxaShortLinkInfo wxaShortLinkInfo, String shortLink, AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI, String str, int i16, com.tencent.mm.pluginsdk.ui.span.j1 j1Var) {
        this.f84467b = wxaShortLinkInfo;
        this.f84468c = appBrandCheckWxaShortLinkUI;
        this.f84469d = str;
        this.f84470e = i16;
        if (wxaShortLinkInfo != null) {
            ac1.w wVar = ac1.w.f2353a;
            kotlin.jvm.internal.o.g(shortLink, "shortLink");
            ac1.w.f2354b.put(shortLink, wxaShortLinkInfo);
        }
    }

    @Override // ac1.m
    public ac1.v a() {
        return ac1.w.f2353a;
    }

    @Override // ac1.m
    public void b(Context ctx, AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams params, di5.l launchResultCallback) throws NumberFormatException {
        int i16;
        String str;
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(launchResultCallback, "launchResultCallback");
        AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI = this.f84468c;
        String stringExtra = appBrandCheckWxaShortLinkUI.getIntent().getStringExtra("prescene_for_report");
        String stringExtra2 = appBrandCheckWxaShortLinkUI.getIntent().getStringExtra(StateEvent.Name.MESSAGE);
        String stringExtra3 = appBrandCheckWxaShortLinkUI.getIntent().getStringExtra("presceneNote_for_report");
        try {
            i16 = Integer.parseInt(stringExtra);
        } catch (Exception unused) {
            i16 = 0;
        }
        String stringExtra4 = appBrandCheckWxaShortLinkUI.getIntent().getStringExtra("use_chat_tool");
        boolean z16 = stringExtra4 != null ? Boolean.parseBoolean(stringExtra4) : false;
        String stringExtra5 = appBrandCheckWxaShortLinkUI.getIntent().getStringExtra("weapp_source_username");
        String stringExtra6 = appBrandCheckWxaShortLinkUI.getIntent().getStringExtra("talkerUsername");
        boolean z17 = stringExtra6 == null || stringExtra6.length() == 0;
        int i17 = this.f84470e;
        String str2 = this.f84469d;
        if (!z17) {
            str = stringExtra2 + ':' + str2 + ':' + str2 + "::" + i17 + ':' + stringExtra6;
        } else if (i16 == 3) {
            str = stringExtra2 + ':' + str2 + "::5";
        } else {
            str = stringExtra2 + ':' + str2;
        }
        j11.w0 w0Var = new j11.w0();
        String str3 = params.f83670d;
        w0Var.f275952b = str3;
        String str4 = params.f83675i;
        w0Var.f275950a = str4;
        w0Var.f275960f = params.f83671e;
        w0Var.f275956d = params.f83672f;
        w0Var.f275954c = params.f83673g;
        w0Var.O = params.f83674h;
        w0Var.f275967k = w61.h.CTRL_INDEX;
        w0Var.f275969m = i16;
        w0Var.f275968l = str;
        w0Var.f275970n = stringExtra3;
        w0Var.P = i17;
        if (z16) {
            w0Var.f275953b0 = new AppBrandLaunchModeParams("subpackage");
            w0Var.f275951a0 = stringExtra5;
        }
        w0Var.f275977u = stringExtra6;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCheckWxaShortLinkUI", "launchWxa  appId=" + w0Var.f275952b + " \nenterPath=" + w0Var.f275960f + " \nversion=" + w0Var.f275956d + " \nversionType=" + w0Var.f275954c + " \nshortLink=" + w0Var.O + " \nscene=" + w0Var.f275967k + " \nsceneNote=" + w0Var.f275968l + " \npresceneNote=" + w0Var.f275970n + " \nprescene=" + i16 + '\n', null);
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(ctx, w0Var);
        launchResultCallback.invoke(Boolean.TRUE);
        int i18 = AppBrandCheckWxaShortLinkUI.f84106h;
        appBrandCheckWxaShortLinkUI.getClass();
        if (!(str4.length() > 0)) {
            str4 = null;
        }
        if (str4 != null) {
            str3 = str4;
        }
        String stringExtra7 = appBrandCheckWxaShortLinkUI.getIntent().getStringExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        if (stringExtra7 == null) {
            stringExtra7 = "";
        }
        com.tencent.mm.pluginsdk.ui.span.j1 j1VarValueOf = com.tencent.mm.pluginsdk.ui.span.j1.valueOf(stringExtra7);
        String stringExtra8 = appBrandCheckWxaShortLinkUI.getIntent().getStringExtra("talkerUsername");
        String stringExtra9 = appBrandCheckWxaShortLinkUI.getIntent().getStringExtra("senderUsername");
        if (j1VarValueOf == com.tencent.mm.pluginsdk.ui.span.j1.f180779h) {
            com.tencent.mm.plugin.wallet_core.utils.u0.f170955a.a(str3, new WCPaySessionInfoRecorder$JsApiPayInfo(stringExtra9, null));
        } else if (j1VarValueOf == com.tencent.mm.pluginsdk.ui.span.j1.f180777f || j1VarValueOf == com.tencent.mm.pluginsdk.ui.span.j1.f180778g) {
            com.tencent.mm.plugin.wallet_core.utils.u0.f170955a.a(str3, new WCPaySessionInfoRecorder$JsApiPayInfo(stringExtra8, stringExtra9, 0, null, ""));
        }
    }

    @Override // ac1.m
    public void c(Activity ctx, String url, boolean z16) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(url, "url");
        super.c(ctx, url, z16);
        WxaShortLinkInfo wxaShortLinkInfo = this.f84467b;
        kotlin.jvm.internal.o.d(wxaShortLinkInfo);
        this.f84468c.K6(1, wxaShortLinkInfo);
    }

    @Override // ac1.m
    public boolean d(Activity ctx, boolean z16) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        return true;
    }

    @Override // ac1.m
    public void e(Activity ctx, String url) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(url, "url");
        super.e(ctx, url);
        WxaShortLinkInfo wxaShortLinkInfo = this.f84467b;
        kotlin.jvm.internal.o.d(wxaShortLinkInfo);
        this.f84468c.K6(2, wxaShortLinkInfo);
    }
}
