package com.tencent.mm.plugin.appbrand.performance;

import android.webkit.JavascriptInterface;
import com.tencent.mm.plugin.appbrand.page.h7;
import rd5.t0;

/* loaded from: classes8.dex */
public class c0 implements v {

    /* renamed from: a */
    public final String f82236a;

    /* renamed from: b */
    public final h7 f82237b;

    /* renamed from: c */
    public String f82238c;

    /* renamed from: d */
    public int f82239d = -1;

    /* renamed from: e */
    public String f82240e;

    public c0(h7 h7Var) {
        this.f82236a = h7Var.getAppId();
        this.f82237b = h7Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.performance.v
    @JavascriptInterface
    public void notifyLongTask(long j16) {
        ((t0) t0.f344539d).h(new b0(this, j16), "PageLongTaskReporter");
    }
}
