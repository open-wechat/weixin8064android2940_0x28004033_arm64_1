package nh;

import java.util.ArrayList;

/* loaded from: classes11.dex */
public class a1 extends ArrayList {
    public a1(b1 b1Var) {
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public void add(int i16, Object obj) {
        f4.d dVar = (f4.d) obj;
        if (size() >= 10) {
            remove(0);
        }
        super.add(i16, dVar);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(Object obj) {
        f4.d dVar = (f4.d) obj;
        if (size() >= 10) {
            remove(0);
        }
        return super.add(dVar);
    }
}
