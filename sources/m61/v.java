package m61;

import android.text.Spannable;
import android.text.TextUtils;

/* loaded from: classes6.dex */
public class v extends Spannable.Factory {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f302834a;

    public v(w wVar, int i16) {
        this.f302834a = i16;
    }

    @Override // android.text.Spannable.Factory
    public Spannable newSpannable(CharSequence charSequence) {
        Spannable spannableNewSpannable = super.newSpannable(charSequence);
        if (!TextUtils.isEmpty(spannableNewSpannable)) {
            spannableNewSpannable.setSpan(new u(this, this.f302834a, 17), 0, spannableNewSpannable.length(), 18);
        }
        return spannableNewSpannable;
    }
}
