package k42;

import java.util.Iterator;

/* loaded from: classes.dex */
public class p implements Iterable {
    public p(n nVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new o(this, null);
    }
}
