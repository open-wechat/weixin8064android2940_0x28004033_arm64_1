package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class fb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ gj4.j f175977d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fb(gj4.j jVar) {
        super(1);
        this.f175977d = jVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String sourUserName = (String) obj;
        kotlin.jvm.internal.o.g(sourUserName, "sourUserName");
        HashMap mapE = ib.e(ib.f176126d, ib.f176127e);
        mapE.put("sourUserName", sourUserName);
        gj4.j jVar = this.f175977d;
        Context context = jVar.f247396a;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        ((WebViewUI) context).C1.g0().i("sendAppMessage", true);
        Context context2 = jVar.f247396a;
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.plugin.webview.ui.tools.WebViewUI");
        ((WebViewUI) context2).C1.g0().h0(mapE, 4);
        return oh5.f0.f319900a;
    }
}
