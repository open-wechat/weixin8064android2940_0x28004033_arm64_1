package go3;

import java.util.Iterator;

/* loaded from: classes.dex */
public class i implements Iterable {
    public i(g gVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new h(this, null);
    }
}
