package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Spannable;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public class v1 extends Spannable.Factory {

    /* renamed from: a */
    public final /* synthetic */ z1 f86432a;

    public v1(z1 z1Var) {
        this.f86432a = z1Var;
    }

    @Override // android.text.Spannable.Factory
    public Spannable newSpannable(CharSequence charSequence) {
        Spannable spannableNewSpannable = super.newSpannable(charSequence);
        z1 z1Var = this.f86432a;
        if (z1Var.A != null && !TextUtils.isEmpty(spannableNewSpannable)) {
            spannableNewSpannable.setSpan(z1Var.A, 0, spannableNewSpannable.length(), 18);
        }
        return spannableNewSpannable;
    }
}
