package ss2;

import java.util.Iterator;

/* loaded from: classes.dex */
public class c1 implements Iterable {
    public c1(a1 a1Var) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new b1(this, null);
    }
}
