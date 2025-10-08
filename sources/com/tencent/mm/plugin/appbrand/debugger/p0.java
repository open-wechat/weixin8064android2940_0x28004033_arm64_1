package com.tencent.mm.plugin.appbrand.debugger;

import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f73397d;

    public p0(String str) {
        this.f73397d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        co.a.makeText(a3.f181960a, "\u5c0f\u7a0b\u5e8fmonkey test: xml \u89e3\u6790\u51fa\u9519\uff0c\u8bf7\u68c0\u67e5\u5185\u5bb9\u53ca\u683c\u5f0f\u662f\u5426\u6b63\u786e\n\n" + this.f73397d, 1).show();
    }
}
