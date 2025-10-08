package j65;

import java.util.Iterator;

/* loaded from: classes10.dex */
public class l implements Iterable {

    /* renamed from: d, reason: collision with root package name */
    public final Iterable f277703d;

    /* renamed from: e, reason: collision with root package name */
    public final j f277704e;

    /* renamed from: f, reason: collision with root package name */
    public final k f277705f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f277706g;

    public l(Iterable iterable, j jVar) {
        this(iterable, jVar, null, true);
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new m(this.f277703d.iterator(), this.f277704e, this.f277705f, this.f277706g);
    }

    public l(Iterable iterable, j jVar, k kVar, boolean z16) {
        this.f277703d = iterable;
        this.f277704e = jVar;
        this.f277705f = kVar;
        this.f277706g = z16;
    }
}
