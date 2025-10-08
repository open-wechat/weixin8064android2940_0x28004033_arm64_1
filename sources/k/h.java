package k;

import java.util.Iterator;

/* loaded from: classes15.dex */
public class h implements Iterable {
    public h(f fVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new g(this, null);
    }
}
