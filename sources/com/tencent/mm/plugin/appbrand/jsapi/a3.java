package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;

/* loaded from: classes8.dex */
public class a3 implements com.tencent.mm.plugin.appbrand.utils.c0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.page.h7 f74262a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f74263b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f74264c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f74265d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f74266e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f74267f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f74268g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y2 f74269h;

    public a3(y2 y2Var, com.tencent.mm.plugin.appbrand.page.h7 h7Var, String str, String str2, boolean z16, int i16, boolean z17, int i17) {
        this.f74269h = y2Var;
        this.f74262a = h7Var;
        this.f74263b = str;
        this.f74264c = str2;
        this.f74265d = z16;
        this.f74266e = i16;
        this.f74267f = z17;
        this.f74268g = i17;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c0
    public void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiAddToFavorites", "onLoad %s", str);
        com.tencent.mm.plugin.appbrand.page.h7 h7Var = this.f74262a;
        AppBrandInitConfigWC appBrandInitConfigWCA0 = h7Var.T1().a0();
        int i16 = h7Var.T1().i0().f72914s1;
        JsApiAddToFavorites$IPCFavRequest jsApiAddToFavorites$IPCFavRequest = new JsApiAddToFavorites$IPCFavRequest();
        jsApiAddToFavorites$IPCFavRequest.f74083d = appBrandInitConfigWCA0.f28810x;
        jsApiAddToFavorites$IPCFavRequest.f74084e = appBrandInitConfigWCA0.f72848d;
        jsApiAddToFavorites$IPCFavRequest.f74085f = this.f74263b;
        jsApiAddToFavorites$IPCFavRequest.f74086g = appBrandInitConfigWCA0.f72850f;
        jsApiAddToFavorites$IPCFavRequest.f74090n = str;
        jsApiAddToFavorites$IPCFavRequest.f74089m = this.f74264c;
        jsApiAddToFavorites$IPCFavRequest.f74087h = appBrandInitConfigWCA0.L;
        jsApiAddToFavorites$IPCFavRequest.f74088i = appBrandInitConfigWCA0.f72851g;
        jsApiAddToFavorites$IPCFavRequest.f74091o = (h7Var.U0(3).f81031c || this.f74265d) ? 1 : 0;
        jsApiAddToFavorites$IPCFavRequest.f74092p = i16;
        jsApiAddToFavorites$IPCFavRequest.f74093q = appBrandInitConfigWCA0.R1.f82713f;
        jsApiAddToFavorites$IPCFavRequest.f74094r = appBrandInitConfigWCA0.D.f72898h;
        jsApiAddToFavorites$IPCFavRequest.f74095s = this.f74266e;
        jsApiAddToFavorites$IPCFavRequest.f74096t = this.f74267f;
        jsApiAddToFavorites$IPCFavRequest.f74097u = com.tencent.mm.plugin.appbrand.ui.ma.j(h7Var.getF139119d());
        Context f139119d = h7Var.getF139119d();
        z2 z2Var = new z2(this);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, jsApiAddToFavorites$IPCFavRequest, z2Var, null);
    }
}
