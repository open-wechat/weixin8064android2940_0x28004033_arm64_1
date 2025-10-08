package s44;

import java.util.Iterator;

/* loaded from: classes.dex */
public class h implements Iterable {
    public h(f fVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new g(this, null);
    }
}
