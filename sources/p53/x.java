package p53;

import java.util.Iterator;

/* loaded from: classes.dex */
public class x implements Iterable {
    public x(v vVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new w(this, null);
    }
}
