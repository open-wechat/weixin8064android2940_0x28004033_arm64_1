package nt1;

import android.text.SpannableString;
import java.util.Comparator;

/* loaded from: classes3.dex */
public final class j implements Comparator {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CharSequence f314594d;

    public j(CharSequence charSequence) {
        this.f314594d = charSequence;
    }

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        SpannableString spannableString = (SpannableString) this.f314594d;
        return spannableString.getSpanStart((y45.n) obj) - spannableString.getSpanStart((y45.n) obj2);
    }
}
