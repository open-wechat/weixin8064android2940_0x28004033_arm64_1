package pk5;

import ak5.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kk5.b3;
import kk5.c2;
import kk5.d3;
import kk5.h0;
import kk5.l2;
import kk5.o0;
import kk5.r0;
import kk5.v2;
import kk5.z0;
import kk5.z2;
import kotlin.jvm.internal.o;
import lk5.g;
import lk5.v;
import oh5.j;
import oh5.l;
import ph5.n0;
import ti5.e2;

/* loaded from: classes14.dex */
public abstract class d {
    public static final a a(o0 type) {
        Object objB;
        e eVar;
        o.g(type, "type");
        if (h0.b(type)) {
            a aVarA = a(h0.c(type));
            a aVarA2 = a(h0.d(type));
            return new a(b3.b(r0.a(h0.c((o0) aVarA.f328091a), h0.d((o0) aVarA2.f328091a)), type), b3.b(r0.a(h0.c((o0) aVarA.f328092b), h0.d((o0) aVarA2.f328092b)), type));
        }
        c2 c2VarW0 = type.w0();
        boolean z16 = true;
        if (type.w0() instanceof xj5.b) {
            o.e(c2VarW0, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.calls.inference.CapturedTypeConstructor");
            l2 projection = ((xj5.b) c2VarW0).getProjection();
            o0 type2 = projection.getType();
            o.f(type2, "getType(...)");
            o0 o0VarJ = z2.j(type2, type.x0());
            o.f(o0VarJ, "makeNullableIfNeeded(...)");
            int iOrdinal = projection.b().ordinal();
            if (iOrdinal == 1) {
                z0 z0VarP = ok5.c.e(type).p();
                o.f(z0VarP, "getNullableAnyType(...)");
                return new a(o0VarJ, z0VarP);
            }
            if (iOrdinal != 2) {
                throw new AssertionError("Only nontrivial projections should have been captured, not: " + projection);
            }
            z0 z0VarO = ok5.c.e(type).o();
            o.f(z0VarO, "getNothingType(...)");
            o0 o0VarJ2 = z2.j(z0VarO, type.x0());
            o.f(o0VarJ2, "makeNullableIfNeeded(...)");
            return new a(o0VarJ2, o0VarJ);
        }
        if (type.u0().isEmpty() || type.u0().size() != c2VarW0.getParameters().size()) {
            return new a(type, type);
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List listU0 = type.u0();
        List parameters = c2VarW0.getParameters();
        o.f(parameters, "getParameters(...)");
        Iterator it = ((ArrayList) n0.X0(listU0, parameters)).iterator();
        while (it.hasNext()) {
            l lVar = (l) it.next();
            l2 l2Var = (l2) lVar.f319907d;
            e2 e2Var = (e2) lVar.f319908e;
            o.d(e2Var);
            d3 d3VarR = e2Var.r();
            if (d3VarR == null) {
                v2.a(35);
                throw null;
            }
            if (l2Var == null) {
                v2.a(36);
                throw null;
            }
            v2 v2Var = v2.f291222b;
            int iOrdinal2 = (l2Var.a() ? d3.f291136h : v2.b(d3VarR, l2Var.b())).ordinal();
            if (iOrdinal2 == 0) {
                o0 type3 = l2Var.getType();
                o.f(type3, "getType(...)");
                o0 type4 = l2Var.getType();
                o.f(type4, "getType(...)");
                eVar = new e(e2Var, type3, type4);
            } else if (iOrdinal2 == 1) {
                o0 type5 = l2Var.getType();
                o.f(type5, "getType(...)");
                z0 z0VarP2 = f.e(e2Var).p();
                o.f(z0VarP2, "getNullableAnyType(...)");
                eVar = new e(e2Var, type5, z0VarP2);
            } else {
                if (iOrdinal2 != 2) {
                    throw new j();
                }
                z0 z0VarO2 = f.e(e2Var).o();
                o.f(z0VarO2, "getNothingType(...)");
                o0 type6 = l2Var.getType();
                o.f(type6, "getType(...)");
                eVar = new e(e2Var, z0VarO2, type6);
            }
            if (l2Var.a()) {
                arrayList.add(eVar);
                arrayList2.add(eVar);
            } else {
                a aVarA3 = a(eVar.f328095b);
                o0 o0Var = (o0) aVarA3.f328091a;
                o0 o0Var2 = (o0) aVarA3.f328092b;
                a aVarA4 = a(eVar.f328096c);
                o0 o0Var3 = (o0) aVarA4.f328091a;
                o0 o0Var4 = (o0) aVarA4.f328092b;
                e2 e2Var2 = eVar.f328094a;
                e eVar2 = new e(e2Var2, o0Var2, o0Var3);
                e eVar3 = new e(e2Var2, o0Var, o0Var4);
                arrayList.add(eVar2);
                arrayList2.add(eVar3);
            }
        }
        if (arrayList.isEmpty()) {
            z16 = false;
        } else {
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                ((e) it5.next()).getClass();
                if (!((v) g.f298616a).b(r2.f328095b, r2.f328096c)) {
                    break;
                }
            }
            z16 = false;
        }
        if (z16) {
            objB = ok5.c.e(type).o();
            o.f(objB, "getNothingType(...)");
        } else {
            objB = b(type, arrayList);
        }
        return new a(objB, b(type, arrayList2));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final kk5.o0 b(kk5.o0 r7, java.util.List r8) {
        /*
            java.util.List r0 = r7.u0()
            r0.size()
            r8.size()
            java.util.ArrayList r2 = new java.util.ArrayList
            r0 = 10
            int r0 = ph5.d0.q(r8, r0)
            r2.<init>(r0)
            java.util.Iterator r8 = r8.iterator()
        L19:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto La8
            java.lang.Object r0 = r8.next()
            pk5.e r0 = (pk5.e) r0
            r0.getClass()
            lk5.g r1 = lk5.g.f298616a
            lk5.v r1 = (lk5.v) r1
            kk5.o0 r3 = r0.f328095b
            kk5.o0 r4 = r0.f328096c
            r1.b(r3, r4)
            kk5.o0 r1 = r0.f328095b
            kk5.o0 r3 = r0.f328096c
            boolean r4 = kotlin.jvm.internal.o.b(r1, r3)
            if (r4 != 0) goto L9d
            ti5.e2 r0 = r0.f328094a
            kk5.d3 r4 = r0.r()
            kk5.d3 r5 = kk5.d3.f291135g
            if (r4 != r5) goto L48
            goto L9d
        L48:
            boolean r4 = qi5.o.F(r1)
            if (r4 == 0) goto L64
            kk5.d3 r4 = r0.r()
            if (r4 == r5) goto L64
            kk5.n2 r1 = new kk5.n2
            kk5.d3 r4 = kk5.d3.f291136h
            kk5.d3 r0 = r0.r()
            if (r4 != r0) goto L60
            kk5.d3 r4 = kk5.d3.f291134f
        L60:
            r1.<init>(r4, r3)
            goto La3
        L64:
            if (r3 == 0) goto L96
            boolean r4 = qi5.o.y(r3)
            if (r4 == 0) goto L74
            boolean r4 = r3.x0()
            if (r4 == 0) goto L74
            r4 = 1
            goto L75
        L74:
            r4 = 0
        L75:
            if (r4 == 0) goto L86
            kk5.n2 r3 = new kk5.n2
            kk5.d3 r0 = r0.r()
            if (r5 != r0) goto L81
            kk5.d3 r5 = kk5.d3.f291134f
        L81:
            r3.<init>(r5, r1)
            r1 = r3
            goto La3
        L86:
            kk5.n2 r1 = new kk5.n2
            kk5.d3 r4 = kk5.d3.f291136h
            kk5.d3 r0 = r0.r()
            if (r4 != r0) goto L92
            kk5.d3 r4 = kk5.d3.f291134f
        L92:
            r1.<init>(r4, r3)
            goto La3
        L96:
            r7 = 141(0x8d, float:1.98E-43)
            qi5.o.a(r7)
            r7 = 0
            throw r7
        L9d:
            kk5.n2 r0 = new kk5.n2
            r0.<init>(r1)
            r1 = r0
        La3:
            r2.add(r1)
            goto L19
        La8:
            r3 = 0
            r4 = 0
            r5 = 6
            r6 = 0
            r1 = r7
            kk5.o0 r7 = kk5.r2.c(r1, r2, r3, r4, r5, r6)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: pk5.d.b(kk5.o0, java.util.List):kk5.o0");
    }
}
