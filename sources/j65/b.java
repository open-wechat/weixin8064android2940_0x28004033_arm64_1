package j65;

import java.util.Iterator;

/* loaded from: classes10.dex */
public class b implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public final Iterable f277688d;

    /* renamed from: e, reason: collision with root package name */
    public final a f277689e;

    public b(Iterable iterable, a aVar) {
        this.f277688d = iterable;
        this.f277689e = aVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new c(this.f277688d.iterator(), this.f277689e);
    }
}
