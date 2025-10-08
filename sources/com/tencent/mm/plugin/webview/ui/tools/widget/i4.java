package com.tencent.mm.plugin.webview.ui.tools.widget;

import com.tencent.mm.plugin.webview.util.WebViewControllerPreloadMrg;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f177108d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n4 f177109e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(String str, n4 n4Var) {
        super(0);
        this.f177108d = str;
        this.f177109e = n4Var;
    }

    @Override // di5.a
    public Object invoke() {
        WebViewControllerPreloadMrg webViewControllerPreloadMrg = WebViewControllerPreloadMrg.f177542a;
        n4 n4Var = this.f177109e;
        boolean z16 = n4Var.f177282f.f177021c;
        webViewControllerPreloadMrg.getClass();
        String url = this.f177108d;
        kotlin.jvm.internal.o.g(url, "url");
        ConcurrentHashMap concurrentHashMap = WebViewControllerPreloadMrg.f177544c;
        l6 l6Var = z16 ? (l6) concurrentHashMap.get(url) : (l6) concurrentHashMap.remove(url);
        if (l6Var != null) {
            return l6Var;
        }
        com.tencent.mm.plugin.webview.core.q0 q0Var = n4Var.G;
        kotlin.jvm.internal.o.d(q0Var);
        return new l6(new WeakReference(q0Var));
    }
}
