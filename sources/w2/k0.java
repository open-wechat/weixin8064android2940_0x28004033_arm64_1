package w2;

import java.util.Locale;

/* loaded from: classes11.dex */
public final class k0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final k0 f388561d = new k0();

    public k0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object it) {
        kotlin.jvm.internal.o.g(it, "it");
        Locale localeForLanguageTag = Locale.forLanguageTag((String) it);
        kotlin.jvm.internal.o.f(localeForLanguageTag, "forLanguageTag(languageTag)");
        return new d3.b(new d3.a(localeForLanguageTag));
    }
}
