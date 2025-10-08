package com.tencent.mm.plugin.webview.luggage;

import android.widget.LinearLayout;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes6.dex */
public class q0 extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e0 f172569h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(e0 e0Var, long j16, Integer num) {
        super(j16, num);
        this.f172569h = e0Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        WebViewInputFooter webViewInputFooter = this.f172569h.f172159v;
        webViewInputFooter.setVisibility(0);
        LinearLayout linearLayout = webViewInputFooter.f177129q;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        webViewInputFooter.f177131s = true;
        webViewInputFooter.f177122g = 1;
        return Integer.valueOf(webViewInputFooter.c());
    }
}
