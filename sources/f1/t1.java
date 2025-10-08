package f1;

import java.util.List;

/* loaded from: classes12.dex */
public abstract class t1 {

    /* renamed from: a, reason: collision with root package name */
    public static final oh5.l f225307a;

    static {
        ph5.p0 p0Var = ph5.p0.f327427d;
        f225307a = new oh5.l(p0Var, p0Var);
    }

    public static final void a(w2.d text, List inlineContents, j1.o oVar, int i16) {
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(inlineContents, "inlineContents");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(-110905764);
        int size = inlineContents.size();
        for (int i17 = 0; i17 < size; i17++) {
            w2.c cVar = (w2.c) inlineContents.get(i17);
            di5.q qVar = (di5.q) cVar.f388472a;
            r1 r1Var = r1.f225278a;
            y0Var.U(-1323940314);
            int i18 = v1.t.f377779a1;
            v1.p pVar = v1.p.f377778d;
            i3.f fVar = (i3.f) y0Var.i(androidx.compose.ui.platform.m2.f6320e);
            i3.s sVar = (i3.s) y0Var.i(androidx.compose.ui.platform.m2.f6326k);
            androidx.compose.ui.platform.q4 q4Var = (androidx.compose.ui.platform.q4) y0Var.i(androidx.compose.ui.platform.m2.f6330o);
            q2.f fVar2 = q2.g.P0;
            fVar2.getClass();
            di5.a aVar = q2.f.f332387b;
            di5.q qVarA = o2.f0.a(pVar);
            if (!(y0Var.f275858b instanceof j1.e)) {
                j1.l.a();
                throw null;
            }
            y0Var.X();
            if (y0Var.L) {
                y0Var.j(aVar);
            } else {
                y0Var.i0();
            }
            y0Var.f275881y = false;
            fVar2.getClass();
            j1.h5.a(y0Var, r1Var, q2.f.f332390e);
            fVar2.getClass();
            j1.h5.a(y0Var, fVar, q2.f.f332389d);
            fVar2.getClass();
            j1.h5.a(y0Var, sVar, q2.f.f332391f);
            fVar2.getClass();
            j1.h5.a(y0Var, q4Var, q2.f.f332392g);
            y0Var.n();
            ((q1.h) qVarA).invoke(new j1.h4(y0Var), y0Var, 0);
            y0Var.U(2058660585);
            y0Var.U(-72427749);
            qVar.invoke(text.subSequence(cVar.f388473b, cVar.f388474c).f388478d, y0Var, 0);
            y0Var.o(false);
            y0Var.o(false);
            y0Var.o(true);
            y0Var.o(false);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ != null) {
            ((j1.k3) e4VarQ).f275697d = new s1(text, inlineContents, i16);
        }
        Object obj2 = j1.e1.f275590a;
    }

    public static final k3 b(k3 current, w2.d text, w2.o1 style, i3.f density, b3.g fontFamilyResolver, boolean z16, int i16, int i17, List placeholders) {
        kotlin.jvm.internal.o.g(current, "current");
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(style, "style");
        kotlin.jvm.internal.o.g(density, "density");
        kotlin.jvm.internal.o.g(fontFamilyResolver, "fontFamilyResolver");
        kotlin.jvm.internal.o.g(placeholders, "placeholders");
        if (kotlin.jvm.internal.o.b(current.f225143a, text) && kotlin.jvm.internal.o.b(current.f225144b, style)) {
            if (current.f225146d == z16) {
                if (current.f225147e == i16) {
                    if (current.f225145c == i17 && kotlin.jvm.internal.o.b(current.f225148f, density) && kotlin.jvm.internal.o.b(current.f225150h, placeholders) && current.f225149g == fontFamilyResolver) {
                        return current;
                    }
                }
                return new k3(text, style, i17, z16, i16, density, fontFamilyResolver, placeholders, null);
            }
            return new k3(text, style, i17, z16, i16, density, fontFamilyResolver, placeholders, null);
        }
        return new k3(text, style, i17, z16, i16, density, fontFamilyResolver, placeholders, null);
    }
}
