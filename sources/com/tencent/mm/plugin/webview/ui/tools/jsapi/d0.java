package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;

/* loaded from: classes.dex */
public final class d0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.j f174926d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174927e;

    public d0(gj4.j jVar, gj4.y2 y2Var) {
        this.f174926d = jVar;
        this.f174927e = y2Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        String string = bundle.getString("ret", "fail");
        gj4.j jVar = this.f174926d;
        gj4.g gVar = jVar.f247399d;
        gj4.y2 y2Var = this.f174927e;
        gVar.c(y2Var.f247558c, y2Var.f247564i + ':' + string, null);
        if (bundle.getInt("closeWindow", 0) == 1) {
            Context context = jVar.f247396a;
            if (context instanceof WebViewUI) {
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
                ((WebViewUI) context).finish();
            }
        }
    }
}
