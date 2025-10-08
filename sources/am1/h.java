package am1;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* loaded from: classes12.dex */
public final class h implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f4353d;

    public h(l lVar) {
        this.f4353d = lVar;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        Character chV0;
        boolean z16 = false;
        if (charSequence == null || charSequence.length() == 0) {
            return charSequence;
        }
        TextView[] textViewArr = this.f4353d.f4387f;
        if (textViewArr == null) {
            kotlin.jvm.internal.o.o("charViews");
            throw null;
        }
        TextView textView = textViewArr[6];
        kotlin.jvm.internal.o.d(textView);
        CharSequence text = textView.getText();
        if (text != null && (chV0 = wk5.p0.v0(text)) != null) {
            char cCharValue = chV0.charValue();
            if ('\u4e00' <= cCharValue && cCharValue < '\u9fbc') {
                z16 = true;
            }
        }
        return z16 ? "" : charSequence;
    }
}
