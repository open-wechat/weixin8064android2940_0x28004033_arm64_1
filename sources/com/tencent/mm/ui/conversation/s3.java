package com.tencent.mm.ui.conversation;

import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import com.tencent.mm.ui.base.NoMeasuredTextView;

/* loaded from: classes7.dex */
public class s3 implements tw4.w8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f195198a;

    public s3(r3 r3Var) {
        this.f195198a = r3Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [java.lang.CharSequence] */
    @Override // tw4.w8
    public CharSequence a(NoMeasuredTextView noMeasuredTextView, CharSequence charSequence, String str, int i16, int i17) {
        CharSequence charSequenceEllipsize;
        String str2;
        String str3 = str;
        float textSize = noMeasuredTextView.getPaint().getTextSize();
        r3 r3Var = this.f195198a;
        int iB = is4.a.b(r3Var.f195897h, i17);
        float f16 = iB;
        noMeasuredTextView.getPaint().setTextSize(f16);
        float fMeasureText = noMeasuredTextView.getPaint().measureText(" " + str3);
        noMeasuredTextView.getPaint().setTextSize(textSize);
        int measuredWidth = (noMeasuredTextView.getMeasuredWidth() - noMeasuredTextView.getCompoundPaddingRight()) - noMeasuredTextView.getCompoundPaddingLeft();
        double d16 = measuredWidth;
        if (fMeasureText >= 0.6d * d16) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequence, noMeasuredTextView.getPaint(), (float) (d16 * 0.4d), TextUtils.TruncateAt.END);
            float fMeasureText2 = noMeasuredTextView.getPaint().measureText(charSequenceEllipsize.toString());
            noMeasuredTextView.getPaint().setTextSize(f16);
            ?? Ellipsize = TextUtils.ellipsize(str3, noMeasuredTextView.getPaint(), (measuredWidth - fMeasureText2) - 20.0f, TextUtils.TruncateAt.END);
            noMeasuredTextView.getPaint().setTextSize(textSize);
            str2 = Ellipsize;
        } else {
            charSequenceEllipsize = TextUtils.ellipsize(charSequence, noMeasuredTextView.getPaint(), measuredWidth - fMeasureText, TextUtils.TruncateAt.END);
            str2 = str3;
        }
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        ((w90.e) xVar).getClass();
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(r3Var.f195897h, ((Object) charSequenceEllipsize) + " " + ((Object) str2));
        ColorStateList colorStateListE = is4.a.e(r3Var.f195897h, i16);
        spannableStringI.setSpan(new TextAppearanceSpan(null, 0, iB, colorStateListE, colorStateListE), charSequenceEllipsize.length() + 1, charSequenceEllipsize.length() + 1 + str2.length(), 33);
        return spannableStringI;
    }
}
