package com.tencent.mm.plugin.game.luggage;

import com.tencent.mm.game.report.api.GameWebPerformanceInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.Map;
import wq4.sz2;

/* loaded from: classes6.dex */
public class r0 implements com.tencent.mm.plugin.webview.permission.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameWebPerformanceInfo f131543a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ zc.o0 f131544b;

    public r0(GameWebPerformanceInfo gameWebPerformanceInfo, zc.o0 o0Var) {
        this.f131543a = gameWebPerformanceInfo;
        this.f131544b = o0Var;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void b(int i16, String str, String str2) {
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void c(int i16, String str, int i17, int i18, String str2) {
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void d(int i16, String str) {
        this.f131543a.G = System.currentTimeMillis();
        kk4.d0.h(str, System.currentTimeMillis());
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public /* bridge */ /* synthetic */ void e(int i16, String str, String str2, Object obj) {
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void f(int i16, String str) {
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public /* bridge */ /* synthetic */ boolean g(int i16, String str, Object obj) {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.permission.a
    public void h(int i16, boolean z16, String str, String str2, Object obj) {
        m2.j("MicroMsg.LuggageGetA8KeyUtil", "getA8Key end, time: %d", Long.valueOf(System.currentTimeMillis()));
        Map mapG = com.tencent.mm.plugin.webview.permission.d.g(((sz2) obj).f410315x);
        this.f131543a.H = System.currentTimeMillis();
        kk4.d0.g(str, System.currentTimeMillis());
        zc.o0 o0Var = this.f131544b;
        MMWebView mMWebView = (MMWebView) o0Var.h();
        if (x8.K0(str2) || mMWebView == null) {
            m2.e("MicroMsg.LuggageGetA8KeyUtil", "url is null", null);
        } else {
            com.tencent.mm.ipcinvoker.w0.c(true, new u0(str2, mapG, mMWebView));
        }
        v0.a(o0Var, str2);
    }
}
