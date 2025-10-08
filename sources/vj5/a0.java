package vj5;

import com.tencent.thumbplayer.api.TPOptionalID;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportParams;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kk5.c2;
import kk5.c3;
import kk5.s0;
import kk5.z0;
import kk5.z2;
import ti5.d1;
import ti5.d2;
import ti5.e2;
import ti5.k1;
import ti5.l2;
import ti5.m1;
import ti5.m2;
import ti5.o1;
import ti5.p1;
import ti5.q1;
import ti5.r0;
import ti5.r1;
import ti5.t0;
import ti5.v0;
import wi5.h1;
import wi5.s1;

/* loaded from: classes14.dex */
public final class a0 extends s implements c0 {

    /* renamed from: d, reason: collision with root package name */
    public final g0 f383561d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f383562e;

    public a0(g0 options) {
        kotlin.jvm.internal.o.g(options, "options");
        this.f383561d = options;
        this.f383562e = oh5.h.a(new w(this));
    }

    public static /* synthetic */ void G(a0 a0Var, StringBuilder sb6, ui5.a aVar, ui5.e eVar, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            eVar = null;
        }
        a0Var.F(sb6, aVar, eVar);
    }

    public static final void w(a0 a0Var, o1 o1Var, StringBuilder sb6) {
        if (!a0Var.A()) {
            g0 g0Var = a0Var.f383561d;
            gi5.d dVar = g0Var.f383596g;
            ki5.v[] vVarArr = g0.X;
            if (!((Boolean) ((gi5.b) dVar).a(g0Var, vVarArr[5])).booleanValue()) {
                if (a0Var.z().contains(b0.f383569m)) {
                    a0Var.F(sb6, o1Var, null);
                    ti5.i0 i0VarI = o1Var.I();
                    if (i0VarI != null) {
                        a0Var.F(sb6, i0VarI, ui5.e.f373286e);
                    }
                    ti5.i0 i0VarY = o1Var.y();
                    if (i0VarY != null) {
                        a0Var.F(sb6, i0VarY, ui5.e.f373294p);
                    }
                    if (((l0) ((gi5.b) g0Var.H).a(g0Var, vVarArr[32])) == l0.f383631e) {
                        p1 p1VarC = o1Var.c();
                        if (p1VarC != null) {
                            a0Var.F(sb6, p1VarC, ui5.e.f373289h);
                        }
                        q1 q1VarB = o1Var.b();
                        if (q1VarB != null) {
                            a0Var.F(sb6, q1VarB, ui5.e.f373290i);
                            List listV = ((h1) q1VarB).V();
                            kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
                            l2 l2Var = (l2) ph5.n0.x0(listV);
                            kotlin.jvm.internal.o.d(l2Var);
                            a0Var.F(sb6, l2Var, ui5.e.f373293o);
                        }
                    }
                }
                List listP0 = o1Var.p0();
                kotlin.jvm.internal.o.f(listP0, "getContextReceiverParameters(...)");
                a0Var.J(listP0, sb6);
                ti5.g0 visibility = o1Var.getVisibility();
                kotlin.jvm.internal.o.f(visibility, "getVisibility(...)");
                a0Var.l0(visibility, sb6);
                a0Var.T(sb6, a0Var.z().contains(b0.f383576t) && o1Var.E(), "const");
                a0Var.Q(o1Var, sb6);
                a0Var.S(o1Var, sb6);
                a0Var.X(o1Var, sb6);
                a0Var.T(sb6, a0Var.z().contains(b0.f383577u) && o1Var.q0(), "lateinit");
                a0Var.P(o1Var, sb6);
            }
            a0Var.i0(o1Var, sb6, false);
            List typeParameters = o1Var.getTypeParameters();
            kotlin.jvm.internal.o.f(typeParameters, "getTypeParameters(...)");
            a0Var.h0(typeParameters, sb6, true);
            a0Var.a0(o1Var, sb6);
        }
        a0Var.U(o1Var, sb6, true);
        sb6.append(": ");
        kk5.o0 type = o1Var.getType();
        kotlin.jvm.internal.o.f(type, "getType(...)");
        sb6.append(a0Var.v(type));
        a0Var.b0(o1Var, sb6);
        a0Var.N(o1Var, sb6);
        List typeParameters2 = o1Var.getTypeParameters();
        kotlin.jvm.internal.o.f(typeParameters2, "getTypeParameters(...)");
        a0Var.m0(typeParameters2, sb6);
    }

    public boolean A() {
        g0 g0Var = this.f383561d;
        return ((Boolean) ((gi5.b) g0Var.f383595f).a(g0Var, g0.X[4])).booleanValue();
    }

    public o0 B() {
        g0 g0Var = this.f383561d;
        return (o0) ((gi5.b) g0Var.D).a(g0Var, g0.X[28]);
    }

    public r C() {
        g0 g0Var = this.f383561d;
        return (r) ((gi5.b) g0Var.C).a(g0Var, g0.X[27]);
    }

    public boolean D() {
        g0 g0Var = this.f383561d;
        return ((Boolean) ((gi5.b) g0Var.f383599j).a(g0Var, g0.X[8])).booleanValue();
    }

    public final t0 E(r0 r0Var) {
        if (r0Var instanceof ti5.g) {
            return ((ti5.g) r0Var).j() == ti5.h.f364885e ? t0.f364912h : t0.f364909e;
        }
        ti5.m mVarE = r0Var.e();
        ti5.g gVar = mVarE instanceof ti5.g ? (ti5.g) mVarE : null;
        if (gVar != null && (r0Var instanceof ti5.d)) {
            ti5.d dVar = (ti5.d) r0Var;
            kotlin.jvm.internal.o.f(dVar.i(), "getOverriddenDescriptors(...)");
            if ((!r1.isEmpty()) && gVar.f() != t0.f364909e) {
                return t0.f364911g;
            }
            if (gVar.j() != ti5.h.f364885e || kotlin.jvm.internal.o.b(dVar.getVisibility(), ti5.f0.f364865a)) {
                return t0.f364909e;
            }
            t0 t0VarF = dVar.f();
            t0 t0Var = t0.f364912h;
            return t0VarF == t0Var ? t0Var : t0.f364911g;
        }
        return t0.f364909e;
    }

    public final void F(StringBuilder sb6, ui5.a aVar, ui5.e eVar) {
        if (z().contains(b0.f383569m)) {
            boolean z16 = aVar instanceof kk5.o0;
            g0 g0Var = this.f383561d;
            Set setB = z16 ? b() : (Set) ((gi5.b) g0Var.K).a(g0Var, g0.X[35]);
            di5.l lVar = (di5.l) ((gi5.b) g0Var.M).a(g0Var, g0.X[37]);
            for (ui5.c cVar : aVar.getAnnotations()) {
                if (!ph5.n0.M(setB, cVar.a()) && !kotlin.jvm.internal.o.b(cVar.a(), qi5.w.f337548s) && (lVar == null || ((Boolean) lVar.invoke(cVar)).booleanValue())) {
                    sb6.append(q(cVar, eVar));
                    if (((Boolean) ((gi5.b) g0Var.f383589J).a(g0Var, g0.X[34])).booleanValue()) {
                        sb6.append('\n');
                    } else {
                        sb6.append(" ");
                    }
                }
            }
        }
    }

    public final void H(ti5.k kVar, StringBuilder sb6) {
        List listL = kVar.l();
        kotlin.jvm.internal.o.f(listL, "getDeclaredTypeParameters(...)");
        List parameters = kVar.g().getParameters();
        kotlin.jvm.internal.o.f(parameters, "getParameters(...)");
        if (D() && kVar.q() && parameters.size() > listL.size()) {
            sb6.append(" /*captured type parameters: ");
            g0(sb6, parameters.subList(listL.size(), parameters.size()));
            sb6.append("*/");
        }
    }

    public final String I(yj5.g gVar) {
        g0 g0Var = this.f383561d;
        di5.l lVar = (di5.l) ((gi5.b) g0Var.f383611v).a(g0Var, g0.X[20]);
        if (lVar != null) {
            return (String) lVar.invoke(gVar);
        }
        if (gVar instanceof yj5.b) {
            Iterable iterable = (Iterable) ((yj5.b) gVar).f437457a;
            ArrayList arrayList = new ArrayList();
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                String strI = I((yj5.g) it.next());
                if (strI != null) {
                    arrayList.add(strI);
                }
            }
            return ph5.n0.e0(arrayList, ", ", "{", "}", 0, null, null, 56, null);
        }
        if (gVar instanceof yj5.a) {
            return wk5.n0.T(s.r(this, (ui5.c) ((yj5.a) gVar).f437457a, null, 2, null), "@");
        }
        if (!(gVar instanceof yj5.x)) {
            return gVar.toString();
        }
        yj5.w wVar = (yj5.w) ((yj5.x) gVar).f437457a;
        if (wVar instanceof yj5.u) {
            return ((yj5.u) wVar).f437471a + "::class";
        }
        if (!(wVar instanceof yj5.v)) {
            throw new oh5.j();
        }
        yj5.v vVar = (yj5.v) wVar;
        String strB = vVar.f437472a.f437455a.b().b();
        kotlin.jvm.internal.o.f(strB, "asString(...)");
        for (int i16 = 0; i16 < vVar.f437472a.f437456b; i16++) {
            strB = "kotlin.Array<" + strB + '>';
        }
        return strB + "::class";
    }

    public final void J(List list, StringBuilder sb6) {
        if (!list.isEmpty()) {
            sb6.append("context(");
            Iterator it = list.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                int i17 = i16 + 1;
                r1 r1Var = (r1) it.next();
                F(sb6, r1Var, ui5.e.f373291m);
                kk5.o0 type = ((wi5.g) r1Var).getType();
                kotlin.jvm.internal.o.f(type, "getType(...)");
                sb6.append(M(type));
                if (i16 == ph5.c0.h(list)) {
                    sb6.append(") ");
                } else {
                    sb6.append(", ");
                }
                i16 = i17;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(java.lang.StringBuilder r7, kk5.o0 r8) {
        /*
            r6 = this;
            r0 = 0
            r6.F(r7, r8, r0)
            boolean r1 = r8 instanceof kk5.v
            if (r1 == 0) goto Lb
            r1 = r8
            kk5.v r1 = (kk5.v) r1
        Lb:
            boolean r1 = kk5.s0.a(r8)
            r2 = 0
            if (r1 == 0) goto L96
            boolean r0 = r8 instanceof mk5.j
            if (r0 == 0) goto L21
            r1 = r8
            mk5.j r1 = (mk5.j) r1
            mk5.l r1 = r1.f305715g
            boolean r1 = r1.f305743e
            if (r1 == 0) goto L21
            r1 = 1
            goto L22
        L21:
            r1 = r2
        L22:
            vj5.g0 r3 = r6.f383561d
            if (r1 == 0) goto L5e
            gi5.d r1 = r3.U
            ki5.v[] r4 = vj5.g0.X
            r5 = 46
            r4 = r4[r5]
            gi5.b r1 = (gi5.b) r1
            java.lang.Object r1 = r1.a(r3, r4)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L5e
            mk5.m r1 = mk5.m.f305744a
            if (r0 == 0) goto L47
            r0 = r8
            mk5.j r0 = (mk5.j) r0
            mk5.l r0 = r0.f305715g
            boolean r0 = r0.f305743e
        L47:
            kk5.c2 r0 = r8.w0()
            java.lang.String r1 = "null cannot be cast to non-null type org.jetbrains.kotlin.types.error.ErrorTypeConstructor"
            kotlin.jvm.internal.o.e(r0, r1)
            mk5.k r0 = (mk5.k) r0
            java.lang.String[] r0 = r0.f305721b
            r0 = r0[r2]
            java.lang.String r0 = r6.L(r0)
            r7.append(r0)
            goto Lc5
        L5e:
            if (r0 == 0) goto L7f
            gi5.d r0 = r3.W
            ki5.v[] r1 = vj5.g0.X
            r2 = 48
            r1 = r1[r2]
            gi5.b r0 = (gi5.b) r0
            java.lang.Object r0 = r0.a(r3, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L7f
            r0 = r8
            mk5.j r0 = (mk5.j) r0
            java.lang.String r0 = r0.f305719n
            r7.append(r0)
            goto L8a
        L7f:
            kk5.c2 r0 = r8.w0()
            java.lang.String r0 = r0.toString()
            r7.append(r0)
        L8a:
            java.util.List r0 = r8.u0()
            java.lang.String r0 = r6.d0(r0)
            r7.append(r0)
            goto Lc5
        L96:
            kk5.c2 r1 = r8.w0()
            kk5.c2 r3 = r8.w0()
            ti5.j r3 = r3.i()
            boolean r4 = r3 instanceof ti5.k
            if (r4 == 0) goto La9
            r0 = r3
            ti5.k r0 = (ti5.k) r0
        La9:
            ti5.m1 r0 = ti5.i2.a(r8, r0, r2)
            if (r0 != 0) goto Lc2
            java.lang.String r0 = r6.e0(r1)
            r7.append(r0)
            java.util.List r0 = r8.u0()
            java.lang.String r0 = r6.d0(r0)
            r7.append(r0)
            goto Lc5
        Lc2:
            r6.Z(r7, r0)
        Lc5:
            boolean r0 = r8.x0()
            if (r0 == 0) goto Ld0
            java.lang.String r0 = "?"
            r7.append(r0)
        Ld0:
            kk5.c3 r8 = r8.z0()
            boolean r8 = r8 instanceof kk5.v
            if (r8 == 0) goto Ldd
            java.lang.String r8 = " & Any"
            r7.append(r8)
        Ldd:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: vj5.a0.K(java.lang.StringBuilder, kk5.o0):void");
    }

    public final String L(String str) {
        int iOrdinal = B().ordinal();
        if (iOrdinal == 0) {
            return str;
        }
        if (iOrdinal != 1) {
            throw new oh5.j();
        }
        return "<font color=red><b>" + str + "</b></font>";
    }

    public final String M(kk5.o0 o0Var) {
        String strV = v(o0Var);
        if ((!n0(o0Var) || z2.f(o0Var)) && !(o0Var instanceof kk5.v)) {
            return strV;
        }
        return "(" + strV + ')';
    }

    public final void N(m2 m2Var, StringBuilder sb6) {
        yj5.g gVarN0;
        String strI;
        g0 g0Var = this.f383561d;
        if (!((Boolean) ((gi5.b) g0Var.f383610u).a(g0Var, g0.X[19])).booleanValue() || (gVarN0 = m2Var.n0()) == null || (strI = I(gVarN0)) == null) {
            return;
        }
        sb6.append(" = ");
        sb6.append(x(strI));
    }

    public final String O(String str) {
        int iOrdinal = B().ordinal();
        if (iOrdinal == 0) {
            return str;
        }
        if (iOrdinal != 1) {
            throw new oh5.j();
        }
        g0 g0Var = this.f383561d;
        if (((Boolean) ((gi5.b) g0Var.V).a(g0Var, g0.X[47])).booleanValue()) {
            return str;
        }
        return "<b>" + str + "</b>";
    }

    public final void P(ti5.d dVar, StringBuilder sb6) {
        if (z().contains(b0.f383571o) && D() && dVar.j() != ti5.c.DECLARATION) {
            sb6.append("/*");
            sb6.append(rk5.a.c(dVar.j().name()));
            sb6.append("*/ ");
        }
    }

    public final void Q(r0 r0Var, StringBuilder sb6) {
        T(sb6, r0Var.isExternal(), "external");
        T(sb6, z().contains(b0.f383574r) && r0Var.k0(), "expect");
        T(sb6, z().contains(b0.f383575s) && r0Var.d0(), "actual");
    }

    public final void R(t0 t0Var, StringBuilder sb6, t0 t0Var2) {
        g0 g0Var = this.f383561d;
        if (((Boolean) ((gi5.b) g0Var.f383605p).a(g0Var, g0.X[14])).booleanValue() || t0Var != t0Var2) {
            T(sb6, z().contains(b0.f383567h), rk5.a.c(t0Var.name()));
        }
    }

    public final void S(ti5.d dVar, StringBuilder sb6) {
        if (wj5.i.u(dVar) && dVar.f() == t0.f364909e) {
            return;
        }
        g0 g0Var = this.f383561d;
        if (((j0) ((gi5.b) g0Var.B).a(g0Var, g0.X[26])) == j0.f383621d && dVar.f() == t0.f364911g && (!dVar.i().isEmpty())) {
            return;
        }
        t0 t0VarF = dVar.f();
        kotlin.jvm.internal.o.f(t0VarF, "getModality(...)");
        R(t0VarF, sb6, E(dVar));
    }

    public final void T(StringBuilder sb6, boolean z16, String str) {
        if (z16) {
            sb6.append(O(str));
            sb6.append(" ");
        }
    }

    public final void U(ti5.m mVar, StringBuilder sb6, boolean z16) {
        sj5.g name = mVar.getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        sb6.append(u(name, z16));
    }

    public final void V(StringBuilder sb6, kk5.o0 o0Var) throws IOException {
        c3 c3VarZ0 = o0Var.z0();
        kk5.a aVar = c3VarZ0 instanceof kk5.a ? (kk5.a) c3VarZ0 : null;
        if (aVar == null) {
            W(sb6, o0Var);
            return;
        }
        g0 g0Var = this.f383561d;
        gi5.d dVar = g0Var.R;
        ki5.v[] vVarArr = g0.X;
        boolean zBooleanValue = ((Boolean) ((gi5.b) dVar).a(g0Var, vVarArr[42])).booleanValue();
        z0 z0Var = aVar.f291110e;
        if (zBooleanValue) {
            W(sb6, z0Var);
            return;
        }
        W(sb6, aVar.f291111f);
        if (((Boolean) ((gi5.b) g0Var.Q).a(g0Var, vVarArr[41])).booleanValue()) {
            o0 o0VarB = B();
            o0 o0Var2 = o0.f383637e;
            if (o0VarB == o0Var2) {
                sb6.append("<font color=\"808080\"><i>");
            }
            sb6.append(" /* = ");
            W(sb6, z0Var);
            sb6.append(" */");
            if (B() == o0Var2) {
                sb6.append("</i></font>");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void W(java.lang.StringBuilder r29, kk5.o0 r30) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 696
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj5.a0.W(java.lang.StringBuilder, kk5.o0):void");
    }

    public final void X(ti5.d dVar, StringBuilder sb6) {
        if (z().contains(b0.f383568i) && (!dVar.i().isEmpty())) {
            g0 g0Var = this.f383561d;
            if (((j0) ((gi5.b) g0Var.B).a(g0Var, g0.X[26])) != j0.f383622e) {
                T(sb6, true, "override");
                if (D()) {
                    sb6.append("/*");
                    sb6.append(dVar.i().size());
                    sb6.append("*/ ");
                }
            }
        }
    }

    public final void Y(sj5.c cVar, String str, StringBuilder sb6) {
        sb6.append(O(str));
        sj5.e eVarI = cVar.i();
        kotlin.jvm.internal.o.f(eVarI, "toUnsafe(...)");
        String strT = t(eVarI);
        if (strT.length() > 0) {
            sb6.append(" ");
            sb6.append(strT);
        }
    }

    public final void Z(StringBuilder sb6, m1 m1Var) {
        m1 m1Var2 = m1Var.f364898c;
        ti5.k kVar = m1Var.f364896a;
        if (m1Var2 != null) {
            Z(sb6, m1Var2);
            sb6.append('.');
            sj5.g name = kVar.getName();
            kotlin.jvm.internal.o.f(name, "getName(...)");
            sb6.append(u(name, false));
        } else {
            c2 c2VarG = kVar.g();
            kotlin.jvm.internal.o.f(c2VarG, "getTypeConstructor(...)");
            sb6.append(e0(c2VarG));
        }
        sb6.append(d0(m1Var.f364897b));
    }

    @Override // vj5.c0
    public boolean a() {
        return this.f383561d.a();
    }

    public final void a0(ti5.b bVar, StringBuilder sb6) {
        r1 r1VarA0 = bVar.a0();
        if (r1VarA0 != null) {
            F(sb6, r1VarA0, ui5.e.f373291m);
            kk5.o0 type = ((wi5.g) r1VarA0).getType();
            kotlin.jvm.internal.o.f(type, "getType(...)");
            sb6.append(M(type));
            sb6.append(".");
        }
    }

    @Override // vj5.c0
    public Set b() {
        return this.f383561d.b();
    }

    public final void b0(ti5.b bVar, StringBuilder sb6) {
        r1 r1VarA0;
        g0 g0Var = this.f383561d;
        if (((Boolean) ((gi5.b) g0Var.F).a(g0Var, g0.X[30])).booleanValue() && (r1VarA0 = bVar.a0()) != null) {
            sb6.append(" on ");
            kk5.o0 type = ((wi5.g) r1VarA0).getType();
            kotlin.jvm.internal.o.f(type, "getType(...)");
            sb6.append(v(type));
        }
    }

    @Override // vj5.c0
    public boolean c() {
        return this.f383561d.c();
    }

    public final void c0(StringBuilder sb6) {
        int length = sb6.length();
        if (length == 0 || sb6.charAt(length - 1) != ' ') {
            sb6.append(' ');
        }
    }

    @Override // vj5.c0
    public void d(Set set) {
        kotlin.jvm.internal.o.g(set, "<set-?>");
        this.f383561d.d(set);
    }

    public String d0(List typeArguments) throws IOException {
        kotlin.jvm.internal.o.g(typeArguments, "typeArguments");
        if (typeArguments.isEmpty()) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(x("<"));
        ph5.n0.d0(typeArguments, sb6, ", ", null, null, 0, null, new u(this), 60, null);
        sb6.append(x(">"));
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // vj5.c0
    public void e(Set set) {
        kotlin.jvm.internal.o.g(set, "<set-?>");
        this.f383561d.e(set);
    }

    public String e0(c2 typeConstructor) {
        kotlin.jvm.internal.o.g(typeConstructor, "typeConstructor");
        ti5.j klass = typeConstructor.i();
        if (klass instanceof e2 ? true : klass instanceof ti5.g ? true : klass instanceof d2) {
            kotlin.jvm.internal.o.g(klass, "klass");
            return mk5.m.f(klass) ? klass.g().toString() : y().a(klass, this);
        }
        if (klass == null) {
            return typeConstructor instanceof kk5.n0 ? ((kk5.n0) typeConstructor).c(z.f383649d) : typeConstructor.toString();
        }
        throw new IllegalStateException(("Unexpected classifier: " + klass.getClass()).toString());
    }

    @Override // vj5.c0
    public void f(boolean z16) {
        this.f383561d.f(z16);
    }

    public final void f0(e2 e2Var, StringBuilder sb6, boolean z16) {
        if (z16) {
            sb6.append(x("<"));
        }
        if (D()) {
            sb6.append("/*");
            sb6.append(e2Var.getIndex());
            sb6.append("*/ ");
        }
        T(sb6, e2Var.p(), "reified");
        String str = e2Var.r().f291138d;
        T(sb6, str.length() > 0, str);
        F(sb6, e2Var, null);
        U(e2Var, sb6, z16);
        int size = e2Var.getUpperBounds().size();
        if ((size > 1 && !z16) || size == 1) {
            kk5.o0 o0Var = (kk5.o0) e2Var.getUpperBounds().iterator().next();
            if (o0Var == null) {
                qi5.o.a(TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS);
                throw null;
            }
            if (!(qi5.o.y(o0Var) && o0Var.x0())) {
                sb6.append(" : ");
                sb6.append(v(o0Var));
            }
        } else if (z16) {
            boolean z17 = true;
            for (kk5.o0 o0Var2 : e2Var.getUpperBounds()) {
                if (o0Var2 == null) {
                    qi5.o.a(TPOptionalID.OPTION_ID_BEFORE_LONG_SEEK_AV_PTS_ALIGN_MAX_THRESHOLD_MS);
                    throw null;
                }
                if (!(qi5.o.y(o0Var2) && o0Var2.x0())) {
                    if (z17) {
                        sb6.append(" : ");
                    } else {
                        sb6.append(" & ");
                    }
                    sb6.append(v(o0Var2));
                    z17 = false;
                }
            }
        }
        if (z16) {
            sb6.append(x(">"));
        }
    }

    @Override // vj5.c0
    public void g(boolean z16) {
        this.f383561d.g(z16);
    }

    public final void g0(StringBuilder sb6, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            f0((e2) it.next(), sb6, false);
            if (it.hasNext()) {
                sb6.append(", ");
            }
        }
    }

    @Override // vj5.c0
    public void h(boolean z16) {
        this.f383561d.h(z16);
    }

    public final void h0(List list, StringBuilder sb6, boolean z16) {
        g0 g0Var = this.f383561d;
        if (!((Boolean) ((gi5.b) g0Var.f383612w).a(g0Var, g0.X[21])).booleanValue() && (!list.isEmpty())) {
            sb6.append(x("<"));
            g0(sb6, list);
            sb6.append(x(">"));
            if (z16) {
                sb6.append(" ");
            }
        }
    }

    @Override // vj5.c0
    public void i(boolean z16) {
        this.f383561d.i(z16);
    }

    public final void i0(m2 m2Var, StringBuilder sb6, boolean z16) {
        if (z16 || !(m2Var instanceof l2)) {
            sb6.append(O(m2Var.x() ? "var" : TPReportParams.JSON_KEY_VAL));
            sb6.append(" ");
        }
    }

    @Override // vj5.c0
    public void j(boolean z16) {
        this.f383561d.j(z16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void j0(ti5.l2 r12, boolean r13, java.lang.StringBuilder r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vj5.a0.j0(ti5.l2, boolean, java.lang.StringBuilder, boolean):void");
    }

    @Override // vj5.c0
    public void k(boolean z16) {
        this.f383561d.k(z16);
    }

    public final void k0(Collection collection, boolean z16, StringBuilder builder) {
        g0 g0Var = this.f383561d;
        int iOrdinal = ((k0) ((gi5.b) g0Var.E).a(g0Var, g0.X[29])).ordinal();
        boolean z17 = true;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new oh5.j();
                }
            } else if (z16) {
            }
            z17 = false;
        }
        int size = collection.size();
        ((q) C()).getClass();
        kotlin.jvm.internal.o.g(builder, "builder");
        builder.append("(");
        Iterator it = collection.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            int i17 = i16 + 1;
            l2 parameter = (l2) it.next();
            ((q) C()).getClass();
            kotlin.jvm.internal.o.g(parameter, "parameter");
            j0(parameter, z17, builder, false);
            ((q) C()).getClass();
            if (i16 != size - 1) {
                builder.append(", ");
            }
            i16 = i17;
        }
        ((q) C()).getClass();
        builder.append(")");
    }

    @Override // vj5.c0
    public void l(o0 o0Var) {
        kotlin.jvm.internal.o.g(o0Var, "<set-?>");
        this.f383561d.l(o0Var);
    }

    public final boolean l0(ti5.g0 g0Var, StringBuilder sb6) {
        if (!z().contains(b0.f383566g)) {
            return false;
        }
        g0 g0Var2 = this.f383561d;
        gi5.d dVar = g0Var2.f383603n;
        ki5.v[] vVarArr = g0.X;
        if (((Boolean) ((gi5.b) dVar).a(g0Var2, vVarArr[12])).booleanValue()) {
            g0Var = ti5.f0.g(((ti5.r) g0Var).f364905a.c());
        }
        if (!((Boolean) ((gi5.b) g0Var2.f383604o).a(g0Var2, vVarArr[13])).booleanValue() && kotlin.jvm.internal.o.b(g0Var, ti5.f0.f364874j)) {
            return false;
        }
        sb6.append(O(((ti5.r) g0Var).f364905a.b()));
        sb6.append(" ");
        return true;
    }

    @Override // vj5.c0
    public void m(boolean z16) {
        this.f383561d.m(z16);
    }

    public final void m0(List list, StringBuilder sb6) {
        g0 g0Var = this.f383561d;
        if (((Boolean) ((gi5.b) g0Var.f383612w).a(g0Var, g0.X[21])).booleanValue()) {
            return;
        }
        ArrayList arrayList = new ArrayList(0);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e2 e2Var = (e2) it.next();
            List upperBounds = e2Var.getUpperBounds();
            kotlin.jvm.internal.o.f(upperBounds, "getUpperBounds(...)");
            for (kk5.o0 o0Var : ph5.n0.P(upperBounds, 1)) {
                StringBuilder sb7 = new StringBuilder();
                sj5.g name = e2Var.getName();
                kotlin.jvm.internal.o.f(name, "getName(...)");
                sb7.append(u(name, false));
                sb7.append(" : ");
                kotlin.jvm.internal.o.d(o0Var);
                sb7.append(v(o0Var));
                arrayList.add(sb7.toString());
            }
        }
        if (!arrayList.isEmpty()) {
            sb6.append(" ");
            sb6.append(O("where"));
            sb6.append(" ");
            ph5.n0.d0(arrayList, sb6, ", ", null, null, 0, null, null, 124, null);
        }
    }

    @Override // vj5.c0
    public void n(k0 k0Var) {
        kotlin.jvm.internal.o.g(k0Var, "<set-?>");
        this.f383561d.n(k0Var);
    }

    public final boolean n0(kk5.o0 o0Var) {
        boolean z16;
        if (!qi5.j.h(o0Var)) {
            return false;
        }
        List listU0 = o0Var.u0();
        if ((listU0 instanceof Collection) && listU0.isEmpty()) {
            z16 = true;
        } else {
            Iterator it = listU0.iterator();
            while (it.hasNext()) {
                if (((kk5.l2) it.next()).a()) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        return z16;
    }

    @Override // vj5.c0
    public void o(e eVar) {
        kotlin.jvm.internal.o.g(eVar, "<set-?>");
        this.f383561d.o(eVar);
    }

    @Override // vj5.s
    public String p(ti5.m declarationDescriptor) {
        ti5.m mVarE;
        String str;
        kotlin.jvm.internal.o.g(declarationDescriptor, "declarationDescriptor");
        StringBuilder sb6 = new StringBuilder();
        declarationDescriptor.D(new t(this), sb6);
        g0 g0Var = this.f383561d;
        gi5.d dVar = g0Var.f383592c;
        ki5.v[] vVarArr = g0.X;
        if (((Boolean) ((gi5.b) dVar).a(g0Var, vVarArr[1])).booleanValue() && !(declarationDescriptor instanceof d1) && !(declarationDescriptor instanceof k1) && (mVarE = declarationDescriptor.e()) != null && !(mVarE instanceof v0)) {
            sb6.append(" ");
            int iOrdinal = B().ordinal();
            if (iOrdinal == 0) {
                str = "defined in";
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                str = "<i>defined in</i>";
            }
            sb6.append(str);
            sb6.append(" ");
            sj5.e eVarG = wj5.i.g(mVarE);
            kotlin.jvm.internal.o.f(eVarG, "getFqName(...)");
            sb6.append(eVarG.d() ? "root package" : t(eVarG));
            if (((Boolean) ((gi5.b) g0Var.f383593d).a(g0Var, vVarArr[2])).booleanValue() && (mVarE instanceof d1) && (declarationDescriptor instanceof ti5.p)) {
                ((ti5.p) declarationDescriptor).getSource().b().getClass();
            }
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // vj5.s
    public String q(ui5.c annotation, ui5.e eVar) throws IOException {
        ti5.n0 n0VarT;
        List listV;
        kotlin.jvm.internal.o.g(annotation, "annotation");
        StringBuilder sb6 = new StringBuilder();
        sb6.append('@');
        if (eVar != null) {
            sb6.append(eVar.f373296d + ':');
        }
        kk5.o0 type = annotation.getType();
        sb6.append(v(type));
        g0 g0Var = this.f383561d;
        if (g0Var.p().f383559d) {
            Map mapC = annotation.c();
            ph5.p0 p0Var = null;
            ti5.g gVarD = ((Boolean) ((gi5.b) g0Var.I).a(g0Var, g0.X[33])).booleanValue() ? ak5.f.d(annotation) : null;
            if (gVarD != null && (n0VarT = gVarD.t()) != null && (listV = ((wi5.j0) n0VarT).V()) != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listV) {
                    if (((s1) ((l2) obj)).s0()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(((wi5.v) ((l2) it.next())).getName());
                }
                p0Var = arrayList2;
            }
            if (p0Var == null) {
                p0Var = ph5.p0.f327427d;
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : p0Var) {
                kotlin.jvm.internal.o.d((sj5.g) obj2);
                if (!mapC.containsKey(r7)) {
                    arrayList3.add(obj2);
                }
            }
            ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
            Iterator it5 = arrayList3.iterator();
            while (it5.hasNext()) {
                arrayList4.add(((sj5.g) it5.next()).h() + " = ...");
            }
            Set<Map.Entry> setEntrySet = mapC.entrySet();
            ArrayList arrayList5 = new ArrayList(ph5.d0.q(setEntrySet, 10));
            for (Map.Entry entry : setEntrySet) {
                sj5.g gVar = (sj5.g) entry.getKey();
                yj5.g gVar2 = (yj5.g) entry.getValue();
                StringBuilder sb7 = new StringBuilder();
                sb7.append(gVar.h());
                sb7.append(" = ");
                sb7.append(!p0Var.contains(gVar) ? I(gVar2) : "...");
                arrayList5.add(sb7.toString());
            }
            List listB0 = ph5.n0.B0(ph5.n0.r0(arrayList4, arrayList5));
            if (g0Var.p().f383560e || (!listB0.isEmpty())) {
                ph5.n0.d0(listB0, sb6, ", ", "(", ")", 0, null, null, 112, null);
            }
        }
        if (D() && (s0.a(type) || (type.w0().i() instanceof ti5.z0))) {
            sb6.append(" /* annotation class not found */");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    @Override // vj5.s
    public String s(String lowerRendered, String upperRendered, qi5.o builtIns) {
        kotlin.jvm.internal.o.g(lowerRendered, "lowerRendered");
        kotlin.jvm.internal.o.g(upperRendered, "upperRendered");
        kotlin.jvm.internal.o.g(builtIns, "builtIns");
        if (p0.d(lowerRendered, upperRendered)) {
            if (!wk5.i0.w(upperRendered, "(", false)) {
                return lowerRendered.concat("!");
            }
            return "(" + lowerRendered + ")!";
        }
        e eVarY = y();
        ti5.g gVarJ = builtIns.j(qi5.w.C);
        if (gVarJ == null) {
            qi5.o.a(35);
            throw null;
        }
        String strA = eVarY.a(gVarJ, this);
        String strM0 = wk5.n0.m0(strA, "Collection", strA);
        String strC = p0.c(lowerRendered, strM0.concat("Mutable"), upperRendered, strM0, strM0.concat("(Mutable)"));
        if (strC != null) {
            return strC;
        }
        String strC2 = p0.c(lowerRendered, strM0.concat("MutableMap.MutableEntry"), upperRendered, strM0.concat("Map.Entry"), strM0.concat("(Mutable)Map.(Mutable)Entry"));
        if (strC2 != null) {
            return strC2;
        }
        e eVarY2 = y();
        ti5.g gVarK = builtIns.k("Array");
        kotlin.jvm.internal.o.f(gVarK, "getArray(...)");
        String strA2 = eVarY2.a(gVarK, this);
        String strM02 = wk5.n0.m0(strA2, "Array", strA2);
        String strC3 = p0.c(lowerRendered, strM02 + x("Array<"), upperRendered, strM02 + x("Array<out "), strM02 + x("Array<(out) "));
        if (strC3 != null) {
            return strC3;
        }
        return "(" + lowerRendered + ".." + upperRendered + ')';
    }

    @Override // vj5.s
    public String t(sj5.e fqName) {
        kotlin.jvm.internal.o.g(fqName, "fqName");
        List listF = fqName.f();
        kotlin.jvm.internal.o.f(listF, "pathSegments(...)");
        return x(p0.b(listF));
    }

    @Override // vj5.s
    public String u(sj5.g name, boolean z16) {
        kotlin.jvm.internal.o.g(name, "name");
        String strX = x(p0.a(name));
        g0 g0Var = this.f383561d;
        if (!((Boolean) ((gi5.b) g0Var.V).a(g0Var, g0.X[47])).booleanValue() || B() != o0.f383637e || !z16) {
            return strX;
        }
        return "<b>" + strX + "</b>";
    }

    @Override // vj5.s
    public String v(kk5.o0 type) {
        kotlin.jvm.internal.o.g(type, "type");
        StringBuilder sb6 = new StringBuilder();
        g0 g0Var = this.f383561d;
        V(sb6, (kk5.o0) ((di5.l) ((gi5.b) g0Var.f383614y).a(g0Var, g0.X[23])).invoke(type));
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String x(String str) {
        return B().a(str);
    }

    public e y() {
        g0 g0Var = this.f383561d;
        return (e) ((gi5.b) g0Var.f383591b).a(g0Var, g0.X[0]);
    }

    public Set z() {
        g0 g0Var = this.f383561d;
        return (Set) ((gi5.b) g0Var.f383594e).a(g0Var, g0.X[3]);
    }
}
