package qj1;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.h1;
import o02.h;
import wq4.am;

/* loaded from: classes6.dex */
public class c extends h1 {
    public c(am amVar, g gVar) {
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        m2.j("MicroMsg.Box.BoxWebChromeClient", "shouldOverrideUrlLoading %s", str);
        return this instanceof h;
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        m2.j("MicroMsg.Box.BoxWebChromeClient", "onPageFinished %s  %d", str, Long.valueOf(Thread.currentThread().getId()));
    }

    @Override // com.tencent.xweb.h1
    public void p(WebView webView, String str, Bitmap bitmap) {
        m2.j("MicroMsg.Box.BoxWebChromeClient", "onPageStarted %s %d", str, Long.valueOf(Thread.currentThread().getId()));
    }
}
