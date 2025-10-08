package le1;

import android.text.Spannable;

/* loaded from: classes6.dex */
public final class m extends Spannable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public final int f297968a;

    public m(int i16) {
        this.f297968a = i16;
    }

    @Override // android.text.Spannable.Factory
    public Spannable newSpannable(CharSequence charSequence) {
        Spannable spannableNewSpannable = super.newSpannable(charSequence);
        if (spannableNewSpannable == null) {
            return null;
        }
        spannableNewSpannable.setSpan(new l(this.f297968a), 0, spannableNewSpannable.length(), 18);
        return spannableNewSpannable;
    }
}
