package com.tencent.mm.plugin.appbrand.page;

import android.webkit.ValueCallback;
import java.nio.ByteBuffer;

/* loaded from: classes6.dex */
public class d9 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xa f81490a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f81491b;

    public d9(p9 p9Var, xa xaVar, String str) {
        this.f81490a = xaVar;
        this.f81491b = str;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        com.tencent.xweb.l2 l2Var = (com.tencent.xweb.l2) obj;
        xa xaVar = this.f81490a;
        String str = this.f81491b;
        if (l2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "onReceiveValue result is null", null);
            ((com.tencent.mm.plugin.appbrand.jsapi.media.j6) xaVar).a(str, null);
            return;
        }
        if (!str.equalsIgnoreCase(l2Var.c())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "onReceiveValue url is not current url, current url:%s,  getUrl:%s", str, l2Var.c());
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandWebView", "onReceiveValue, url = %s, errorCode = %d", l2Var.c(), Integer.valueOf(l2Var.b()));
        if (l2Var.b() != 0 || l2Var.a() == null || l2Var.a().limit() <= 0) {
            ((com.tencent.mm.plugin.appbrand.jsapi.media.j6) xaVar).a(l2Var.c(), null);
            l2Var.d();
        } else {
            y yVar = new y();
            ByteBuffer byteBufferA = l2Var.a();
            c9 c9Var = new c9(this, l2Var);
            yVar.f82176a = byteBufferA;
            yVar.f82177b = c9Var;
            ((com.tencent.mm.plugin.appbrand.jsapi.media.j6) xaVar).a(str, yVar);
        }
    }
}
