package il;

import androidx.lifecycle.c1;
import java.util.HashSet;
import java.util.Set;
import rg0.j1;

/* loaded from: classes4.dex */
public class a extends ug0.k {
    public static a E3() {
        c1 c1VarA;
        synchronized (ug0.k.f372755i) {
            j1.b().c();
            if (!ug0.k.class.isAssignableFrom(a.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new ug0.h()).a(a.class);
        }
        return (a) c1VarA;
    }

    @Override // jt4.a
    public Set A3() {
        HashSet hashSet = new HashSet();
        hashSet.add(new m());
        return hashSet;
    }

    @Override // ug0.k
    public boolean D3() {
        return false;
    }
}
