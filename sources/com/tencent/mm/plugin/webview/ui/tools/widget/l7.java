package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public class l7 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ WebViewSearchContentInputFooter f177228d;

    public l7(WebViewSearchContentInputFooter webViewSearchContentInputFooter) {
        this.f177228d = webViewSearchContentInputFooter;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        WebViewSearchContentInputFooter webViewSearchContentInputFooter = this.f177228d;
        n7 n7Var = webViewSearchContentInputFooter.f176921m;
        if (n7Var != null) {
            n7Var.a(webViewSearchContentInputFooter, charSequence == null ? "" : charSequence.toString());
        }
    }
}
