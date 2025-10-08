package x2;

import android.text.Spanned;

/* loaded from: classes12.dex */
public abstract class k {
    public static final boolean a(Spanned spanned, Class clazz) {
        kotlin.jvm.internal.o.g(spanned, "<this>");
        kotlin.jvm.internal.o.g(clazz, "clazz");
        return spanned.nextSpanTransition(-1, spanned.length(), clazz) != spanned.length();
    }
}
