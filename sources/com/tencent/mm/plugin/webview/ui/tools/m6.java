package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import android.widget.TextView;

/* loaded from: classes6.dex */
public class m6 implements tw4.l4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a6 f175627a;

    public m6(a6 a6Var) {
        this.f175627a = a6Var;
    }

    @Override // tw4.l4
    public void a(TextView textView, MenuItem menuItem) {
        String str = ((Object) menuItem.getTitle()) + "";
        if (textView != null) {
            a6 a6Var = this.f175627a;
            String str2 = (String) a6Var.f173839e.get(str);
            if (com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                textView.setText(str);
                return;
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            WebViewUI webViewUIC = a6Var.c();
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(webViewUIC, str2, textSize));
        }
    }
}
