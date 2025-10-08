package h1;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/* loaded from: classes12.dex */
public final class h1 implements o2.s0 {

    /* renamed from: a */
    public final di5.l f257471a;

    /* renamed from: b */
    public final boolean f257472b;

    /* renamed from: c */
    public final float f257473c;

    /* renamed from: d */
    public final z0.d2 f257474d;

    public h1(di5.l onLabelMeasured, boolean z16, float f16, z0.d2 paddingValues) {
        kotlin.jvm.internal.o.g(onLabelMeasured, "onLabelMeasured");
        kotlin.jvm.internal.o.g(paddingValues, "paddingValues");
        this.f257471a = onLabelMeasured;
        this.f257472b = z16;
        this.f257473c = f16;
        this.f257474d = paddingValues;
    }

    @Override // o2.s0
    public int a(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        return g(measurables, i16, g1.f257447d);
    }

    @Override // o2.s0
    public o2.t0 b(o2.w0 measure, List measurables, long j16) {
        Object next;
        Object next2;
        Object next3;
        Object next4;
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        int iJ = measure.J(((z0.e2) this.f257474d).f440774d);
        long jA = i3.c.a(j16, 0, 0, 0, 0, 10, null);
        Iterator it = measurables.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(o2.c0.a((o2.q0) next), "Leading")) {
                break;
            }
        }
        o2.q0 q0Var = (o2.q0) next;
        o2.m1 m1VarP = q0Var != null ? q0Var.p(jA) : null;
        int iE = b4.e(m1VarP) + 0;
        Iterator it5 = measurables.iterator();
        while (true) {
            if (!it5.hasNext()) {
                next2 = null;
                break;
            }
            next2 = it5.next();
            if (kotlin.jvm.internal.o.b(o2.c0.a((o2.q0) next2), "Trailing")) {
                break;
            }
        }
        o2.q0 q0Var2 = (o2.q0) next2;
        o2.m1 m1VarP2 = q0Var2 != null ? q0Var2.p(i3.d.f(jA, -iE, 0)) : null;
        int i16 = -(iE + b4.e(m1VarP2));
        int i17 = -iJ;
        long jF = i3.d.f(jA, i16, i17);
        Iterator it6 = measurables.iterator();
        while (true) {
            if (!it6.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it6.next();
            if (kotlin.jvm.internal.o.b(o2.c0.a((o2.q0) next3), "Label")) {
                break;
            }
        }
        o2.q0 q0Var3 = (o2.q0) next3;
        o2.m1 m1VarP3 = q0Var3 != null ? q0Var3.p(jF) : null;
        if (m1VarP3 != null) {
            this.f257471a.invoke(new z1.k(z1.l.a(m1VarP3.f316012d, m1VarP3.f316013e)));
        }
        long jA2 = i3.c.a(i3.d.f(j16, i16, i17 - Math.max(b4.d(m1VarP3) / 2, iJ)), 0, 0, 0, 0, 11, null);
        Iterator it7 = measurables.iterator();
        while (it7.hasNext()) {
            o2.q0 q0Var4 = (o2.q0) it7.next();
            if (kotlin.jvm.internal.o.b(o2.c0.a(q0Var4), "TextField")) {
                o2.m1 m1VarP4 = q0Var4.p(jA2);
                long jA3 = i3.c.a(jA2, 0, 0, 0, 0, 14, null);
                Iterator it8 = measurables.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it8.next();
                    if (kotlin.jvm.internal.o.b(o2.c0.a((o2.q0) next4), "Hint")) {
                        break;
                    }
                }
                o2.q0 q0Var5 = (o2.q0) next4;
                o2.m1 m1VarP5 = q0Var5 != null ? q0Var5.p(jA3) : null;
                int iMax = Math.max(b4.e(m1VarP) + Math.max(m1VarP4.f316012d, Math.max(b4.e(m1VarP3), b4.e(m1VarP5))) + b4.e(m1VarP2), i3.c.j(j16));
                int iC = b1.c(b4.d(m1VarP), b4.d(m1VarP2), m1VarP4.f316013e, b4.d(m1VarP3), b4.d(m1VarP5), j16, measure.getDensity(), this.f257474d);
                Iterator it9 = measurables.iterator();
                while (it9.hasNext()) {
                    o2.q0 q0Var6 = (o2.q0) it9.next();
                    if (kotlin.jvm.internal.o.b(o2.c0.a(q0Var6), "border")) {
                        return o2.u0.b(measure, iMax, iC, null, new e1(iC, iMax, m1VarP, m1VarP2, m1VarP4, m1VarP3, m1VarP5, q0Var6.p(i3.d.a(iMax != Integer.MAX_VALUE ? iMax : 0, iMax, iC != Integer.MAX_VALUE ? iC : 0, iC)), this, measure), 4, null);
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    @Override // o2.s0
    public int c(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        return f(uVar, measurables, i16, c1.f257374d);
    }

    @Override // o2.s0
    public int d(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        return f(uVar, measurables, i16, f1.f257426d);
    }

    @Override // o2.s0
    public int e(o2.u uVar, List measurables, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurables, "measurables");
        return g(measurables, i16, d1.f257395d);
    }

    public final int f(o2.u uVar, List list, int i16, di5.p pVar) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        for (Object obj2 : list) {
            if (kotlin.jvm.internal.o.b(b4.c((o2.t) obj2), "TextField")) {
                int iIntValue = ((Number) pVar.invoke(obj2, Integer.valueOf(i16))).intValue();
                Iterator it = list.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(b4.c((o2.t) next), "Label")) {
                        break;
                    }
                }
                o2.t tVar = (o2.t) next;
                int iIntValue2 = tVar != null ? ((Number) pVar.invoke(tVar, Integer.valueOf(i16))).intValue() : 0;
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    if (kotlin.jvm.internal.o.b(b4.c((o2.t) next2), "Trailing")) {
                        break;
                    }
                }
                o2.t tVar2 = (o2.t) next2;
                int iIntValue3 = tVar2 != null ? ((Number) pVar.invoke(tVar2, Integer.valueOf(i16))).intValue() : 0;
                Iterator it6 = list.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it6.next();
                    if (kotlin.jvm.internal.o.b(b4.c((o2.t) next3), "Leading")) {
                        break;
                    }
                }
                o2.t tVar3 = (o2.t) next3;
                int iIntValue4 = tVar3 != null ? ((Number) pVar.invoke(tVar3, Integer.valueOf(i16))).intValue() : 0;
                Iterator it7 = list.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        break;
                    }
                    Object next4 = it7.next();
                    if (kotlin.jvm.internal.o.b(b4.c((o2.t) next4), "Hint")) {
                        obj = next4;
                        break;
                    }
                }
                o2.t tVar4 = (o2.t) obj;
                return b1.c(iIntValue4, iIntValue3, iIntValue, iIntValue2, tVar4 != null ? ((Number) pVar.invoke(tVar4, Integer.valueOf(i16))).intValue() : 0, b4.f257369a, uVar.getDensity(), this.f257474d);
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }

    public final int g(List list, int i16, di5.p pVar) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        for (Object obj2 : list) {
            if (kotlin.jvm.internal.o.b(b4.c((o2.t) obj2), "TextField")) {
                int iIntValue = ((Number) pVar.invoke(obj2, Integer.valueOf(i16))).intValue();
                Iterator it = list.iterator();
                while (true) {
                    obj = null;
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (kotlin.jvm.internal.o.b(b4.c((o2.t) next), "Label")) {
                        break;
                    }
                }
                o2.t tVar = (o2.t) next;
                int iIntValue2 = tVar != null ? ((Number) pVar.invoke(tVar, Integer.valueOf(i16))).intValue() : 0;
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    if (kotlin.jvm.internal.o.b(b4.c((o2.t) next2), "Trailing")) {
                        break;
                    }
                }
                o2.t tVar2 = (o2.t) next2;
                int iIntValue3 = tVar2 != null ? ((Number) pVar.invoke(tVar2, Integer.valueOf(i16))).intValue() : 0;
                Iterator it6 = list.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it6.next();
                    if (kotlin.jvm.internal.o.b(b4.c((o2.t) next3), "Leading")) {
                        break;
                    }
                }
                o2.t tVar3 = (o2.t) next3;
                int iIntValue4 = tVar3 != null ? ((Number) pVar.invoke(tVar3, Integer.valueOf(i16))).intValue() : 0;
                Iterator it7 = list.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        break;
                    }
                    Object next4 = it7.next();
                    if (kotlin.jvm.internal.o.b(b4.c((o2.t) next4), "Hint")) {
                        obj = next4;
                        break;
                    }
                }
                o2.t tVar4 = (o2.t) obj;
                return Math.max(iIntValue4 + Math.max(iIntValue, Math.max(iIntValue2, tVar4 != null ? ((Number) pVar.invoke(tVar4, Integer.valueOf(i16))).intValue() : 0)) + iIntValue3, i3.c.j(b4.f257369a));
            }
        }
        throw new NoSuchElementException("Collection contains no element matching the predicate.");
    }
}
