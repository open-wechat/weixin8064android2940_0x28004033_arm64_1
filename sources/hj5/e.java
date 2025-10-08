package hj5;

import fj5.l;
import fj5.r;
import jj5.s;
import jj5.u;
import jj5.y;
import kk5.c2;
import kk5.d3;
import kk5.k2;
import kk5.o0;
import kk5.r0;
import kk5.x2;
import kk5.z0;
import kotlin.jvm.internal.o;
import mk5.m;
import zi5.i0;
import zi5.n0;
import zi5.z;

/* loaded from: classes14.dex */
public final class e {

    /* renamed from: a */
    public final l f262286a;

    /* renamed from: b */
    public final r f262287b;

    /* renamed from: c */
    public final g f262288c;

    /* renamed from: d */
    public final k2 f262289d;

    public e(l c16, r typeParameterResolver) {
        o.g(c16, "c");
        o.g(typeParameterResolver, "typeParameterResolver");
        this.f262286a = c16;
        this.f262287b = typeParameterResolver;
        g gVar = new g();
        this.f262288c = gVar;
        this.f262289d = new k2(gVar, null, 2, null);
    }

    public static final mk5.j d(jj5.j jVar) {
        return m.c(mk5.l.f305724f, ((z) jVar).f445154a.toString());
    }

    /* JADX WARN: Removed duplicated region for block: B:239:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x01a4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x041c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kk5.z0 a(jj5.j r29, hj5.a r30, kk5.z0 r31) {
        /*
            Method dump skipped, instructions count: 1137
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hj5.e.a(jj5.j, hj5.a, kk5.z0):kk5.z0");
    }

    public final c2 b(jj5.j jVar) {
        z zVar = (z) jVar;
        zVar.getClass();
        throw new UnsupportedOperationException("Type not found: " + zVar.f445154a);
    }

    public final o0 c(jj5.f arrayType, a attr, boolean z16) {
        o.g(arrayType, "arrayType");
        o.g(attr, "attr");
        u uVar = ((zi5.o) arrayType).f445142b;
        qi5.r rVarI = null;
        s sVar = uVar instanceof s ? (s) uVar : null;
        if (sVar != null) {
            Class cls = Void.TYPE;
            Class cls2 = ((i0) sVar).f445127a;
            if (!o.b(cls2, cls)) {
                rVarI = bk5.e.b(cls2.getName()).i();
            }
        }
        l lVar = this.f262286a;
        fj5.h hVar = new fj5.h(lVar, arrayType, true);
        boolean z17 = attr.f262274d;
        fj5.d dVar = lVar.f229900a;
        if (rVarI == null) {
            o0 o0VarE = e(uVar, b.a(x2.f291227e, z17, false, null, 6, null));
            if (z17) {
                return dVar.f229880o.h().i(z16 ? d3.f291136h : d3.f291134f, o0VarE, hVar);
            }
            return r0.a(dVar.f229880o.h().i(d3.f291134f, o0VarE, hVar), dVar.f229880o.h().i(d3.f291136h, o0VarE, hVar).A0(true));
        }
        z0 z0VarR = dVar.f229880o.h().r(rVarI);
        o.d(z0VarR);
        o0 o0VarK = ok5.c.k(z0VarR, new ui5.r(z0VarR.getAnnotations(), hVar));
        o.e(o0VarK, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        z0 z0Var = (z0) o0VarK;
        return z17 ? z0Var : r0.a(z0Var, z0Var.A0(true));
    }

    public final o0 e(u uVar, a attr) {
        z0 z0VarA;
        o.g(attr, "attr");
        boolean z16 = uVar instanceof s;
        l lVar = this.f262286a;
        if (z16) {
            Class cls = Void.TYPE;
            Class cls2 = ((i0) ((s) uVar)).f445127a;
            qi5.r rVarI = o.b(cls2, cls) ? null : bk5.e.b(cls2.getName()).i();
            z0 z0VarT = rVarI != null ? lVar.f229900a.f229880o.h().t(rVarI) : lVar.f229900a.f229880o.h().x();
            o.d(z0VarT);
            return z0VarT;
        }
        boolean z17 = false;
        if (uVar instanceof jj5.j) {
            jj5.j jVar = (jj5.j) uVar;
            if (!attr.f262274d) {
                if (attr.f262271a != x2.f291226d) {
                    z17 = true;
                }
            }
            z zVar = (z) jVar;
            boolean zE = zVar.e();
            if (!zE && !z17) {
                z0 z0VarA2 = a(zVar, attr, null);
                return z0VarA2 != null ? z0VarA2 : d(zVar);
            }
            z0 z0VarA3 = a(zVar, attr.b(c.f262279f), null);
            if (z0VarA3 != null && (z0VarA = a(zVar, attr.b(c.f262278e), z0VarA3)) != null) {
                return zE ? new k(z0VarA3, z0VarA) : r0.a(z0VarA3, z0VarA);
            }
            return d(zVar);
        }
        if (uVar instanceof jj5.f) {
            return c((jj5.f) uVar, attr, false);
        }
        if (uVar instanceof y) {
            u uVarD = ((n0) ((y) uVar)).d();
            if (uVarD != null) {
                return e(uVarD, attr);
            }
            z0 z0VarN = lVar.f229900a.f229880o.h().n();
            o.f(z0VarN, "getDefaultBound(...)");
            return z0VarN;
        }
        if (uVar == null) {
            z0 z0VarN2 = lVar.f229900a.f229880o.h().n();
            o.f(z0VarN2, "getDefaultBound(...)");
            return z0VarN2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + uVar);
    }
}
