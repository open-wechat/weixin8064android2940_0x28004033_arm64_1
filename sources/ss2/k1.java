package ss2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class k1 implements Iterable {
    public k1(i1 i1Var) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new j1(this, null);
    }
}
