package j65;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes10.dex */
public class i implements Iterable {

    /* renamed from: e, reason: collision with root package name */
    public static final h f277701e = new h(null);

    /* renamed from: d, reason: collision with root package name */
    public final List f277702d;

    public i(List list) {
        this.f277702d = list;
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new c(this.f277702d.iterator(), f277701e);
    }

    public i(Iterable... iterableArr) {
        this(Arrays.asList(iterableArr));
    }
}
