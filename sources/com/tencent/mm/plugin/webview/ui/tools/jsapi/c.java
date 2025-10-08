package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.net.Uri;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Uri[] f174896d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f174897e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f174898f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f174899g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f174900h;

    public c(Uri[] uriArr, boolean z16, y0 y0Var, int i16, boolean z17) {
        this.f174896d = uriArr;
        this.f174897e = z16;
        this.f174898f = y0Var;
        this.f174899g = i16;
        this.f174900h = z17;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        ArrayList arrayList = new ArrayList();
        int i16 = 0;
        for (Uri uri : this.f174896d) {
            if (uri != null && com.tencent.mm.sdk.platformtools.x8.W0(uri)) {
                boolean z16 = this.f174897e;
                String str = z16 ? "choose_video" : "choose_image";
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                int i17 = i16 + 1;
                sb6.append(i16);
                String string = sb6.toString();
                com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(com.tencent.mm.vfs.z7.a("wcf://temp/wv_choose_media"));
                r6Var.H();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(string);
                sb7.append('_');
                boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                sb7.append(System.currentTimeMillis());
                com.tencent.mm.vfs.r6 r6Var2 = new com.tencent.mm.vfs.r6(r6Var, sb7.toString());
                r6Var2.k();
                String strO = r6Var2.o();
                kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                com.tencent.mm.vfs.w6.c(uri.toString(), strO);
                if (com.tencent.mm.vfs.w6.k(strO) && com.tencent.mm.vfs.w6.l(strO) > 0) {
                    WebViewJSSDKFileItem webViewJSSDKFileItemB = z16 ? com.tencent.mm.plugin.webview.model.h4.b(strO) : com.tencent.mm.plugin.webview.model.h4.d(strO);
                    com.tencent.mm.plugin.webview.model.g4.f172862b.a(webViewJSSDKFileItemB);
                    arrayList.add(webViewJSSDKFileItemB.f172704e);
                }
                i16 = i17;
            }
        }
        com.tencent.mm.sdk.platformtools.x3.h(new b(this.f174898f, this.f174899g, this.f174900h, arrayList));
    }
}
