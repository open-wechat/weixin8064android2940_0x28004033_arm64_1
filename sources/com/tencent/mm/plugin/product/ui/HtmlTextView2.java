package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.MMWebView;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;

/* loaded from: classes6.dex */
public class HtmlTextView2 extends MMWebView {
    public final com.tencent.xweb.h1 F;

    public HtmlTextView2(Context context, AttributeSet attributeSet) {
        super(a3.f181960a, attributeSet);
        this.F = new d(this);
        T0();
    }

    public final void T0() {
        setOnTouchListener(new c(this));
        setVerticalScrollBarEnabled(false);
        getSettings().F(WebSettings.LayoutAlgorithm.NARROW_COLUMNS);
        getSettings().w(ProtocolPackage.ServerEncoding);
    }

    public void setText(String str) {
        setWebViewClient(null);
        loadData(str, "text/html", ProtocolPackage.ServerEncoding);
        setWebViewClient(this.F);
    }

    public HtmlTextView2(Context context, AttributeSet attributeSet, int i16) {
        super(a3.f181960a, attributeSet, i16);
        this.F = new d(this);
        T0();
    }
}
