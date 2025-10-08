package g00;

import java.lang.ref.WeakReference;
import java.util.function.Predicate;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class j implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i00.a f234509a;

    public j(i00.a aVar) {
        this.f234509a = aVar;
    }

    @Override // java.util.function.Predicate
    public boolean test(Object obj) {
        WeakReference it = (WeakReference) obj;
        o.g(it, "it");
        return o.b(it.get(), this.f234509a);
    }
}
