package com.tencent.mm.plugin.webview.ui.tools.fts;

import java.util.List;

/* loaded from: classes13.dex */
public final class d3 implements gw0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l3 f174364a;

    public d3(l3 l3Var) {
        this.f174364a = l3Var;
    }

    @Override // gw0.b
    public void a(String[] lst, List voiceIdSet) {
        kotlin.jvm.internal.o.g(lst, "lst");
        kotlin.jvm.internal.o.g(voiceIdSet, "voiceIdSet");
        if (lst.length <= 0 || si.f.f(lst[0])) {
            return;
        }
        String str = lst[0];
        l3 l3Var = this.f174364a;
        l3Var.getClass();
        kotlin.jvm.internal.o.g(str, "<set-?>");
        l3Var.D = str;
        l3.a(l3Var);
        BaseSearchWebViewUI baseSearchWebViewUI = (BaseSearchWebViewUI) l3Var.f174472b.get();
        if (baseSearchWebViewUI != null) {
            baseSearchWebViewUI.H9(l3Var.D);
        }
    }

    @Override // gw0.b
    public void b(List keywords) {
        kotlin.jvm.internal.o.g(keywords, "keywords");
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) {
        l3 l3Var = this.f174364a;
        l3.a(l3Var);
        BaseSearchWebViewUI baseSearchWebViewUI = (BaseSearchWebViewUI) l3Var.f174472b.get();
        if (baseSearchWebViewUI != null) {
            baseSearchWebViewUI.H9(l3Var.D);
        }
        l3Var.getClass();
        l3Var.D = "";
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        l3.a(this.f174364a);
        ((rd5.t0) rd5.t0.f344539d).B(new c3(i16, i17, i18, this.f174364a));
    }

    @Override // gw0.b
    public void g() {
        l3 l3Var = this.f174364a;
        y2 y2Var = l3Var.f174473c;
        com.tencent.mm.sdk.platformtools.e4 e4Var = l3Var.F;
        if (e4Var != null) {
            e4Var.d();
        }
    }
}
