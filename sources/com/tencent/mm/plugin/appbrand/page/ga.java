package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.webkit.ValueCallback;
import java.net.URL;

/* loaded from: classes8.dex */
public abstract class ga implements za {

    /* renamed from: d */
    public final za f81585d;

    public ga(za webview) {
        kotlin.jvm.internal.o.g(webview, "webview");
        this.f81585d = webview;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean A0() {
        return this.f81585d.A0();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void H(int i16, long j16) {
        this.f81585d.H(i16, j16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void T(URL url, String str, String str2, int i16, String str3, ValueCallback valueCallback) {
        this.f81585d.T(url, str, str2, i16, str3, valueCallback);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void U(int i16, int i17) {
        this.f81585d.U(i16, i17);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void addJavascriptInterface(Object obj, String str) {
        this.f81585d.addJavascriptInterface(obj, str);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void f(Context context) {
        this.f81585d.f(context);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public Bitmap g() {
        return this.f81585d.g();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean g0() {
        return this.f81585d.g0();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getContentHeight() {
        return this.f81585d.getContentHeight();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getContentView() {
        return this.f81585d.getContentView();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public nb1.k getFullscreenImpl() {
        return this.f81585d.getFullscreenImpl();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getHeight() {
        return this.f81585d.getHeight();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public String getUserAgentString() {
        return this.f81585d.getUserAgentString();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWebScrollX() {
        return this.f81585d.getWebScrollX();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWebScrollY() {
        return this.f81585d.getWebScrollY();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWidth() {
        return this.f81585d.getWidth();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getWrapperView() {
        return this.f81585d.getWrapperView();
    }

    @Override // ma5.a
    public boolean h0(Canvas p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        return this.f81585d.h0(p06);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void k0(Runnable runnable) {
        this.f81585d.k0(runnable);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void m0(String str, String str2) {
        this.f81585d.m0(str, str2);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void n(String str, xa xaVar) {
        this.f81585d.n(str, xaVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public com.tencent.mm.plugin.appbrand.jsruntime.u r0(Class cls) {
        return this.f81585d.r0(cls);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setBackgroundColor(int i16) {
        this.f81585d.setBackgroundColor(i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setFullscreenImpl(nb1.k kVar) {
        this.f81585d.setFullscreenImpl(kVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void setJsExceptionHandler(com.tencent.mm.plugin.appbrand.jsruntime.s sVar) {
        this.f81585d.setJsExceptionHandler(sVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setOnScrollChangedListener(fa faVar) {
        this.f81585d.setOnScrollChangedListener(faVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setVerticalScrollBarEnabled(boolean z16) {
        this.f81585d.setVerticalScrollBarEnabled(z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setWebViewLayoutListener(ca caVar) {
        this.f81585d.setWebViewLayoutListener(caVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setXWebKeyboardImpl(ha haVar) {
        this.f81585d.setXWebKeyboardImpl(haVar);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean x() {
        return this.f81585d.x();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void z0() {
        this.f81585d.z0();
    }
}
