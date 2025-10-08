package y2;

import java.util.Locale;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final c f428750a;

    public a(Locale locale, CharSequence text) {
        o.g(locale, "locale");
        o.g(text, "text");
        this.f428750a = new c(text, 0, text.length(), locale);
    }
}
