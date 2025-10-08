package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.view.MenuItem;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes6.dex */
public final class y implements tw4.l4 {

    /* renamed from: a */
    public final /* synthetic */ d0 f177434a;

    public y(d0 d0Var) {
        this.f177434a = d0Var;
    }

    @Override // tw4.l4
    public final void a(TextView textView, MenuItem menuItem) {
        CharSequence charSequence;
        String str = ((Object) menuItem.getTitle()) + "";
        if (textView != null) {
            boolean z16 = menuItem instanceof tw4.h4;
            d0 d0Var = this.f177434a;
            if (z16 && (charSequence = ((tw4.h4) menuItem).f367658n) != null) {
                String string = charSequence.toString();
                d0Var.getClass();
                textView.setText(string);
                return;
            }
            String str2 = (String) d0Var.f176987c.get(str);
            if (x8.K0(str2)) {
                textView.setText(str);
                return;
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            Context contextD = d0Var.d();
            float textSize = textView.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(contextD, str2, textSize));
        }
    }
}
