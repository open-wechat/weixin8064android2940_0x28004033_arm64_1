package o2;

/* loaded from: classes12.dex */
public abstract class l1 {

    /* renamed from: a */
    public static final k1 f316007a = new k1(null);

    /* renamed from: b */
    public static i3.s f316008b = i3.s.Ltr;

    /* renamed from: c */
    public static int f316009c;

    public static final int a(l1 l1Var) {
        ((k1) l1Var).getClass();
        return f316009c;
    }

    public static void b(l1 l1Var, m1 m1Var, int i16, int i17, float f16, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place");
        }
        if ((i18 & 4) != 0) {
            f16 = 0.0f;
        }
        l1Var.getClass();
        kotlin.jvm.internal.o.g(m1Var, "<this>");
        long jA = i3.n.a(i16, i17);
        long jQ = m1Var.q();
        m1Var.y(i3.n.a(((int) (jA >> 32)) + ((int) (jQ >> 32)), i3.m.b(jA) + i3.m.b(jQ)), f16, null);
    }

    public static /* synthetic */ void d(l1 l1Var, m1 m1Var, long j16, float f16, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: place-70tqf50");
        }
        if ((i16 & 2) != 0) {
            f16 = 0.0f;
        }
        l1Var.c(m1Var, j16, f16);
    }

    public static void e(l1 l1Var, m1 m1Var, int i16, int i17, float f16, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelative");
        }
        if ((i18 & 4) != 0) {
            f16 = 0.0f;
        }
        l1Var.getClass();
        kotlin.jvm.internal.o.g(m1Var, "<this>");
        long jA = i3.n.a(i16, i17);
        if (f316008b == i3.s.Ltr || a(l1Var) == 0) {
            long jQ = m1Var.q();
            m1Var.y(i3.n.a(((int) (jA >> 32)) + ((int) (jQ >> 32)), i3.m.b(jA) + i3.m.b(jQ)), f16, null);
        } else {
            long jA2 = i3.n.a((a(l1Var) - ((int) (m1Var.f316014f >> 32))) - ((int) (jA >> 32)), i3.m.b(jA));
            long jQ2 = m1Var.q();
            m1Var.y(i3.n.a(((int) (jA2 >> 32)) + ((int) (jQ2 >> 32)), i3.m.b(jA2) + i3.m.b(jQ2)), f16, null);
        }
    }

    public static void f(l1 l1Var, m1 m1Var, int i16, int i17, float f16, di5.l layerBlock, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer");
        }
        if ((i18 & 4) != 0) {
            f16 = 0.0f;
        }
        if ((i18 & 8) != 0) {
            int i19 = o1.f316026b;
            layerBlock = n1.f316018d;
        }
        l1Var.getClass();
        kotlin.jvm.internal.o.g(m1Var, "<this>");
        kotlin.jvm.internal.o.g(layerBlock, "layerBlock");
        long jA = i3.n.a(i16, i17);
        if (f316008b == i3.s.Ltr || a(l1Var) == 0) {
            long jQ = m1Var.q();
            m1Var.y(i3.n.a(((int) (jA >> 32)) + ((int) (jQ >> 32)), i3.m.b(jA) + i3.m.b(jQ)), f16, layerBlock);
        } else {
            long jA2 = i3.n.a((a(l1Var) - ((int) (m1Var.f316014f >> 32))) - ((int) (jA >> 32)), i3.m.b(jA));
            long jQ2 = m1Var.q();
            m1Var.y(i3.n.a(((int) (jA2 >> 32)) + ((int) (jQ2 >> 32)), i3.m.b(jA2) + i3.m.b(jQ2)), f16, layerBlock);
        }
    }

    public static void g(l1 l1Var, m1 placeRelativeWithLayer, long j16, float f16, di5.l layerBlock, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeRelativeWithLayer-aW-9-wM");
        }
        if ((i16 & 2) != 0) {
            f16 = 0.0f;
        }
        if ((i16 & 4) != 0) {
            int i17 = o1.f316026b;
            layerBlock = n1.f316018d;
        }
        l1Var.getClass();
        kotlin.jvm.internal.o.g(placeRelativeWithLayer, "$this$placeRelativeWithLayer");
        kotlin.jvm.internal.o.g(layerBlock, "layerBlock");
        if (f316008b == i3.s.Ltr || a(l1Var) == 0) {
            long jQ = placeRelativeWithLayer.q();
            placeRelativeWithLayer.y(i3.n.a(((int) (j16 >> 32)) + ((int) (jQ >> 32)), i3.m.b(j16) + i3.m.b(jQ)), f16, layerBlock);
        } else {
            long jA = i3.n.a((a(l1Var) - ((int) (placeRelativeWithLayer.f316014f >> 32))) - ((int) (j16 >> 32)), i3.m.b(j16));
            long jQ2 = placeRelativeWithLayer.q();
            placeRelativeWithLayer.y(i3.n.a(((int) (jA >> 32)) + ((int) (jQ2 >> 32)), i3.m.b(jA) + i3.m.b(jQ2)), f16, layerBlock);
        }
    }

    public static void h(l1 l1Var, m1 m1Var, int i16, int i17, float f16, di5.l layerBlock, int i18, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer");
        }
        if ((i18 & 4) != 0) {
            f16 = 0.0f;
        }
        if ((i18 & 8) != 0) {
            int i19 = o1.f316026b;
            layerBlock = n1.f316018d;
        }
        l1Var.getClass();
        kotlin.jvm.internal.o.g(m1Var, "<this>");
        kotlin.jvm.internal.o.g(layerBlock, "layerBlock");
        long jA = i3.n.a(i16, i17);
        long jQ = m1Var.q();
        m1Var.y(i3.n.a(((int) (jA >> 32)) + ((int) (jQ >> 32)), i3.m.b(jA) + i3.m.b(jQ)), f16, layerBlock);
    }

    public static /* synthetic */ void j(l1 l1Var, m1 m1Var, long j16, float f16, di5.l lVar, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: placeWithLayer-aW-9-wM");
        }
        if ((i16 & 2) != 0) {
            f16 = 0.0f;
        }
        float f17 = f16;
        if ((i16 & 4) != 0) {
            int i17 = o1.f316026b;
            lVar = n1.f316018d;
        }
        l1Var.i(m1Var, j16, f17, lVar);
    }

    public final void c(m1 place, long j16, float f16) {
        kotlin.jvm.internal.o.g(place, "$this$place");
        long jQ = place.q();
        place.y(i3.n.a(((int) (j16 >> 32)) + ((int) (jQ >> 32)), i3.m.b(j16) + i3.m.b(jQ)), f16, null);
    }

    public final void i(m1 placeWithLayer, long j16, float f16, di5.l layerBlock) {
        kotlin.jvm.internal.o.g(placeWithLayer, "$this$placeWithLayer");
        kotlin.jvm.internal.o.g(layerBlock, "layerBlock");
        long jQ = placeWithLayer.q();
        placeWithLayer.y(i3.n.a(((int) (j16 >> 32)) + ((int) (jQ >> 32)), i3.m.b(j16) + i3.m.b(jQ)), f16, layerBlock);
    }
}
