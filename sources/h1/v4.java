package h1;

import j1.g5;

/* loaded from: classes12.dex */
public abstract class v4 {

    /* renamed from: a */
    public static final j1.g3 f257790a = new j1.b2(g5.f275617a, p4.f257644d);

    public static final void a(w2.o1 value, di5.p content, j1.o oVar, int i16) {
        int i17;
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(content, "content");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var = (j1.y0) oVar;
        y0Var.V(1772272796);
        if ((i16 & 14) == 0) {
            i17 = (y0Var.e(value) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 112) == 0) {
            i17 |= y0Var.e(content) ? 32 : 16;
        }
        if ((i17 & 91) == 18 && y0Var.v()) {
            y0Var.O();
        } else {
            j1.g3 g3Var = f257790a;
            j1.n1.a(new j1.h3[]{g3Var.b(((w2.o1) y0Var.i(g3Var)).c(value))}, content, y0Var, (i17 & 112) | 8);
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new q4(value, content, i16);
    }

    /* JADX WARN: Removed duplicated region for block: B:292:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:323:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:332:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:343:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:384:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:405:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:406:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:416:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:419:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:420:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:461:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:464:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:465:0x0299  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x02b7  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:483:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x02cf  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:495:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:496:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:498:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:499:0x02e8  */
    /* JADX WARN: Removed duplicated region for block: B:501:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:502:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:504:0x02f8  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:508:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:509:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:513:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:514:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:516:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:517:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:529:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:531:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(w2.d r59, v1.t r60, long r61, long r63, b3.p r65, b3.r r66, b3.h r67, long r68, h3.g r70, h3.f r71, long r72, int r74, boolean r75, int r76, java.util.Map r77, di5.l r78, w2.o1 r79, j1.o r80, int r81, int r82, int r83) {
        /*
            Method dump skipped, instructions count: 1072
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.v4.b(w2.d, v1.t, long, long, b3.p, b3.r, b3.h, long, h3.g, h3.f, long, int, boolean, int, java.util.Map, di5.l, w2.o1, j1.o, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:280:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:331:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:340:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:361:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:381:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:393:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:403:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:414:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:421:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:424:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:430:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:439:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:440:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:441:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:444:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:450:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0293  */
    /* JADX WARN: Removed duplicated region for block: B:453:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:456:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x02a1  */
    /* JADX WARN: Removed duplicated region for block: B:459:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:460:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:462:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:463:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:466:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:468:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:471:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:472:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:474:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:475:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:477:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:478:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:480:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:481:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:485:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:489:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:490:0x030e  */
    /* JADX WARN: Removed duplicated region for block: B:492:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:505:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:507:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void c(java.lang.String r55, v1.t r56, long r57, long r59, b3.p r61, b3.r r62, b3.h r63, long r64, h3.g r66, h3.f r67, long r68, int r70, boolean r71, int r72, di5.l r73, w2.o1 r74, j1.o r75, int r76, int r77, int r78) {
        /*
            Method dump skipped, instructions count: 1023
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.v4.c(java.lang.String, v1.t, long, long, b3.p, b3.r, b3.h, long, h3.g, h3.f, long, int, boolean, int, di5.l, w2.o1, j1.o, int, int, int):void");
    }
}
