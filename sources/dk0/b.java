package dk0;

import fi5.d;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.n;

/* loaded from: classes6.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public static final g f212072a = h.a(a.f212071d);

    public static final int a(Number number) {
        o.g(number, "<this>");
        return d.b(number.floatValue() / ((Number) ((n) f212072a).getValue()).floatValue());
    }

    public static final int b(Number number) {
        o.g(number, "<this>");
        return d.b(number.floatValue() * ((Number) ((n) f212072a).getValue()).floatValue());
    }
}
