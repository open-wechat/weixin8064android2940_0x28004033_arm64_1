package fk;

import java.util.Collection;
import java.util.Iterator;
import java.util.Queue;

/* loaded from: classes8.dex */
public final class p0 implements Queue {

    /* renamed from: d, reason: collision with root package name */
    public final Queue f230062d;

    /* renamed from: e, reason: collision with root package name */
    public int f230063e;

    public p0(Queue q16) {
        kotlin.jvm.internal.o.g(q16, "q");
        this.f230062d = q16;
        this.f230063e = -1;
    }

    @Override // java.util.Queue, java.util.Collection
    public boolean add(Object obj) {
        return this.f230062d.add(obj);
    }

    @Override // java.util.Collection
    public boolean addAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return this.f230062d.addAll(elements);
    }

    @Override // java.util.Collection
    public void clear() {
        this.f230062d.clear();
    }

    @Override // java.util.Collection
    public boolean contains(Object obj) {
        return this.f230062d.contains(obj);
    }

    @Override // java.util.Collection
    public boolean containsAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return this.f230062d.containsAll(elements);
    }

    public final void d(Queue anotherQueue, boolean z16) {
        kotlin.jvm.internal.o.g(anotherQueue, "anotherQueue");
        Queue queue = this.f230062d;
        int size = z16 ? this.f230063e : queue.size();
        this.f230063e = -1;
        int i16 = 0;
        int i17 = 0;
        for (Object obj : queue) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (i17 <= size) {
                anotherQueue.offer(obj);
            }
            i17 = i18;
        }
        if (size < 0) {
            return;
        }
        while (true) {
            queue.poll();
            if (i16 == size) {
                return;
            } else {
                i16++;
            }
        }
    }

    @Override // java.util.Queue
    public Object element() {
        return this.f230062d.element();
    }

    @Override // java.util.Collection
    public boolean isEmpty() {
        return this.f230062d.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        return this.f230062d.iterator();
    }

    @Override // java.util.Queue
    public boolean offer(Object obj) {
        return this.f230062d.offer(obj);
    }

    @Override // java.util.Queue
    public Object peek() {
        return this.f230062d.peek();
    }

    @Override // java.util.Queue
    public Object poll() {
        return this.f230062d.poll();
    }

    @Override // java.util.Queue
    public Object remove() {
        return this.f230062d.remove();
    }

    @Override // java.util.Collection
    public boolean removeAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return this.f230062d.removeAll(elements);
    }

    @Override // java.util.Collection
    public boolean retainAll(Collection elements) {
        kotlin.jvm.internal.o.g(elements, "elements");
        return this.f230062d.retainAll(elements);
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f230062d.size();
    }

    @Override // java.util.Collection
    public Object[] toArray() {
        return kotlin.jvm.internal.h.a(this);
    }

    @Override // java.util.Collection
    public boolean remove(Object obj) {
        return this.f230062d.remove(obj);
    }

    @Override // java.util.Collection
    public Object[] toArray(Object[] array) {
        kotlin.jvm.internal.o.g(array, "array");
        return kotlin.jvm.internal.h.b(this, array);
    }
}
