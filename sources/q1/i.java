package q1;

import j1.n;
import j1.o;
import j1.y0;

/* loaded from: classes12.dex */
public abstract class i {
    public static final int a(int i16, int i17) {
        return i16 << (((i17 % 10) * 3) + 1);
    }

    public static final a b(o composer, int i16, boolean z16, Object block) {
        h hVar;
        kotlin.jvm.internal.o.g(composer, "composer");
        kotlin.jvm.internal.o.g(block, "block");
        y0 y0Var = (y0) composer;
        y0Var.U(i16);
        Object objY = y0Var.y();
        int i17 = o.f275753a;
        if (objY == n.f275719a) {
            hVar = new h(i16, z16);
            y0Var.g0(hVar);
        } else {
            if (objY == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            }
            hVar = (h) objY;
        }
        hVar.j(block);
        y0Var.o(false);
        return hVar;
    }

    public static final a c(int i16, boolean z16, Object block) {
        kotlin.jvm.internal.o.g(block, "block");
        h hVar = new h(i16, z16);
        hVar.j(block);
        return hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean d(j1.i3 r4, j1.i3 r5) {
        /*
            java.lang.String r0 = "other"
            kotlin.jvm.internal.o.g(r5, r0)
            r0 = 1
            if (r4 == 0) goto L3d
            boolean r1 = r4 instanceof j1.k3
            r2 = 0
            if (r1 == 0) goto L3c
            boolean r1 = r5 instanceof j1.k3
            if (r1 == 0) goto L3c
            r1 = r4
            j1.k3 r1 = (j1.k3) r1
            j1.j1 r3 = r1.f275694a
            if (r3 == 0) goto L26
            j1.d r3 = r1.f275696c
            if (r3 == 0) goto L21
            boolean r3 = r3.a()
            goto L22
        L21:
            r3 = r2
        L22:
            if (r3 == 0) goto L26
            r3 = r0
            goto L27
        L26:
            r3 = r2
        L27:
            if (r3 == 0) goto L3d
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 != 0) goto L3d
            j1.d r4 = r1.f275696c
            j1.k3 r5 = (j1.k3) r5
            j1.d r5 = r5.f275696c
            boolean r4 = kotlin.jvm.internal.o.b(r4, r5)
            if (r4 == 0) goto L3c
            goto L3d
        L3c:
            r0 = r2
        L3d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.i.d(j1.i3, j1.i3):boolean");
    }
}
