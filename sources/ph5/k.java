package ph5;

import java.util.AbstractCollection;
import java.util.Collection;

/* loaded from: classes11.dex */
public abstract class k extends AbstractCollection implements Collection, ei5.b {
    public abstract int d();

    @Override // java.util.AbstractCollection, java.util.Collection
    public final /* bridge */ int size() {
        return d();
    }
}
