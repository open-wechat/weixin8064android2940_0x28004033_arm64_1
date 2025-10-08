package cd3;

import android.util.SparseArray;

/* loaded from: classes11.dex */
public final class s extends SparseArray {
    public s(t tVar, f fVar) {
    }

    @Override // android.util.SparseArray
    public void clear() {
        throw new UnsupportedOperationException();
    }

    @Override // android.util.SparseArray
    public void put(int i16, Object obj) {
        if (get(i16) != null) {
            throw new UnsupportedOperationException();
        }
        super.put(i16, obj);
    }
}
