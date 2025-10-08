package j65;

import java.util.Iterator;

/* loaded from: classes7.dex */
public class e implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public final Iterable f277695d;

    /* renamed from: e, reason: collision with root package name */
    public final d f277696e;

    public e(Iterable iterable, d dVar) {
        this.f277695d = iterable;
        this.f277696e = dVar;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new f(this.f277695d.iterator(), this.f277696e);
    }
}
