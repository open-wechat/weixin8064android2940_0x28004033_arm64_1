package gn;

import android.os.Bundle;
import android.text.SpannableString;
import java.lang.ref.WeakReference;
import java.util.Map;
import p53.b1;
import wk5.n0;

/* loaded from: classes.dex */
public final class p implements b1 {
    @Override // p53.b1
    public CharSequence Q9(Map values, String head, Bundle params, WeakReference ui6, WeakReference holdTextView) {
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(head, "head");
        kotlin.jvm.internal.o.g(params, "params");
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(holdTextView, "holdTextView");
        String str = (String) values.get(head.concat(".title"));
        String str2 = (String) values.get(head.concat(".talker"));
        SpannableString spannableString = new SpannableString(str);
        if (!(str == null || n0.K(str))) {
            spannableString.setSpan(new o(ui6, str2), 0, str.length(), 17);
        }
        return spannableString;
    }
}
