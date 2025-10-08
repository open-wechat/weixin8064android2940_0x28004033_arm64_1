package ni5;

import kotlin.Metadata;

/* loaded from: classes14.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ k1 f311771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(k1 k1Var) {
        super(0);
        this.f311771d = k1Var;
    }

    @Override // di5.a
    public Object invoke() {
        ti5.g gVarU;
        mj5.c cVar;
        int i16 = k1.f311699g;
        k1 k1Var = this.f311771d;
        sj5.b bVarV = k1Var.v();
        f1 f1Var = (f1) k1Var.f311701f.getValue();
        f1Var.getClass();
        ki5.v vVar = o1.f311731b[0];
        Object objInvoke = f1Var.f311732a.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        yi5.k kVar = (yi5.k) objInvoke;
        gk5.q qVar = kVar.f437118a;
        ti5.v0 v0Var = qVar.f248009b;
        boolean z16 = bVarV.f356866c;
        Class cls = k1Var.f311700e;
        ti5.g gVarB = (z16 && cls.isAnnotationPresent(Metadata.class)) ? qVar.b(bVarV) : ti5.l0.a(v0Var, bVarV);
        if (gVarB != null) {
            return gVarB;
        }
        if (cls.isSynthetic()) {
            gVarU = k1Var.u(bVarV, kVar);
        } else {
            yi5.g gVarA = yi5.g.f437111c.a(cls);
            mj5.b bVar = (gVarA == null || (cVar = gVarA.f437113b) == null) ? null : cVar.f305641a;
            switch (bVar == null ? -1 : g1.f311669a[bVar.ordinal()]) {
                case -1:
                case 6:
                    throw new a4("Unresolved class: " + cls + " (kind = " + bVar + ')');
                case 0:
                default:
                    throw new oh5.j();
                case 1:
                case 2:
                case 3:
                case 4:
                    gVarU = k1Var.u(bVarV, kVar);
                    break;
                case 5:
                    throw new a4("Unknown class: " + cls + " (kind = " + bVar + ')');
            }
        }
        return gVarU;
    }
}
