package ph5;

import java.util.AbstractList;
import java.util.List;

/* loaded from: classes12.dex */
public abstract class l extends AbstractList implements List, ei5.d {
    public abstract int d();

    public abstract Object e(int i16);

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ Object remove(int i16) {
        return e(i16);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return d();
    }
}
