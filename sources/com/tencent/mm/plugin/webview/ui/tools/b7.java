package com.tencent.mm.plugin.webview.ui.tools;

import android.view.MenuItem;
import android.widget.TextView;

/* loaded from: classes6.dex */
public class b7 implements tw4.l4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ a6 f173903a;

    public b7(a6 a6Var) {
        this.f173903a = a6Var;
    }

    @Override // tw4.l4
    public void a(TextView textView, MenuItem menuItem) {
        CharSequence charSequence;
        String str = ((Object) menuItem.getTitle()) + "";
        if (textView != null) {
            boolean z16 = menuItem instanceof tw4.h4;
            a6 a6Var = this.f173903a;
            if (z16 && (charSequence = ((tw4.h4) menuItem).f367658n) != null) {
                String string = charSequence.toString();
                a6Var.getClass();
                textView.setText(string);
                return;
            }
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
