package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.net.Uri;
import android.util.DisplayMetrics;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import java.io.IOException;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f175029d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Uri f175030e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.vfs.r6 f175031f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f175032g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f175033h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y0 f175034i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ int f175035m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ boolean f175036n;

    public h(kotlin.jvm.internal.h0 h0Var, Uri uri, com.tencent.mm.vfs.r6 r6Var, boolean z16, boolean z17, y0 y0Var, int i16, boolean z18) {
        this.f175029d = h0Var;
        this.f175030e = uri;
        this.f175031f = r6Var;
        this.f175032g = z16;
        this.f175033h = z17;
        this.f175034i = y0Var;
        this.f175035m = i16;
        this.f175036n = z18;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        String strO;
        kotlin.jvm.internal.h0 h0Var = this.f175029d;
        boolean zB = kotlin.jvm.internal.o.b(h0Var.f292782d, this.f175030e);
        boolean z16 = this.f175032g;
        if (zB) {
            strO = this.f175031f.o();
            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
        } else {
            String str = z16 ? "capture_video" : "capture_image";
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a("wcf://temp/wv_choose_media"));
            r6Var.H();
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str);
            sb6.append('_');
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            sb6.append(System.currentTimeMillis());
            com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(r6Var, sb6.toString());
            r6Var2.k();
            String strO2 = r6Var2.o();
            kotlin.jvm.internal.o.f(strO2, "getAbsolutePath(...)");
            com.tencent.mm.vfs.w6.c(((Uri) h0Var.f292782d).toString(), strO2);
            strO = strO2;
        }
        boolean zK = com.tencent.mm.vfs.w6.k(strO);
        int i16 = this.f175035m;
        y0 y0Var = this.f175034i;
        if (!zK || com.tencent.mm.vfs.w6.l(strO) <= 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebView.ChooseMediaFromSystemHelper", "chooseFromCamera onActivityResult realFilePath(" + strO + ") invalid", null);
            com.tencent.mm.sdk.platformtools.x3.h(new f(y0Var, i16));
            return;
        }
        if (!this.f175033h && !z16) {
            DisplayMetrics displayMetrics = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDisplayMetrics();
            int iMax = Math.max(displayMetrics.heightPixels, displayMetrics.widthPixels) * 2;
            int iMin = Math.min(displayMetrics.heightPixels, displayMetrics.widthPixels) * 2;
            com.tencent.mm.plugin.appbrand.service.h4 h4Var = (com.tencent.mm.plugin.appbrand.service.h4) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.h4.class);
            ConcurrentLinkedQueue concurrentLinkedQueue = wd5.f.f391265a;
            if (iMax < 0) {
                iMax = 0;
            } else if (iMax > 4096) {
                iMax = 4096;
            }
            if (iMin < 0) {
                iMin = 0;
            } else if (iMin > 4096) {
                iMin = 4096;
            }
            String strUa = h4Var.Ua(strO, iMax, iMin, 100);
            kotlin.jvm.internal.o.f(strUa, "doCompressImageWithoutAccountRequired(...)");
            if (!(strUa.length() == 0) && com.tencent.mm.vfs.w6.k(strUa) && com.tencent.mm.vfs.w6.l(strUa) > 0) {
                strO = strUa;
            }
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemB = z16 ? com.tencent.mm.plugin.webview.model.h4.b(strO) : com.tencent.mm.plugin.webview.model.h4.d(strO);
        com.tencent.mm.plugin.webview.model.g4.f172862b.a(webViewJSSDKFileItemB);
        com.tencent.mm.sdk.platformtools.x3.h(new g(webViewJSSDKFileItemB, y0Var, i16, this.f175036n));
    }
}
