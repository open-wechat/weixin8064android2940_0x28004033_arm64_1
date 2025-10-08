package ox0;

import android.content.res.ColorStateList;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.TextAppearanceSpan;
import android.widget.TextView;

/* loaded from: classes4.dex */
public class d2 implements tw4.n {
    public d2(i2 i2Var) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.CharSequence] */
    @Override // tw4.n
    public CharSequence a(TextView textView, CharSequence charSequence, String str, int i16, int i17) {
        CharSequence charSequenceEllipsize;
        String strEllipsize;
        float fMeasureText = textView.getPaint().measureText(" " + str);
        int measuredWidth = (textView.getMeasuredWidth() - textView.getCompoundPaddingRight()) - textView.getCompoundPaddingLeft();
        double d16 = (double) measuredWidth;
        if (fMeasureText >= 0.6d * d16) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequence, textView.getPaint(), (float) (d16 * 0.4d), TextUtils.TruncateAt.END);
            strEllipsize = TextUtils.ellipsize(str, textView.getPaint(), (measuredWidth - textView.getPaint().measureText(charSequenceEllipsize.toString())) - 20.0f, TextUtils.TruncateAt.END);
        } else {
            charSequenceEllipsize = TextUtils.ellipsize(charSequence, textView.getPaint(), measuredWidth - fMeasureText, TextUtils.TruncateAt.END);
            strEllipsize = str;
        }
        SpannableString spannableStringI = com.tencent.mm.pluginsdk.ui.span.a0.i(textView.getContext(), ((Object) charSequenceEllipsize) + " " + ((Object) strEllipsize));
        ColorStateList colorStateListE = is4.a.e(textView.getContext(), i16);
        spannableStringI.setSpan(new TextAppearanceSpan(null, 0, i17, colorStateListE, colorStateListE), charSequenceEllipsize.length() + 1, charSequenceEllipsize.length() + 1 + strEllipsize.length(), 33);
        return spannableStringI;
    }
}
