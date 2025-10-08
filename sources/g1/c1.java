package g1;

import f1.c5;

/* loaded from: classes12.dex */
public abstract class c1 {
    /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(boolean r10, h3.e r11, g1.y0 r12, j1.o r13, int r14) {
        /*
            java.lang.String r0 = "direction"
            kotlin.jvm.internal.o.g(r11, r0)
            java.lang.String r0 = "manager"
            kotlin.jvm.internal.o.g(r12, r0)
            java.lang.Object r0 = j1.e1.f275590a
            j1.y0 r13 = (j1.y0) r13
            r0 = -1344558920(0xffffffffafdba8b8, float:-3.995575E-10)
            r13.V(r0)
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r10)
            r1 = 511388516(0x1e7b2b64, float:1.3296802E-20)
            r13.U(r1)
            boolean r0 = r13.e(r0)
            boolean r1 = r13.e(r12)
            r0 = r0 | r1
            java.lang.Object r1 = r13.y()
            if (r0 != 0) goto L33
            int r0 = j1.o.f275753a
            java.lang.Object r0 = j1.n.f275719a
            if (r1 != r0) goto L3b
        L33:
            g1.r0 r1 = new g1.r0
            r1.<init>(r12, r10)
            r13.g0(r1)
        L3b:
            r0 = 0
            r13.o(r0)
            f1.l3 r1 = (f1.l3) r1
            long r2 = r12.i(r10)
            c3.e0 r0 = r12.j()
            long r4 = r0.f19283b
            boolean r5 = w2.m1.g(r4)
            int r0 = v1.t.f377779a1
            v1.p r0 = v1.p.f377778d
            g1.z0 r4 = new g1.z0
            r6 = 0
            r4.<init>(r1, r6)
            v1.t r6 = l2.x0.a(r0, r1, r4)
            r7 = 0
            int r0 = r14 << 3
            r1 = r0 & 112(0x70, float:1.57E-43)
            r4 = 196608(0x30000, float:2.75506E-40)
            r1 = r1 | r4
            r0 = r0 & 896(0x380, float:1.256E-42)
            r9 = r1 | r0
            r1 = r2
            r3 = r10
            r4 = r11
            r8 = r13
            g1.i.c(r1, r3, r4, r5, r6, r7, r8, r9)
            j1.e4 r13 = r13.q()
            if (r13 != 0) goto L77
            goto L80
        L77:
            g1.a1 r0 = new g1.a1
            r0.<init>(r10, r11, r12, r14)
            j1.k3 r13 = (j1.k3) r13
            r13.f275697d = r0
        L80:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: g1.c1.a(boolean, h3.e, g1.y0, j1.o, int):void");
    }

    public static final boolean b(y0 y0Var, boolean z16) {
        boolean z17;
        o2.z zVar;
        kotlin.jvm.internal.o.g(y0Var, "<this>");
        c5 c5Var = y0Var.f234898d;
        if (c5Var == null || (zVar = c5Var.f224978f) == null) {
            z17 = false;
        } else {
            o2.z zVarC = o2.a0.c(zVar);
            z1.g gVarB = o2.a0.b(zVar);
            float f16 = gVarB.f441013a;
            float f17 = gVarB.f441014b;
            q2.c1 c1Var = (q2.c1) zVarC;
            long jR0 = c1Var.r0(z1.f.a(f16, f17));
            float f18 = gVarB.f441015c;
            long jR02 = c1Var.r0(z1.f.a(f18, f17));
            float f19 = gVarB.f441016d;
            long jR03 = c1Var.r0(z1.f.a(f18, f19));
            long jR04 = c1Var.r0(z1.f.a(f16, f19));
            float fC = z1.e.c(jR0);
            float[] fArr = {z1.e.c(jR02), z1.e.c(jR04), z1.e.c(jR03)};
            for (int i16 = 0; i16 < 3; i16++) {
                fC = Math.min(fC, fArr[i16]);
            }
            float fD = z1.e.d(jR0);
            float[] fArr2 = {z1.e.d(jR02), z1.e.d(jR04), z1.e.d(jR03)};
            for (int i17 = 0; i17 < 3; i17++) {
                fD = Math.min(fD, fArr2[i17]);
            }
            float fC2 = z1.e.c(jR0);
            float[] fArr3 = {z1.e.c(jR02), z1.e.c(jR04), z1.e.c(jR03)};
            int i18 = 0;
            for (int i19 = 3; i18 < i19; i19 = 3) {
                fC2 = Math.max(fC2, fArr3[i18]);
                i18++;
            }
            float fD2 = z1.e.d(jR0);
            z17 = false;
            float[] fArr4 = {z1.e.d(jR02), z1.e.d(jR04), z1.e.d(jR03)};
            for (int i26 = 0; i26 < 3; i26++) {
                fD2 = Math.max(fD2, fArr4[i26]);
            }
            q2.c1 c1Var2 = (q2.c1) zVar;
            long jC0 = c1Var2.C0(z1.f.a(fC, fD));
            long jC02 = c1Var2.C0(z1.f.a(fC2, fD2));
            float fC3 = z1.e.c(jC0);
            float fD3 = z1.e.d(jC0);
            float fC4 = z1.e.c(jC02);
            float fD4 = z1.e.d(jC02);
            long jI = y0Var.i(z16);
            float fC5 = z1.e.c(jI);
            if (fC3 <= fC5 && fC5 <= fC4) {
                float fD5 = z1.e.d(jI);
                if (fD3 <= fD5 && fD5 <= fD4) {
                    return true;
                }
            }
        }
        return z17;
    }
}
