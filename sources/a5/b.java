package a5;

import java.util.ArrayDeque;
import java.util.Collection;

/* loaded from: classes11.dex */
public final class b implements a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayDeque f1008a;

    /* renamed from: b, reason: collision with root package name */
    public final int f1009b;

    public b(int i16) {
        this.f1009b = i16;
        this.f1008a = new ArrayDeque(i16 > 10 ? 10 : i16);
    }

    @Override // a5.a
    public void a(n item) {
        kotlin.jvm.internal.o.g(item, "item");
        while (true) {
            ArrayDeque arrayDeque = this.f1008a;
            if (arrayDeque.size() < this.f1009b) {
                arrayDeque.offerLast(item);
                return;
            }
            arrayDeque.pollFirst();
        }
    }

    @Override // a5.a
    public Collection getItems() {
        return this.f1008a;
    }

    @Override // a5.a
    public boolean isEmpty() {
        return ((ArrayDeque) getItems()).isEmpty();
    }
}
