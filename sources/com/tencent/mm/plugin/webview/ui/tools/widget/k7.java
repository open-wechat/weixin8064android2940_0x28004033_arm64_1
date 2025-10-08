package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public class k7 implements View.OnFocusChangeListener {

    /* renamed from: d */
    public final /* synthetic */ WebViewSearchContentInputFooter f177212d;

    public k7(WebViewSearchContentInputFooter webViewSearchContentInputFooter) {
        this.f177212d = webViewSearchContentInputFooter;
    }

    @Override // android.view.View.OnFocusChangeListener
    public void onFocusChange(View view, boolean z16) {
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = this.f177212d;
        if (!z16 && webViewSearchContentInputFooter.f176921m != null) {
            Context context = view.getContext();
            if (context instanceof MMActivity) {
                ((MMActivity) context).hideVKB(webViewSearchContentInputFooter.f176916e);
            }
        }
        webViewSearchContentInputFooter.f176915d.setSelected(z16);
    }
}
