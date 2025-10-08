package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.ui.oj;

/* loaded from: classes6.dex */
public final class q3 {

    /* renamed from: d, reason: collision with root package name */
    public static final p3 f176610d = new p3(null);

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f176611e = oh5.h.a(n3.f175790d);

    /* renamed from: f, reason: collision with root package name */
    public static final oh5.g f176612f = oh5.h.a(m3.f175622d);

    /* renamed from: g, reason: collision with root package name */
    public static final oh5.g f176613g = oh5.h.a(o3.f176561d);

    /* renamed from: a, reason: collision with root package name */
    public final WebViewUI f176614a;

    /* renamed from: b, reason: collision with root package name */
    public final i3 f176615b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f176616c;

    public q3(WebViewUI webViewUI) {
        boolean z16;
        boolean z17;
        boolean zW;
        kotlin.jvm.internal.o.g(webViewUI, "webViewUI");
        this.f176614a = webViewUI;
        i3 i3Var = new i3(false, false, false, false, false, 31, null);
        this.f176615b = i3Var;
        Intent intent = webViewUI.getIntent();
        int intExtra = intent.getIntExtra("immersiveUIStyle", 0);
        int intExtra2 = intent.getIntExtra("immersiveVideoStyle", 0);
        boolean z18 = true;
        if (intExtra == 1 || intExtra2 == 1) {
            i3Var.f174776a = intExtra == 1;
            i3Var.f174778c = intExtra2 == 1;
            a(intent.getIntExtra("immersivePageBgIsDark", -1));
            return;
        }
        String strT7 = webViewUI.t7();
        kotlin.jvm.internal.o.f(strT7, "<get-rawUrl>(...)");
        try {
            Uri uri = Uri.parse(strT7);
            boolean zA = f176610d.a(strT7, intent);
            if (zA) {
                i3Var.f174780e = true;
            }
            boolean z19 = vk4.i.l(strT7) && intent.getIntExtra(com.tencent.mm.ui.x2.f199141j, -1) == 8;
            if (!((Boolean) ((oh5.n) f176612f).getValue()).booleanValue()) {
                String host = uri.getHost();
                if (!(host != null && (kotlin.jvm.internal.o.b(host, "support.weixin.qq.com") || kotlin.jvm.internal.o.b(host, "szsupport.weixin.qq.com") || kotlin.jvm.internal.o.b(host, "mlsupport.weixin.qq.com") || kotlin.jvm.internal.o.b(host, "hksupport.weixin.qq.com") || kotlin.jvm.internal.o.b(host, "support.wechat.com"))) && !z19 && !zA) {
                    return;
                }
            }
            if (!zA) {
                String queryParameter = uri.getQueryParameter("immersiveUIStyle");
                z16 = kotlin.jvm.internal.o.b(queryParameter == null ? "" : queryParameter, "1");
            }
            i3Var.f174776a = z16;
            boolean z26 = z19 && z16;
            if (!zA && !z26) {
                z18 = false;
            }
            i3Var.f174779d = z18;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewActionBarHelper", "initParamsFromUrl isMpPic: " + z19 + ", isMpPicImmersive: " + z26 + ", immersiveStyle: " + i3Var.f174776a + ", hideWebViewTitle: " + i3Var.f174779d + "  shouldShowFullScreen: " + zA, null);
            if (com.tencent.mm.sdk.platformtools.x8.K0(uri.getQueryParameter("immersiveUIStyle"))) {
                String path = uri.getPath();
                if (path != null && ((Boolean) ((oh5.n) f176613g).getValue()).booleanValue()) {
                    z17 = true;
                    zW = wk5.i0.w(path, "/cgi-bin/mmsupport-bin/showredpacket", true);
                } else {
                    zW = false;
                    z17 = true;
                }
                if (zW) {
                    i3Var.f174776a = z17;
                    a(-1);
                    String string = uri.buildUpon().appendQueryParameter("immersiveUIStyle", "1").appendQueryParameter("immersivePageBgIsDark", "2").build().toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    webViewUI.getIntent().putExtra("rawUrl", string);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewActionBarHelper", "initParamsFromUrl appendQueryParameter rawUrl = ".concat(string), null);
                    return;
                }
            }
            if (z19) {
                a(1);
            } else {
                String queryParameter2 = uri.getQueryParameter("immersivePageBgIsDark");
                if (queryParameter2 == null || wk5.n0.K(queryParameter2)) {
                    a(-1);
                } else {
                    a(com.tencent.mm.sdk.platformtools.x8.D1(queryParameter2, 0));
                }
            }
            String queryParameter3 = uri.getQueryParameter("hideShareOption");
            if (queryParameter3 != null && queryParameter3.hashCode() == 49 && queryParameter3.equals("1")) {
                webViewUI.getIntent().putExtra("showShare", false);
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebViewActionBarHelper", e16, "", null);
        }
    }

    public final void a(int i16) {
        i3 i3Var = this.f176615b;
        if (i16 == 0) {
            i3Var.f174777b = false;
        } else if (i16 != 1) {
            i3Var.f174777b = oj.C();
        } else {
            i3Var.f174777b = true;
        }
    }
}
