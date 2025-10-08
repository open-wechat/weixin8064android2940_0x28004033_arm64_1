package com.tencent.mm.plugin.appbrand.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.shortlink.AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams;
import java.lang.ref.WeakReference;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class d1 extends ac1.m {

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.pluginsdk.ui.span.j1 f84421b;

    /* renamed from: c */
    public final /* synthetic */ int f84422c;

    /* renamed from: d */
    public final /* synthetic */ String f84423d;

    /* renamed from: e */
    public final /* synthetic */ AppBrandCheckWxaShortLinkUI f84424e;

    /* renamed from: f */
    public final /* synthetic */ WeakReference f84425f;

    public d1(com.tencent.mm.pluginsdk.ui.span.j1 j1Var, int i16, String str, AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI, WeakReference weakReference) {
        this.f84421b = j1Var;
        this.f84422c = i16;
        this.f84423d = str;
        this.f84424e = appBrandCheckWxaShortLinkUI;
        this.f84425f = weakReference;
    }

    @Override // ac1.m
    public ac1.v a() {
        return ac1.w.f2353a;
    }

    @Override // ac1.m
    public void b(Context ctx, AbsWxaShortLinkLauncher$WxaShortLinkLaunchParams params, di5.l launchResultCallback) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(launchResultCallback, "launchResultCallback");
        j11.w0 w0Var = new j11.w0();
        w0Var.f275952b = params.f83670d;
        w0Var.f275960f = params.f83671e;
        w0Var.f275956d = params.f83672f;
        w0Var.f275954c = params.f83673g;
        w0Var.O = params.f83674h;
        com.tencent.mm.pluginsdk.ui.span.j1 j1Var = this.f84421b;
        w0Var.f275967k = j1Var.f180788d;
        w0Var.f275969m = j1Var.f180789e;
        w0Var.P = this.f84422c;
        w0Var.f275968l = this.f84423d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCheckWxaShortLinkUI", "launchWxa  appId=" + w0Var.f275952b + " \nenterPath=" + w0Var.f275960f + " \nversion=" + w0Var.f275956d + " \nversionType=" + w0Var.f275954c + " \nshortLink=" + w0Var.O + " \nscene=" + w0Var.f275967k + " \nprescene=" + w0Var.f275969m + '\n', null);
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(ctx, w0Var);
        launchResultCallback.invoke(Boolean.TRUE);
    }

    @Override // ac1.m
    public boolean d(Activity ctx, boolean z16) {
        kotlin.jvm.internal.o.g(ctx, "ctx");
        AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI = (AppBrandCheckWxaShortLinkUI) this.f84425f.get();
        if (appBrandCheckWxaShortLinkUI == null) {
            return false;
        }
        if (appBrandCheckWxaShortLinkUI.f84109g.get()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCheckWxaShortLinkUI", "CgiCheckWxaShortLink  callback , timeout, ignore cgi result", null);
            return false;
        }
        AppBrandCheckWxaShortLinkUI appBrandCheckWxaShortLinkUI2 = this.f84424e;
        Runnable runnable = appBrandCheckWxaShortLinkUI2.f84108f;
        if (runnable != null) {
            com.tencent.mm.sdk.platformtools.x3.l(runnable);
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = appBrandCheckWxaShortLinkUI2.f84107e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCheckWxaShortLinkUI", "CgiCheckWxaShortLink  CGI fail , go to fail H5 page", null);
            Intent intent = new Intent();
            String str = String.format("https://mp.weixin.qq.com/mp/waerrpage?appid=wx40f8626ddf43d362&type=tips&title=%s&msg=%s#wechat_redirect", Arrays.copyOf(new Object[]{eo.r0.b(ctx.getString(R.string.a50), rv.f32703b), eo.r0.b(ctx.getString(R.string.a4z), rv.f32703b)}, 2));
            kotlin.jvm.internal.o.f(str, "format(...)");
            intent.putExtra("rawUrl", str);
            intent.putExtra("forceHideShare", true);
            oq4.l.j(appBrandCheckWxaShortLinkUI2.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        }
        return true;
    }

    public bc1.a f() {
        return this.f84424e.L6(this.f84421b);
    }
}
