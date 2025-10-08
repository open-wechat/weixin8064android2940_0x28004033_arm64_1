package b1;

import j1.e4;
import j1.k3;

/* loaded from: classes12.dex */
public abstract class k0 {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:264:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:294:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:315:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:325:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:335:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:377:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:388:0x0305  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x035f A[LOOP:0: B:390:0x035b->B:392:0x035f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x03e5 A[LOOP:1: B:400:0x03e2->B:402:0x03e5, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:409:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:412:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0422  */
    /* JADX WARN: Removed duplicated region for block: B:418:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x0458  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x04a0  */
    /* JADX WARN: Type inference failed for: r0v57 */
    /* JADX WARN: Type inference failed for: r0v58 */
    /* JADX WARN: Type inference failed for: r0v63, types: [b1.h2] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void a(v1.t r29, b1.r1 r30, di5.p r31, z0.d2 r32, boolean r33, boolean r34, x0.q1 r35, boolean r36, z0.l r37, z0.d r38, di5.l r39, j1.o r40, int r41, int r42, int r43) {
        /*
            Method dump skipped, instructions count: 1222
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: b1.k0.a(v1.t, b1.r1, di5.p, z0.d2, boolean, boolean, x0.q1, boolean, z0.l, z0.d, di5.l, j1.o, int, int, int):void");
    }

    public static final void b(q qVar, r1 r1Var, j1.o oVar, int i16) {
        int i17;
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(950944068);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(qVar) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(r1Var) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            s sVar = (s) qVar;
            if (sVar.e() > 0) {
                r1Var.i(sVar);
            }
        }
        e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((k3) e4VarQ).f275697d = new e0(qVar, r1Var, i16);
    }
}
