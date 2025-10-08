package ph5;

import java.util.AbstractSet;
import java.util.Set;

/* loaded from: classes11.dex */
public abstract class n extends AbstractSet implements Set, ei5.g {
    public abstract int d();

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final /* bridge */ int size() {
        return d();
    }
}
