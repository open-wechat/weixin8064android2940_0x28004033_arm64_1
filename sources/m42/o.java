package m42;

import java.util.function.BiConsumer;

/* loaded from: classes9.dex */
public final class o implements BiConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f302367a;

    public o(q qVar) {
        this.f302367a = qVar;
    }

    @Override // java.util.function.BiConsumer
    public void accept(Object obj, Object obj2) {
        String key = (String) obj;
        Integer value = (Integer) obj2;
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        this.f302367a.f302377e.put(key, value);
    }
}
