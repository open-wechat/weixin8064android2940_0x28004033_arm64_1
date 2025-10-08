package d81;

import android.graphics.Bitmap;
import com.tencent.xweb.WebView;
import com.tencent.xweb.h1;
import com.tencent.xweb.w0;
import com.tencent.xweb.x0;

/* loaded from: classes6.dex */
public final class l extends h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f208954a;

    public l(n nVar) {
        this.f208954a = nVar;
    }

    @Override // com.tencent.xweb.h1
    public void n(WebView webView, String str) {
        this.f208954a.m();
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        this.f208954a.m();
    }

    @Override // com.tencent.xweb.h1
    public void p(WebView webView, String str, Bitmap bitmap) {
        this.f208954a.getClass();
    }

    @Override // com.tencent.xweb.h1
    public void q(WebView webView, int i16, String str, String str2) {
        this.f208954a.f0(str2, i16, str);
    }

    @Override // com.tencent.xweb.h1
    public void r(WebView webView, x0 x0Var, w0 w0Var) {
        if (w0Var == null) {
            return;
        }
        String url = webView != null ? webView.getUrl() : null;
        int iB = w0Var.b();
        CharSequence charSequenceA = w0Var.a();
        this.f208954a.f0(url, iB, charSequenceA != null ? charSequenceA.toString() : null);
    }
}
