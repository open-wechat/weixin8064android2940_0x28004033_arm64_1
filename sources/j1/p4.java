package j1;

/* loaded from: classes12.dex */
public abstract class p4 implements t1.z0, t1.e0 {

    /* renamed from: d */
    public final q4 f275765d;

    /* renamed from: e */
    public o4 f275766e;

    public p4(Object obj, q4 policy) {
        kotlin.jvm.internal.o.g(policy, "policy");
        this.f275765d = policy;
        this.f275766e = new o4(obj);
    }

    @Override // t1.z0
    public void d(t1.a1 value) {
        kotlin.jvm.internal.o.g(value, "value");
        this.f275766e = (o4) value;
    }

    @Override // t1.z0
    public t1.a1 e(t1.a1 previous, t1.a1 current, t1.a1 applied) {
        kotlin.jvm.internal.o.g(previous, "previous");
        kotlin.jvm.internal.o.g(current, "current");
        kotlin.jvm.internal.o.g(applied, "applied");
        o4 o4Var = (o4) previous;
        o4 o4Var2 = (o4) current;
        o4 o4Var3 = (o4) applied;
        Object obj = o4Var2.f275758c;
        Object obj2 = o4Var3.f275758c;
        q4 q4Var = this.f275765d;
        if (q4Var.a(obj, obj2)) {
            return current;
        }
        Object objB = q4Var.b(o4Var.f275758c, o4Var2.f275758c, o4Var3.f275758c);
        if (objB == null) {
            return null;
        }
        t1.a1 a1VarB = o4Var3.b();
        ((o4) a1VarB).f275758c = objB;
        return a1VarB;
    }

    @Override // t1.z0
    public t1.a1 g() {
        return this.f275766e;
    }

    @Override // j1.d5
    public Object getValue() {
        return ((o4) t1.z.q(this.f275766e, this)).f275758c;
    }

    @Override // j1.u2
    public void setValue(Object obj) {
        t1.m mVarI;
        o4 o4Var = (o4) t1.z.h(this.f275766e, t1.z.i());
        if (this.f275765d.a(o4Var.f275758c, obj)) {
            return;
        }
        o4 o4Var2 = this.f275766e;
        synchronized (t1.z.f360214b) {
            mVarI = t1.z.i();
            ((o4) t1.z.n(o4Var2, this, mVarI, o4Var)).f275758c = obj;
        }
        t1.z.m(mVarI, this);
    }

    public String toString() {
        return "MutableState(value=" + ((o4) t1.z.h(this.f275766e, t1.z.i())).f275758c + ")@" + hashCode();
    }
}
