package pz4;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public class j0 extends ArrayList {
    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public Object get(int i16) {
        if (i16 < 0 || i16 > size() - 1) {
            return null;
        }
        return super.get(i16);
    }
}
