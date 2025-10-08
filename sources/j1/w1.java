package j1;

import java.util.HashSet;
import java.util.List;

/* loaded from: classes12.dex */
public final class w1 implements t1.z0, x1 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f275828d;

    /* renamed from: e, reason: collision with root package name */
    public u1 f275829e;

    public w1(di5.a calculation) {
        kotlin.jvm.internal.o.g(calculation, "calculation");
        this.f275828d = calculation;
        this.f275829e = new u1();
    }

    public final u1 b(u1 u1Var, t1.m snapshot, di5.a aVar) {
        u1 u1Var2;
        u1Var.getClass();
        kotlin.jvm.internal.o.g(snapshot, "snapshot");
        int i16 = 0;
        if (u1Var.f275809d != u1.f275807f && u1Var.f275810e == u1Var.c(this, snapshot)) {
            return u1Var;
        }
        Boolean bool = (Boolean) s4.f275791b.a();
        boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
        HashSet hashSet = new HashSet();
        List list = (l1.e) s4.f275790a.a();
        if (list == null) {
            list = m1.l.f301921f;
        }
        int iD = ((ph5.b) list).d();
        for (int i17 = 0; i17 < iD; i17++) {
            ((di5.l) ((oh5.l) list.get(i17)).f319907d).invoke(this);
        }
        if (!zBooleanValue) {
            try {
                s4.f275791b.b(Boolean.TRUE);
            } finally {
                int iD2 = ((ph5.b) list).d();
                while (i16 < iD2) {
                    ((di5.l) ((oh5.l) list.get(i16)).f319908e).invoke(this);
                    i16++;
                }
            }
        }
        Object objA = t1.m.f360158e.a(new v1(this, hashSet), null, aVar);
        if (!zBooleanValue) {
            s4.f275791b.b(Boolean.FALSE);
        }
        synchronized (t1.z.f360214b) {
            t1.m mVarI = t1.z.i();
            u1Var2 = (u1) t1.z.l(this.f275829e, this, mVarI);
            u1Var2.f275808c = hashSet;
            u1Var2.f275810e = u1Var2.c(this, mVarI);
            u1Var2.f275809d = objA;
        }
        if (!zBooleanValue) {
            t1.z.i().l();
        }
        return u1Var2;
    }

    @Override // t1.z0
    public void d(t1.a1 value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f275829e = (u1) value;
    }

    @Override // t1.z0
    public t1.a1 e(t1.a1 a1Var, t1.a1 a1Var2, t1.a1 a1Var3) {
        t1.y0.a(this, a1Var, a1Var2, a1Var3);
        return null;
    }

    @Override // t1.z0
    public t1.a1 g() {
        return this.f275829e;
    }

    @Override // j1.d5
    public Object getValue() {
        di5.l lVarF = t1.z.i().f();
        if (lVarF != null) {
            lVarF.invoke(this);
        }
        return b((u1) t1.z.h(this.f275829e, t1.z.i()), t1.z.i(), this.f275828d).f275809d;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("DerivedState(value=");
        u1 u1Var = (u1) t1.z.h(this.f275829e, t1.z.i());
        sb6.append(u1Var.f275809d != u1.f275807f && u1Var.f275810e == u1Var.c(this, t1.z.i()) ? String.valueOf(u1Var.f275809d) : "<Not calculated>");
        sb6.append(")@");
        sb6.append(hashCode());
        return sb6.toString();
    }
}
