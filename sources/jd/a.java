package jd;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.ValueCallback;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.appbrand.jsapi.media.j6;
import com.tencent.mm.plugin.appbrand.page.ca;
import com.tencent.mm.plugin.appbrand.page.da;
import com.tencent.mm.plugin.appbrand.page.fa;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.plugin.appbrand.page.xa;
import com.tencent.mm.plugin.appbrand.page.za;
import java.net.URL;
import java.util.Map;

/* loaded from: classes6.dex */
public class a implements za {

    /* renamed from: d, reason: collision with root package name */
    public ViewGroup f279249d;

    /* renamed from: e, reason: collision with root package name */
    public ViewGroup f279250e;

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean A0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void H(int i16, long j16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void T(URL url, String str, String str2, int i16, String str3, ValueCallback valueCallback) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void U(int i16, int i17) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void W(URL url, String str, ValueCallback valueCallback) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void addJavascriptInterface(Object obj, String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void b() {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void c() {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za, com.tencent.mm.plugin.appbrand.jsruntime.t
    public void destroy() {
        this.f279249d = null;
        this.f279250e = null;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void f(Context context) {
        if (this.f279249d == null) {
            this.f279249d = new FrameLayout(context);
        }
        if (this.f279250e == null) {
            this.f279250e = new FrameLayout(context);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public Bitmap g() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean g0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getContentHeight() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getContentView() {
        return this.f279250e;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public nb1.k getFullscreenImpl() {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getHeight() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public String getUserAgentString() {
        return "MiniGame";
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWebScrollX() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWebScrollY() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getWidth() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public View getWrapperView() {
        return this.f279249d;
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void k0(Runnable runnable) {
        if (runnable != null) {
            runnable.run();
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void m0(String str, String str2) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void n(String str, xa xaVar) {
        ((j6) xaVar).a(str, null);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public com.tencent.mm.plugin.appbrand.jsruntime.u r0(Class cls) {
        return null;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setAppBrandInfo(Map map) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setBackgroundColor(int i16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setFullscreenImpl(nb1.k kVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void setJsExceptionHandler(com.tencent.mm.plugin.appbrand.jsruntime.s sVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setOnScrollChangedListener(fa faVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setOnTrimListener(da daVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setVerticalScrollBarEnabled(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setWebViewLayoutListener(ca caVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setXWebKeyboardImpl(ha haVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean x() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void z0() {
    }
}
