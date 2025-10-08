package com.tencent.mm.plugin.appbrand.page;

import android.webkit.ValueCallback;
import java.net.URL;

/* loaded from: classes6.dex */
public class bd implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ URL f81407d;

    /* renamed from: e */
    public final /* synthetic */ String f81408e;

    /* renamed from: f */
    public final /* synthetic */ ValueCallback f81409f;

    /* renamed from: g */
    public final /* synthetic */ xc f81410g;

    public bd(xc xcVar, URL url, String str, ValueCallback valueCallback) {
        this.f81410g = xcVar;
        this.f81407d = url;
        this.f81408e = str;
        this.f81409f = valueCallback;
    }

    @Override // java.lang.Runnable
    public void run() {
        xc xcVar = this.f81410g;
        if (xcVar.f82169p.get()) {
            return;
        }
        URL url = this.f81407d;
        if (url != null) {
            p5 p5Var = xcVar.f82161e;
            String strE1 = p5Var == null ? null : p5Var.e1();
            p5 p5Var2 = xcVar.f82161e;
            com.tencent.mm.sdk.platformtools.m2.j("Luggage.MPWebViewRenderEngineLegacyImpl", "evaluateJavascript sourceURL:%s, componentURL:%s, componentId:%d, hash:%d", url, strE1, Integer.valueOf(p5Var2 == null ? 0 : p5Var2.getComponentId()), Integer.valueOf(xcVar.hashCode()));
        }
        xcVar.d0(this.f81408e, this.f81409f);
    }
}
