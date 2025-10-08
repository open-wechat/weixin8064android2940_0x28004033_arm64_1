package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class l8 extends u2 {
    public p5 V;
    public String W;

    /* renamed from: p0, reason: collision with root package name */
    public final AtomicBoolean f81738p0;

    public l8(Context context, g3 g3Var) {
        super(context, g3Var);
        this.f81738p0 = new AtomicBoolean(false);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void C(long j16, String str, qd qdVar) {
        nh5.a.g(null, TextUtils.isEmpty(this.W) || ym5.l.c(this.W, str));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSinglePage", "AppBrandPageProfile| loadUrl, appId:%s, url:%s", getAppId(), str);
        this.W = str;
        if (this.f81738p0.getAndSet(true)) {
            return;
        }
        this.V.n1(j16, str, qdVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void D() {
        this.V.getClass();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void E() {
        getCurrentUrl();
        this.V.p1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void F() {
        getCurrentUrl();
        this.V.s1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void G() {
        getCurrentUrl();
        K();
        setVisibility(0);
        this.V.u1();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public p5 I(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandSinglePage", "recycleAppBrandPageView webviewId:%d mPageView:%d", Integer.valueOf(i16), Integer.valueOf(this.V.getComponentId()));
        p5 p5Var = this.V;
        u6 u6Var = u6.f82033a;
        this.V = u6.f82036d;
        p5Var.r0();
        return p5Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void L(long j16, String str) {
        this.W = str;
        this.f81738p0.set(true);
        this.V.n1(j16, str, qd.REWRITE_ROUTE);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void O(String str, p5 p5Var) {
        this.W = str;
        this.f81738p0.set(true);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public p5 getCurrentPageView() {
        return this.V;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public String getCurrentUrl() {
        return this.W;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void k() {
        this.V.F();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public View l() {
        if (this.V == null) {
            p5 p5VarP = getContainer().p(ue.a0.a(this.W));
            this.V = p5VarP;
            p5VarP.W = this;
            String currentUrl = getCurrentUrl();
            p5VarP.D = ue.a0.a(currentUrl);
            p5VarP.E = currentUrl;
        }
        return this.V.F;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void s(String str, String str2, int[] iArr) {
        if (A(iArr, this.V.getComponentId())) {
            this.V.e(str, str2, 0);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public void setInitialUrl(String str) {
        this.W = str;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public p5 w(int i16, boolean z16) {
        if (z16 && this.V.P1()) {
            if (this.V.D0(i16)) {
                return this.V;
            }
            return null;
        }
        if (this.V.getComponentId() == i16) {
            return this.V;
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.u2
    public boolean y(String str) {
        return ue.a0.a(this.W).equals(ue.a0.a(str));
    }
}
