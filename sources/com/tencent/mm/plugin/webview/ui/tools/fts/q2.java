package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.os.Looper;

/* loaded from: classes13.dex */
public class q2 extends gt4.k {

    /* renamed from: g, reason: collision with root package name */
    public final gt4.c f174556g;

    /* renamed from: h, reason: collision with root package name */
    public final gt4.c f174557h;

    /* renamed from: i, reason: collision with root package name */
    public final gt4.c f174558i;

    /* renamed from: m, reason: collision with root package name */
    public final gt4.c f174559m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ FTSSOSHomeWebViewUI f174560n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(FTSSOSHomeWebViewUI fTSSOSHomeWebViewUI, String str, Looper looper) {
        super(str, looper);
        this.f174560n = fTSSOSHomeWebViewUI;
        m2 m2Var = new m2(this, null);
        this.f174556g = m2Var;
        p2 p2Var = new p2(this, null);
        this.f174557h = p2Var;
        n2 n2Var = new n2(this, null);
        this.f174558i = n2Var;
        o2 o2Var = new o2(this, null);
        this.f174559m = o2Var;
        b(m2Var);
        b(p2Var);
        b(n2Var);
        b(o2Var);
        m(m2Var);
    }

    public boolean r() {
        gt4.a aVarD = d();
        return aVarD == this.f174557h || aVarD == this.f174558i || aVarD == this.f174559m;
    }
}
