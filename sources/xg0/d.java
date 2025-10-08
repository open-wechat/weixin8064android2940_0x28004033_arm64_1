package xg0;

import android.text.SpannableStringBuilder;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class d extends SpannableStringBuilder {

    /* renamed from: d, reason: collision with root package name */
    public Object f423324d;

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public String toString() {
        if (this.f423324d == null) {
            String string = super.toString();
            o.f(string, "toString(...)");
            return string;
        }
        return super.toString() + '_' + this.f423324d;
    }
}
