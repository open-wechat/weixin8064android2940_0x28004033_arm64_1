package vk5;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class a implements l {

    /* renamed from: a, reason: collision with root package name */
    public final AtomicReference f384101a;

    public a(l sequence) {
        kotlin.jvm.internal.o.g(sequence, "sequence");
        this.f384101a = new AtomicReference(sequence);
    }

    @Override // vk5.l
    public Iterator iterator() {
        l lVar = (l) this.f384101a.getAndSet(null);
        if (lVar != null) {
            return lVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
