package am1;

import android.text.InputFilter;
import android.text.Spanned;
import android.widget.TextView;

/* loaded from: classes12.dex */
public final class e implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f4335d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4336e;

    public e(l lVar, int i16) {
        this.f4335d = lVar;
        this.f4336e = i16;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        Character chV0;
        boolean z16 = false;
        if (!(charSequence == null || charSequence.length() == 0)) {
            char cU0 = wk5.p0.u0(charSequence);
            if ('\u4e00' <= cU0 && cU0 < '\u9fbc') {
                l lVar = this.f4335d;
                TextView[] textViewArr = lVar.f4387f;
                if (textViewArr == null) {
                    kotlin.jvm.internal.o.o("charViews");
                    throw null;
                }
                TextView textView = textViewArr[7];
                kotlin.jvm.internal.o.d(textView);
                CharSequence text = textView.getText();
                if (text != null && (chV0 = wk5.p0.v0(text)) != null) {
                    char cCharValue = chV0.charValue();
                    if ('\u4e00' <= cCharValue && cCharValue < '\u9fbc') {
                        z16 = true;
                    }
                }
                if (z16) {
                    TextView[] textViewArr2 = lVar.f4387f;
                    if (textViewArr2 == null) {
                        kotlin.jvm.internal.o.o("charViews");
                        throw null;
                    }
                    TextView textView2 = textViewArr2[this.f4336e];
                    kotlin.jvm.internal.o.d(textView2);
                    return textView2.getText();
                }
            }
        }
        return charSequence;
    }
}
