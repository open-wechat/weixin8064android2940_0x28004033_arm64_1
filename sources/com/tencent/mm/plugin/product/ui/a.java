package com.tencent.mm.plugin.product.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.v3;

/* loaded from: classes12.dex */
public class a implements v3 {

    /* renamed from: a, reason: collision with root package name */
    public volatile Spanned f144459a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f144460b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ HtmlTextView f144461c;

    public a(HtmlTextView htmlTextView, String str) {
        this.f144461c = htmlTextView;
        this.f144460b = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean a() {
        this.f144459a = Html.fromHtml(this.f144460b, null, this.f144461c.f144388d);
        return true;
    }

    @Override // com.tencent.mm.sdk.platformtools.v3
    public boolean b() {
        super/*android.widget.TextView*/.setText(this.f144459a, TextView.BufferType.SPANNABLE);
        this.f144461c.setMovementMethod(LinkMovementMethod.getInstance());
        return true;
    }

    public String toString() {
        return super.toString() + "|setText";
    }
}
