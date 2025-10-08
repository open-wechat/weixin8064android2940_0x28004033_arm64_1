package ne;

import android.graphics.Canvas;
import android.webkit.ValueCallback;
import com.tencent.mm.plugin.appbrand.jsapi.media.j6;
import com.tencent.mm.plugin.appbrand.page.ca;
import com.tencent.mm.plugin.appbrand.page.da;
import com.tencent.mm.plugin.appbrand.page.fa;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.plugin.appbrand.page.wc;
import com.tencent.mm.plugin.appbrand.page.xa;
import java.net.URL;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class r implements wc {

    /* renamed from: d, reason: collision with root package name */
    public nb1.k f310631d;

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public void A() {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean A0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void H(int i16, long j16) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public void O(Runnable runnable) {
        kotlin.jvm.internal.o.g(runnable, "runnable");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void T(URL url, String str, String str2, int i16, String str3, ValueCallback valueCallback) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void W(URL url, String str, ValueCallback valueCallback) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.t
    public void addJavascriptInterface(Object obj, String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public void d0(String script, ValueCallback valueCallback) {
        kotlin.jvm.internal.o.g(script, "script");
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public boolean e0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.c0
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public boolean g0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public int getContentHeight() {
        return getHeight();
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public nb1.k getFullscreenImpl() {
        return this.f310631d;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public String getUserAgentString() {
        return "";
    }

    @Override // ma5.a
    public boolean h0(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        return false;
    }

    @Override // zd.a
    public boolean m() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void m0(String str, String str2) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void n(String str, xa xaVar) {
        if (xaVar != null) {
            ((j6) xaVar).a(str, null);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public boolean q() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.wc
    public boolean s0() {
        return false;
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setAppBrandInfo(Map map) {
    }

    @Override // com.tencent.mm.plugin.appbrand.page.za
    public void setFullscreenImpl(nb1.k kVar) {
        this.f310631d = kVar;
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
    public void z0() {
    }
}
