package v0;

import j1.d5;
import j1.p4;
import j1.r4;
import java.util.ListIterator;

/* loaded from: classes12.dex */
public final class e2 implements d5 {

    /* renamed from: d */
    public final v2 f377423d;

    /* renamed from: e */
    public final j1.u2 f377424e;

    /* renamed from: f */
    public final j1.u2 f377425f;

    /* renamed from: g */
    public final j1.u2 f377426g;

    /* renamed from: h */
    public final j1.u2 f377427h;

    /* renamed from: i */
    public final j1.u2 f377428i;

    /* renamed from: m */
    public final j1.u2 f377429m;

    /* renamed from: n */
    public final j1.u2 f377430n;

    /* renamed from: o */
    public v f377431o;

    /* renamed from: p */
    public final j0 f377432p;

    /* renamed from: q */
    public final /* synthetic */ k2 f377433q;

    public e2(k2 k2Var, Object obj, v initialVelocityVector, v2 typeConverter, String label) {
        Object objInvoke;
        kotlin.jvm.internal.o.g(initialVelocityVector, "initialVelocityVector");
        kotlin.jvm.internal.o.g(typeConverter, "typeConverter");
        kotlin.jvm.internal.o.g(label, "label");
        this.f377433q = k2Var;
        this.f377423d = typeConverter;
        j1.u2 u2VarC = r4.c(obj, null, 2, null);
        this.f377424e = u2VarC;
        j1.u2 u2VarC2 = r4.c(p.c(0.0f, 0.0f, null, 7, null), null, 2, null);
        this.f377425f = u2VarC2;
        this.f377426g = r4.c(new z1((j0) ((p4) u2VarC2).getValue(), typeConverter, obj, ((p4) u2VarC).getValue(), initialVelocityVector), null, 2, null);
        this.f377427h = r4.c(Boolean.TRUE, null, 2, null);
        this.f377428i = r4.c(0L, null, 2, null);
        this.f377429m = r4.c(Boolean.FALSE, null, 2, null);
        this.f377430n = r4.c(obj, null, 2, null);
        this.f377431o = initialVelocityVector;
        Float f16 = (Float) e4.f377435a.get(typeConverter);
        if (f16 != null) {
            float fFloatValue = f16.floatValue();
            v vVar = (v) ((w2) typeConverter).f377644a.invoke(obj);
            int iB = vVar.b();
            for (int i16 = 0; i16 < iB; i16++) {
                vVar.e(i16, fFloatValue);
            }
            objInvoke = ((w2) this.f377423d).f377645b.invoke(vVar);
        } else {
            objInvoke = null;
        }
        this.f377432p = p.c(0.0f, 0.0f, objInvoke, 3, null);
    }

    public static void c(e2 e2Var, Object obj, boolean z16, int i16, Object obj2) {
        if ((i16 & 1) != 0) {
            obj = e2Var.getValue();
        }
        Object obj3 = obj;
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        j0 j0Var = (!z16 || (((j0) ((p4) e2Var.f377425f).getValue()) instanceof o1)) ? (j0) ((p4) e2Var.f377425f).getValue() : e2Var.f377432p;
        ((p4) e2Var.f377426g).setValue(new z1(j0Var, e2Var.f377423d, obj3, ((p4) e2Var.f377424e).getValue(), e2Var.f377431o));
        k2 k2Var = e2Var.f377433q;
        ((p4) k2Var.f377498g).setValue(Boolean.TRUE);
        if (!k2Var.e()) {
            return;
        }
        ListIterator listIterator = k2Var.f377499h.listIterator();
        long jMax = 0;
        while (true) {
            t1.s0 s0Var = (t1.s0) listIterator;
            if (!s0Var.hasNext()) {
                ((p4) k2Var.f377498g).setValue(Boolean.FALSE);
                return;
            }
            e2 e2Var2 = (e2) s0Var.next();
            jMax = Math.max(jMax, e2Var2.b().f377667h);
            long j16 = k2Var.f377502k;
            ((p4) e2Var2.f377430n).setValue(e2Var2.b().e(j16));
            e2Var2.f377431o = e2Var2.b().g(j16);
        }
    }

    public final z1 b() {
        return (z1) this.f377426g.getValue();
    }

    public final void d(Object obj, Object obj2, j0 animationSpec) {
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        ((p4) this.f377424e).setValue(obj2);
        ((p4) this.f377425f).setValue(animationSpec);
        if (kotlin.jvm.internal.o.b(b().f377662c, obj) && kotlin.jvm.internal.o.b(b().f377663d, obj2)) {
            return;
        }
        c(this, obj, false, 2, null);
    }

    public final void e(Object obj, j0 animationSpec) {
        kotlin.jvm.internal.o.g(animationSpec, "animationSpec");
        j1.u2 u2Var = this.f377424e;
        boolean zB = kotlin.jvm.internal.o.b(((p4) u2Var).getValue(), obj);
        j1.u2 u2Var2 = this.f377429m;
        if (!zB || ((Boolean) ((p4) u2Var2).getValue()).booleanValue()) {
            ((p4) u2Var).setValue(obj);
            ((p4) this.f377425f).setValue(animationSpec);
            j1.u2 u2Var3 = this.f377427h;
            c(this, null, !((Boolean) ((p4) u2Var3).getValue()).booleanValue(), 1, null);
            Boolean bool = Boolean.FALSE;
            ((p4) u2Var3).setValue(bool);
            ((p4) this.f377428i).setValue(Long.valueOf(((Number) ((p4) this.f377433q.f377496e).getValue()).longValue()));
            ((p4) u2Var2).setValue(bool);
        }
    }

    @Override // j1.d5
    public Object getValue() {
        return this.f377430n.getValue();
    }
}
