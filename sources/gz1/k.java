package gz1;

import java.util.Iterator;

/* loaded from: classes.dex */
public class k implements Iterable {
    public k(i iVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new j(this, null);
    }
}
