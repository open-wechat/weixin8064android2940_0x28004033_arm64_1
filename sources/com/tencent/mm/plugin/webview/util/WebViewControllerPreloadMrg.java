package com.tencent.mm.plugin.webview.util;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.webview.core.d3;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.ui.tools.widget.l6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.xweb.WebView;
import com.tencent.xweb.s0;
import gj4.m;
import ij4.b;
import is4.a;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/webview/util/WebViewControllerPreloadMrg;", "", "<init>", "()V", "webview-sdk_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class WebViewControllerPreloadMrg {

    /* renamed from: a */
    public static final WebViewControllerPreloadMrg f177542a = new WebViewControllerPreloadMrg();

    /* renamed from: b */
    public static final ConcurrentHashMap f177543b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f177544c = new ConcurrentHashMap();

    private WebViewControllerPreloadMrg() {
    }

    public static void a(WebViewControllerPreloadMrg webViewControllerPreloadMrg, final String url, final q0 controller, boolean z16, int i16, int i17, int i18, boolean z17, int i19, Object obj) {
        if ((i19 & 4) != 0) {
            z16 = true;
        }
        if ((i19 & 8) != 0) {
            i16 = -1;
        }
        if ((i19 & 16) != 0) {
            i17 = -1;
        }
        if ((i19 & 32) != 0) {
            i18 = 80;
        }
        if ((i19 & 64) != 0) {
            z17 = true;
        }
        synchronized (webViewControllerPreloadMrg) {
            o.g(url, "url");
            o.g(controller, "controller");
            if (!webViewControllerPreloadMrg.c(url)) {
                m2.s("MicroMsg.WebViewControllerPreloadMrg", "addToCache, url=" + url + " has cached!", null);
                return;
            }
            m2.j("MicroMsg.WebViewControllerPreloadMrg", "addToCache ".concat(url), null);
            ConcurrentHashMap concurrentHashMap = f177543b;
            controller.L = z17;
            if (WebView.J0()) {
                Context activityContextIfHas = controller.f171880a.getActivityContextIfHas();
                if (activityContextIfHas instanceof Activity) {
                    View decorView = ((Activity) activityContextIfHas).getWindow().getDecorView();
                    ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
                    if (viewGroup != null) {
                        FrameLayout frameLayout = new FrameLayout(activityContextIfHas);
                        frameLayout.setVisibility(4);
                        frameLayout.addView(controller.f171880a);
                        viewGroup.addView(frameLayout, 0);
                    }
                }
            }
            if (i16 <= 0) {
                i16 = a.B(controller.f171880a.getContext());
            }
            int iK = a.k(controller.f171880a.getContext());
            if (i17 <= 0) {
                i17 = z16 ? (int) (iK * 0.75d) : iK;
            }
            controller.f171880a.setWebContentsSize(i16, i17);
            controller.f171880a.setWebChromeClient(new s0() { // from class: com.tencent.mm.plugin.webview.util.WebViewControllerPreloadMrg$addToCache$1$2
                @Override // com.tencent.xweb.s0
                public void o(WebView webView, String str) {
                    controller.f171910p = str;
                }
            });
            b bVar = controller.f171902l;
            bVar.f270534b = z16;
            bVar.f270546n = true;
            controller.E(new d3() { // from class: com.tencent.mm.plugin.webview.util.WebViewControllerPreloadMrg$addToCache$1$3
                @Override // com.tencent.mm.plugin.webview.core.d3
                public void e() {
                    q0 q0Var = controller;
                    try {
                        l6 l6Var = new l6(new WeakReference(q0Var));
                        WebViewControllerPreloadMrg.f177544c.put(url, l6Var);
                        m mVarG0 = q0Var.g0();
                        if (mVarG0 != null) {
                            mVarG0.f247436n = l6Var;
                        }
                        q0Var.e0().Re(l6Var, q0Var.V());
                    } catch (Throwable th6) {
                        m2.n("MicroMsg.WebViewControllerPreloadMrg", th6, "addToCache exception", new Object[0]);
                    }
                    q0Var.M0(this);
                }
            });
            controller.q0();
            Intent intent = new Intent();
            intent.putExtra("rawUrl", url);
            intent.putExtra("useJs", true);
            intent.putExtra("geta8key_scene", i18);
            controller.j(intent);
            concurrentHashMap.put(url, controller);
        }
    }

    public final synchronized int b() {
        int size;
        LinkedList<String> linkedList = new LinkedList();
        for (Map.Entry entry : f177543b.entrySet()) {
            String str = (String) entry.getKey();
            q0 q0Var = (q0) entry.getValue();
            boolean z16 = false;
            if (q0Var != null && !q0Var.f171879J) {
                z16 = true;
            }
            if (z16 && q0Var.L) {
                q0Var.f171880a.destroy();
                q0Var.D0();
                linkedList.add(str);
                m2.j("MicroMsg.WebViewControllerPreloadMrg", "destroy " + str, null);
            }
        }
        size = f177543b.size();
        for (String str2 : linkedList) {
            f177544c.remove(str2);
            f177543b.remove(str2);
        }
        return size;
    }

    public final boolean c(String url) {
        o.g(url, "url");
        ConcurrentHashMap concurrentHashMap = f177543b;
        if (concurrentHashMap.size() <= 2) {
            return concurrentHashMap.get(url) == null;
        }
        m2.s("MicroMsg.WebViewControllerPreloadMrg", "shouldPreload, do not cache more than 2 WebViewController!!!", null);
        return false;
    }
}
