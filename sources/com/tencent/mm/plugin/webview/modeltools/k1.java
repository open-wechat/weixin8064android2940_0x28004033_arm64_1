package com.tencent.mm.plugin.webview.modeltools;

import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.x2;

/* loaded from: classes3.dex */
public final class k1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l1 f173261d;

    public k1(l1 l1Var) {
        this.f173261d = l1Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        m2.j("MicroMsg.WebViewTingEntryHelper", "user click ting!", null);
        gj4.m mVar = this.f173261d.f173263a.f173806x0;
        if (!mVar.f247431i) {
            return false;
        }
        mVar.f247423a.evaluateJavascript("javascript:WeixinJSBridge._handleMessageFromWeixin(" + x2.c("onTingEntryClick", null, mVar.f247439q, mVar.f247440r) + ")", null);
        return false;
    }
}
