package aw0;

import java.util.Iterator;

/* loaded from: classes.dex */
public class y implements Iterable {
    public y(w wVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new x(this, null);
    }
}
