package h62;

import java.util.function.Predicate;
import wq4.a15;
import wq4.yj1;

/* loaded from: classes3.dex */
public final class o implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ yj1 f259289a;

    public o(yj1 yj1Var) {
        this.f259289a = yj1Var;
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        a15 it = (a15) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return kotlin.jvm.internal.o.b(it.getString(5), this.f259289a.f415273d);
    }
}
