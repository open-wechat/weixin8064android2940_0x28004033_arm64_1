package ni5;

import androidx.exifinterface.media.ExifInterface;
import java.lang.reflect.Method;

/* loaded from: classes14.dex */
public final class k4 {

    /* renamed from: a, reason: collision with root package name */
    public static final k4 f311706a = new k4();

    /* renamed from: b, reason: collision with root package name */
    public static final sj5.b f311707b = sj5.b.l(new sj5.c("java.lang.Void"));

    public final s a(ti5.n0 n0Var) {
        String strA = cj5.a1.a(n0Var);
        if (strA == null) {
            if (n0Var instanceof ti5.p1) {
                String strH = ak5.f.l(n0Var).getName().h();
                kotlin.jvm.internal.o.f(strH, "asString(...)");
                strA = cj5.o0.a(strH);
            } else if (n0Var instanceof ti5.q1) {
                String strH2 = ak5.f.l(n0Var).getName().h();
                kotlin.jvm.internal.o.f(strH2, "asString(...)");
                strA = cj5.o0.b(strH2);
            } else {
                strA = n0Var.getName().h();
                kotlin.jvm.internal.o.f(strA, "asString(...)");
            }
        }
        return new s(new rj5.e(strA, lj5.w0.a(n0Var, false, false, 1, null)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final y b(ti5.o1 possiblyOverriddenProperty) {
        kotlin.jvm.internal.o.g(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        ti5.o1 o1VarA = ((ti5.o1) wj5.i.v(possiblyOverriddenProperty)).a();
        kotlin.jvm.internal.o.f(o1VarA, "getOriginal(...)");
        if (o1VarA instanceof ik5.n0) {
            ik5.n0 n0Var = (ik5.n0) o1VarA;
            nj5.u0 u0Var = n0Var.H;
            uj5.u propertySignature = qj5.r.f337690d;
            kotlin.jvm.internal.o.f(propertySignature, "propertySignature");
            qj5.j jVar = (qj5.j) pj5.i.a(u0Var, propertySignature);
            if (jVar != null) {
                return new w(o1VarA, u0Var, jVar, n0Var.I, n0Var.f270747J);
            }
        } else if (o1VarA instanceof ej5.i) {
            ti5.x1 source = ((ej5.i) o1VarA).getSource();
            ij5.a aVar = source instanceof ij5.a ? (ij5.a) source : null;
            zi5.b0 b0Var = aVar != null ? ((yi5.l) aVar).f437120b : null;
            if (b0Var instanceof zi5.d0) {
                return new u(((zi5.d0) b0Var).f445114a);
            }
            if (!(b0Var instanceof zi5.g0)) {
                throw new a4("Incorrect resolution sequence for Java field " + o1VarA + " (source = " + b0Var + ')');
            }
            Method method = ((zi5.g0) b0Var).f445121a;
            ti5.q1 q1VarB = o1VarA.b();
            ti5.x1 source2 = q1VarB != null ? ((wi5.w) q1VarB).getSource() : null;
            ij5.a aVar2 = source2 instanceof ij5.a ? (ij5.a) source2 : null;
            zi5.b0 b0Var2 = aVar2 != null ? ((yi5.l) aVar2).f437120b : null;
            zi5.g0 g0Var = b0Var2 instanceof zi5.g0 ? (zi5.g0) b0Var2 : null;
            return new v(method, g0Var != null ? g0Var.f445121a : null);
        }
        ti5.p1 p1VarC = o1VarA.c();
        kotlin.jvm.internal.o.d(p1VarC);
        s sVarA = a(p1VarC);
        ti5.q1 q1VarB2 = o1VarA.b();
        return new x(sVarA, q1VarB2 != null ? a(q1VarB2) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final t c(ti5.n0 possiblySubstitutedFunction) {
        Method method;
        rj5.e eVarA;
        rj5.e eVarC;
        kotlin.jvm.internal.o.g(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        ti5.n0 n0VarA = ((ti5.n0) wj5.i.v(possiblySubstitutedFunction)).a();
        kotlin.jvm.internal.o.f(n0VarA, "getOriginal(...)");
        if (!(n0VarA instanceof ik5.b)) {
            if (n0VarA instanceof ej5.h) {
                ti5.x1 source = ((ej5.h) n0VarA).getSource();
                ij5.a aVar = source instanceof ij5.a ? (ij5.a) source : null;
                zi5.b0 b0Var = aVar != null ? ((yi5.l) aVar).f437120b : null;
                zi5.g0 g0Var = b0Var instanceof zi5.g0 ? (zi5.g0) b0Var : null;
                if (g0Var != null && (method = g0Var.f445121a) != null) {
                    return new q(method);
                }
                throw new a4("Incorrect resolution sequence for Java method " + n0VarA);
            }
            if (!(n0VarA instanceof ej5.b)) {
                wi5.v vVar = (wi5.v) n0VarA;
                if ((vVar.getName().equals(qi5.x.f337558c) && wj5.h.k(n0VarA)) == false) {
                    if ((vVar.getName().equals(qi5.x.f337556a) && wj5.h.k(n0VarA)) == false && (!kotlin.jvm.internal.o.b(vVar.getName(), si5.a.f356660e) || !n0VarA.V().isEmpty())) {
                        z = false;
                    }
                }
                if (z) {
                    return a(n0VarA);
                }
                throw new a4("Unknown origin of " + n0VarA + " (" + n0VarA.getClass() + ')');
            }
            ti5.x1 source2 = ((ej5.b) n0VarA).getSource();
            ij5.a aVar2 = source2 instanceof ij5.a ? (ij5.a) source2 : null;
            Object obj = aVar2 != null ? ((yi5.l) aVar2).f437120b : null;
            if (obj instanceof zi5.a0) {
                return new p(((zi5.a0) obj).f445106a);
            }
            if (obj instanceof zi5.x) {
                zi5.x xVar = (zi5.x) obj;
                if (xVar.h()) {
                    return new n(xVar.f445152a);
                }
            }
            throw new a4("Incorrect resolution sequence for Java constructor " + n0VarA + " (" + obj + ')');
        }
        ik5.b bVar = (ik5.b) n0VarA;
        uj5.h0 h0VarG = bVar.G();
        if ((h0VarG instanceof nj5.j0) && (eVarC = rj5.j.f346674a.c((nj5.j0) h0VarG, bVar.W(), bVar.u())) != null) {
            return new s(eVarC);
        }
        if (!(h0VarG instanceof nj5.r) || (eVarA = rj5.j.f346674a.a((nj5.r) h0VarG, bVar.W(), bVar.u())) == null) {
            return a(n0VarA);
        }
        ti5.m mVarE = possiblySubstitutedFunction.e();
        kotlin.jvm.internal.o.f(mVarE, "getContainingDeclaration(...)");
        if (wj5.m.b(mVarE)) {
            return new s(eVarA);
        }
        ti5.m mVarE2 = possiblySubstitutedFunction.e();
        kotlin.jvm.internal.o.f(mVarE2, "getContainingDeclaration(...)");
        if (!wj5.m.c(mVarE2)) {
            return new r(eVarA);
        }
        ti5.l lVar = (ti5.l) possiblySubstitutedFunction;
        boolean zIsPrimary = lVar.isPrimary();
        String name = eVarA.f346665a;
        String str = eVarA.f346666b;
        if (zIsPrimary) {
            if (!(kotlin.jvm.internal.o.b(name, "constructor-impl") && wk5.i0.m(str, ")V", false, 2, null))) {
                throw new IllegalArgumentException(("Invalid signature: " + eVarA).toString());
            }
        } else {
            if (!kotlin.jvm.internal.o.b(name, "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + eVarA).toString());
            }
            ti5.g gVarF = lVar.F();
            kotlin.jvm.internal.o.f(gVarF, "getConstructedClass(...)");
            sj5.b bVarF = ak5.f.f(gVarF);
            kotlin.jvm.internal.o.d(bVarF);
            String strC = bVarF.c();
            kotlin.jvm.internal.o.f(strC, "asString(...)");
            String strB = rj5.b.b(strC);
            if (wk5.i0.m(str, ")V", false, 2, null)) {
                String desc = wk5.n0.W(str, ExifInterface.GPS_MEASUREMENT_INTERRUPTED) + strB;
                kotlin.jvm.internal.o.g(name, "name");
                kotlin.jvm.internal.o.g(desc, "desc");
                eVarA = new rj5.e(name, desc);
            } else if (!wk5.i0.l(str, strB, false)) {
                throw new IllegalArgumentException(("Invalid signature: " + eVarA).toString());
            }
        }
        return new s(eVarA);
    }
}
