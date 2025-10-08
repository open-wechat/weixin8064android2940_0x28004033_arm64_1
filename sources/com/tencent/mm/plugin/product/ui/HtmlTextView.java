package com.tencent.mm.plugin.product.ui;

import android.content.Context;
import android.text.Html;
import android.util.AttributeSet;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class HtmlTextView extends TextView {

    /* renamed from: d, reason: collision with root package name */
    public final Html.TagHandler f144388d;

    public HtmlTextView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f144388d = new b(this);
    }

    public void setText(String str) {
        rg0.j1.e().g(new a(this, str));
    }

    public HtmlTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f144388d = new b(this);
    }
}
