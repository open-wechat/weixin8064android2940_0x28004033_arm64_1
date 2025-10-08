package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.webkit.JavascriptInterface;

/* loaded from: classes8.dex */
public final class l extends ra {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a f81723a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(a aVar, Context context) {
        super(context);
        this.f81723a = aVar;
    }

    public final float a() {
        nb1.g gVarK0;
        if (this.f81723a.J() != null) {
            gVarK0 = this.f81723a.J().k0();
        } else if (this.f81723a.F() != null) {
            gVarK0 = ((com.tencent.luggage.sdk.jsapi.component.b) this.f81723a.F()).Y;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Luggage.AbstractMPPageViewRenderer", "__DeviceInfo.widthFromMetricsInDP() null window", null);
            gVarK0 = null;
        }
        return (float) Math.ceil((gVarK0 != null ? gVarK0.getVDisplayMetrics().widthPixels : com.tencent.mm.sdk.platformtools.a3.f181964e.getDisplayMetrics().widthPixels) / getPixelRatio());
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ra
    @JavascriptInterface
    public float getWidth() {
        try {
            float fA = a();
            float fCeil = (float) Math.ceil(this.f81723a.f81317f.getWidth() / super.getPixelRatio());
            if (fCeil > 0.0f && fCeil != fA) {
                com.tencent.mm.sdk.platformtools.m2.s("Luggage.AbstractMPPageViewRenderer", "__deviceInfo.getWidth(), resources[%f] != view[%f], may in pad env", Float.valueOf(fA), Float.valueOf(fCeil));
            }
            return fA;
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Luggage.AbstractMPPageViewRenderer", th6, "__DeviceInfo.getWidth()", new Object[0]);
            throw th6;
        }
    }
}
