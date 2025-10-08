package com.tencent.mm.ui.chatting;

import com.tencent.mm.plugin.appbrand.config.WxaExposedParams;
import com.tencent.mm.ui.chatting.AppBrandServiceChattingUI;

/* loaded from: classes7.dex */
public class o0 implements qw4.h0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandServiceChattingUI.AppBrandServiceChattingFmUI f189806a;

    public o0(AppBrandServiceChattingUI.AppBrandServiceChattingFmUI appBrandServiceChattingFmUI) {
        this.f189806a = appBrandServiceChattingFmUI;
    }

    @Override // qw4.h0
    public void a() {
        AppBrandServiceChattingUI.AppBrandServiceChattingFmUI appBrandServiceChattingFmUI = this.f189806a;
        appBrandServiceChattingFmUI.hideVKB();
        rn0.q qVar = new rn0.q();
        qVar.f347423f = appBrandServiceChattingFmUI.R;
        qVar.f347435i = 33;
        qVar.f347430g2 = appBrandServiceChattingFmUI.N.f73059g;
        qVar.f347426f2 = com.tencent.mm.sdk.platformtools.x8.K0(appBrandServiceChattingFmUI.S) ? appBrandServiceChattingFmUI.N.f73066q : appBrandServiceChattingFmUI.S;
        WxaExposedParams wxaExposedParams = appBrandServiceChattingFmUI.N;
        qVar.f347434h2 = wxaExposedParams.f73056d;
        qVar.f347494w2 = wxaExposedParams.f73062m;
        qVar.f347498x2 = wxaExposedParams.f73063n;
        qVar.f347442j2 = wxaExposedParams.f73064o;
        qVar.f347438i2 = 2;
        qVar.f347439j = wxaExposedParams.f73067r;
        qVar.f347502y2 = wxaExposedParams.f73061i;
        qVar.I1 = "wxapp_" + appBrandServiceChattingFmUI.N.f73056d + appBrandServiceChattingFmUI.N.f73066q;
        WxaExposedParams wxaExposedParams2 = appBrandServiceChattingFmUI.N;
        qVar.f347487v = wxaExposedParams2.f73059g;
        qVar.f347491w = wxaExposedParams2.f73060h;
        p0 p0Var = new p0(null);
        p0Var.f189820e = appBrandServiceChattingFmUI.S0();
        p0Var.f189819d = qVar;
        p0Var.f189822g = appBrandServiceChattingFmUI.T;
        p0Var.f189821f = appBrandServiceChattingFmUI.V;
        p0Var.f189823h = appBrandServiceChattingFmUI.f186525f.v();
        p0Var.f189824i = appBrandServiceChattingFmUI.R;
        p0Var.f189825m = appBrandServiceChattingFmUI.X;
        p0Var.f189826n = appBrandServiceChattingFmUI.U;
        rg0.j1.e().j(p0Var);
    }
}
