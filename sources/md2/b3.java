package md2;

import android.text.InputFilter;
import android.text.Spanned;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class b3 implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Pattern f303967d;

    public b3(Pattern pattern) {
        this.f303967d = pattern;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        if (this.f303967d.matcher(charSequence).find()) {
            return "";
        }
        return null;
    }
}
