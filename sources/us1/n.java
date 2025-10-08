package us1;

import java.util.Iterator;

/* loaded from: classes.dex */
public class n implements Iterable {
    public n(l lVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new m(this, null);
    }
}
