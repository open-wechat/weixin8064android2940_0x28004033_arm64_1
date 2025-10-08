package nr2;

import java.util.function.Predicate;

/* loaded from: classes12.dex */
public final class x implements Predicate {

    /* renamed from: a */
    public final /* synthetic */ r0 f313526a;

    public x(r0 r0Var) {
        this.f313526a = r0Var;
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        oh5.l it = (oh5.l) obj;
        kotlin.jvm.internal.o.g(it, "it");
        return kotlin.jvm.internal.o.b(it.f319907d, this.f313526a);
    }
}
