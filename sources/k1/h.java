package k1;

import java.util.List;
import java.util.ListIterator;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class h implements ListIterator, ei5.a {

    /* renamed from: d, reason: collision with root package name */
    public final List f285538d;

    /* renamed from: e, reason: collision with root package name */
    public int f285539e;

    public h(List list, int i16) {
        o.g(list, "list");
        this.f285538d = list;
        this.f285539e = i16;
    }

    @Override // java.util.ListIterator
    public void add(Object obj) {
        this.f285538d.add(this.f285539e, obj);
        this.f285539e++;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public boolean hasNext() {
        return this.f285539e < this.f285538d.size();
    }

    @Override // java.util.ListIterator
    public boolean hasPrevious() {
        return this.f285539e > 0;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public Object next() {
        int i16 = this.f285539e;
        this.f285539e = i16 + 1;
        return this.f285538d.get(i16);
    }

    @Override // java.util.ListIterator
    public int nextIndex() {
        return this.f285539e;
    }

    @Override // java.util.ListIterator
    public Object previous() {
        int i16 = this.f285539e - 1;
        this.f285539e = i16;
        return this.f285538d.get(i16);
    }

    @Override // java.util.ListIterator
    public int previousIndex() {
        return this.f285539e - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public void remove() {
        int i16 = this.f285539e - 1;
        this.f285539e = i16;
        this.f285538d.remove(i16);
    }

    @Override // java.util.ListIterator
    public void set(Object obj) {
        this.f285538d.set(this.f285539e, obj);
    }
}
