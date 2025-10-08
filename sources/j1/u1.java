package j1;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class u1 extends t1.a1 {

    /* renamed from: f */
    public static final Object f275807f = new Object();

    /* renamed from: c */
    public HashSet f275808c;

    /* renamed from: d */
    public Object f275809d = f275807f;

    /* renamed from: e */
    public int f275810e;

    @Override // t1.a1
    public void a(t1.a1 value) {
        kotlin.jvm.internal.o.g(value, "value");
        u1 u1Var = (u1) value;
        this.f275808c = u1Var.f275808c;
        this.f275809d = u1Var.f275809d;
        this.f275810e = u1Var.f275810e;
    }

    @Override // t1.a1
    public t1.a1 b() {
        return new u1();
    }

    public final int c(x1 derivedState, t1.m snapshot) {
        HashSet hashSet;
        kotlin.jvm.internal.o.g(derivedState, "derivedState");
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        synchronized (t1.z.f360214b) {
            hashSet = this.f275808c;
        }
        int iIdentityHashCode = 7;
        if (hashSet != null) {
            List list = (l1.e) s4.f275790a.a();
            if (list == null) {
                list = m1.l.f301921f;
            }
            int size = list.size();
            int i16 = 0;
            for (int i17 = 0; i17 < size; i17++) {
                ((di5.l) ((oh5.l) list.get(i17)).f319907d).invoke(derivedState);
            }
            try {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    t1.z0 z0Var = (t1.z0) it.next();
                    t1.a1 a1VarR = t1.z.r(z0Var.g(), z0Var, snapshot);
                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(a1VarR)) * 31) + a1VarR.f360112a;
                }
            } finally {
                int size2 = list.size();
                while (i16 < size2) {
                    ((di5.l) ((oh5.l) list.get(i16)).f319908e).invoke(derivedState);
                    i16++;
                }
            }
        }
        return iIdentityHashCode;
    }
}
