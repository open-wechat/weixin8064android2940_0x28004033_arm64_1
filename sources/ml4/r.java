package ml4;

import java.util.Iterator;

/* loaded from: classes.dex */
public class r implements Iterable {
    public r(p pVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new q(this, null);
    }
}
