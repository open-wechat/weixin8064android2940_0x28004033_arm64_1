package oj3;

import java.util.function.Predicate;
import kotlin.jvm.internal.o;

/* loaded from: classes9.dex */
public final class a implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public static final a f320253a = new a();

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        c75.c it = (c75.c) obj;
        o.g(it, "it");
        return it.h() == 2;
    }
}
