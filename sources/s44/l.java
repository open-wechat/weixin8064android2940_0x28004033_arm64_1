package s44;

import java.util.Iterator;

/* loaded from: classes.dex */
public class l implements Iterable {
    public l(j jVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new k(this, null);
    }
}
