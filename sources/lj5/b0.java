package lj5;

import ti5.z1;

/* loaded from: classes14.dex */
public final class b0 implements ik5.z {

    /* renamed from: b */
    public final bk5.d f298410b;

    /* renamed from: c */
    public final bk5.d f298411c;

    /* renamed from: d */
    public final q0 f298412d;

    public b0(q0 kotlinClass, nj5.o0 packageProto, pj5.g nameResolver, gk5.f0 f0Var, boolean z16, ik5.y abiStability) {
        kotlin.jvm.internal.o.g(kotlinClass, "kotlinClass");
        kotlin.jvm.internal.o.g(packageProto, "packageProto");
        kotlin.jvm.internal.o.g(nameResolver, "nameResolver");
        kotlin.jvm.internal.o.g(abiStability, "abiStability");
        yi5.g gVar = (yi5.g) kotlinClass;
        bk5.d dVarB = bk5.d.b(gVar.a());
        mj5.c cVar = gVar.f437113b;
        cVar.getClass();
        bk5.d dVarD = null;
        String str = cVar.f305641a == mj5.b.f305638o ? cVar.f305646f : null;
        if (str != null) {
            if (str.length() > 0) {
                dVarD = bk5.d.d(str);
            }
        }
        this.f298410b = dVarB;
        this.f298411c = dVarD;
        this.f298412d = kotlinClass;
        uj5.u packageModuleName = qj5.r.f337699m;
        kotlin.jvm.internal.o.f(packageModuleName, "packageModuleName");
        Integer num = (Integer) pj5.i.a(packageProto, packageModuleName);
        if (num != null) {
            nameResolver.getString(num.intValue());
        }
    }

    @Override // ik5.z
    public String a() {
        return "Class '" + c().b().b() + '\'';
    }

    @Override // ti5.x1
    public z1 b() {
        return z1.f364937a;
    }

    public final sj5.b c() {
        sj5.c cVar;
        bk5.d dVar = this.f298410b;
        String str = dVar.f16868a;
        int iLastIndexOf = str.lastIndexOf("/");
        if (iLastIndexOf == -1) {
            cVar = sj5.c.f356867c;
            if (cVar == null) {
                bk5.d.a(7);
                throw null;
            }
        } else {
            cVar = new sj5.c(str.substring(0, iLastIndexOf).replace('/', '.'));
        }
        String strE = dVar.e();
        kotlin.jvm.internal.o.f(strE, "getInternalName(...)");
        return new sj5.b(cVar, sj5.g.k(wk5.n0.k0(strE, '/', strE)));
    }

    public String toString() {
        return b0.class.getSimpleName() + ": " + this.f298410b;
    }
}
