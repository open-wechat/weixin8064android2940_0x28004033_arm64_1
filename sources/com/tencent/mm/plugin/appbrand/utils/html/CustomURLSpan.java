package com.tencent.mm.plugin.appbrand.utils.html;

import android.text.TextPaint;
import android.text.style.URLSpan;
import android.view.View;
import bd1.c;

/* loaded from: classes12.dex */
public class CustomURLSpan extends URLSpan {

    /* renamed from: d, reason: collision with root package name */
    public final String f85218d;

    /* renamed from: e, reason: collision with root package name */
    public final c f85219e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f85220f;

    public CustomURLSpan(String str, c cVar, boolean z16) {
        super(str);
        this.f85218d = str;
        this.f85219e = cVar;
        this.f85220f = z16;
    }

    @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
    public void onClick(View view) {
        c cVar = this.f85219e;
        if (cVar == null) {
            return;
        }
        cVar.a(this.f85218d);
    }

    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
    public void updateDrawState(TextPaint textPaint) {
        super.updateDrawState(textPaint);
        textPaint.setUnderlineText(this.f85220f);
    }
}
