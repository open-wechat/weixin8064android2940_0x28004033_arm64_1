package u70;

import java.util.Iterator;

/* loaded from: classes.dex */
public class q implements Iterable {
    public q(o oVar) {
    }

    @Override // java.lang.Iterable
    public Iterator iterator() {
        return new p(this, null);
    }
}
