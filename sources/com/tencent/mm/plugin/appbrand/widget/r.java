package com.tencent.mm.plugin.appbrand.widget;

import android.text.Spannable;
import android.text.TextUtils;

/* loaded from: classes12.dex */
public class r extends Spannable.Factory {

    /* renamed from: a */
    public final /* synthetic */ s f86604a;

    public r(s sVar) {
        this.f86604a = sVar;
    }

    @Override // android.text.Spannable.Factory
    public Spannable newSpannable(CharSequence charSequence) {
        Spannable spannableNewSpannable = super.newSpannable(charSequence);
        s sVar = this.f86604a;
        if (sVar.f86832e != null && !TextUtils.isEmpty(spannableNewSpannable)) {
            spannableNewSpannable.setSpan(sVar.f86832e, 0, spannableNewSpannable.length(), 18);
        }
        return spannableNewSpannable;
    }
}
