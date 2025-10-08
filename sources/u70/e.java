package u70;

import java.util.Iterator;

/* loaded from: classes.dex */
public class e implements Iterable {
    public e(c cVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new d(this, null);
    }
}
