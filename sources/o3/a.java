package o3;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes15.dex */
public abstract class a {
    public static int a(k kVar, int i16) {
        List list;
        int i17 = i16 * 2;
        if (i16 == 0) {
            list = kVar.f316201d;
        } else if (i16 == 1) {
            list = kVar.f316202e;
        } else {
            kVar.getClass();
            list = null;
        }
        int size = list.size();
        int iMax = 0;
        for (int i18 = 0; i18 < size; i18++) {
            i iVar = (i) list.get(i18);
            g[] gVarArr = iVar.A;
            g gVar = gVarArr[i17 + 1].f316135d;
            iMax = Math.max(iMax, b(iVar, i16, gVar == null || !(gVarArr[i17].f316135d == null || gVar == null), 0));
        }
        kVar.f316200c[i16] = iMax;
        return iMax;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int b(i iVar, int i16, boolean z16, int i17) {
        int iH;
        int i18;
        int i19;
        int i26;
        int i27;
        int iL;
        int i28;
        int i29;
        int i36;
        g gVar;
        i iVar2;
        boolean z17;
        int i37;
        if (!iVar.f316148a0) {
            return 0;
        }
        g gVar2 = iVar.f316177w;
        boolean z18 = gVar2.f316135d != null && i16 == 1;
        if (z16) {
            i18 = iVar.Q;
            iH = iVar.h() - iVar.Q;
            i26 = i16 * 2;
            i19 = i26 + 1;
        } else {
            int iH2 = iVar.h();
            iH = iVar.Q;
            i18 = iH2 - iH;
            i19 = i16 * 2;
            i26 = i19 + 1;
        }
        g[] gVarArr = iVar.A;
        if (gVarArr[i19].f316135d == null || gVarArr[i26].f316135d != null) {
            i27 = 1;
        } else {
            i27 = -1;
            int i38 = i19;
            i19 = i26;
            i26 = i38;
        }
        int i39 = z18 ? i17 - i18 : i17;
        int iB = (gVarArr[i26].b() * i27) + c(iVar, i16);
        int i46 = i39 + iB;
        int iL2 = (i16 == 0 ? iVar.l() : iVar.h()) * i27;
        Iterator it = gVarArr[i26].f316132a.f316226a.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, b(((o) ((q) it.next())).f316215c.f316133b, i16, z16, i46));
        }
        Iterator it5 = gVarArr[i19].f316132a.f316226a.iterator();
        int iMax2 = 0;
        while (it5.hasNext()) {
            iMax2 = Math.max(iMax2, b(((o) ((q) it5.next())).f316215c.f316133b, i16, z16, iL2 + i46));
            it5 = it5;
            i19 = i19;
        }
        int i47 = i19;
        if (z18) {
            iMax -= i18;
            iL = iMax2 + iH;
        } else {
            iL = iMax2 + ((i16 == 0 ? iVar.l() : iVar.h()) * i27);
        }
        int i48 = 1;
        if (i16 == 1) {
            o oVar = gVar2.f316132a;
            Iterator it6 = oVar.f316226a.iterator();
            int iMax3 = 0;
            while (it6.hasNext()) {
                Iterator it7 = it6;
                o oVar2 = (o) ((q) it6.next());
                if (i27 == i48) {
                    iMax3 = Math.max(iMax3, b(oVar2.f316215c.f316133b, i16, z16, i18 + i46));
                    i37 = i26;
                } else {
                    i37 = i26;
                    iMax3 = Math.max(iMax3, b(oVar2.f316215c.f316133b, i16, z16, (iH * i27) + i46));
                }
                it6 = it7;
                i26 = i37;
                i48 = 1;
            }
            i28 = i26;
            i29 = iMax3;
            if (oVar.f316226a.size() > 0 && !z18) {
                i29 = i27 == 1 ? i29 + i18 : i29 - iH;
            }
        } else {
            i28 = i26;
            i29 = 0;
        }
        int iMax4 = iB + Math.max(iMax, Math.max(iL, i29));
        int i49 = i46 + iL2;
        if (i27 == -1) {
            i49 = i46;
            i46 = i49;
        }
        if (z16) {
            n.b(iVar, i16, i46);
            if (i16 == 0) {
                iVar.I = i46;
                int i56 = i49 - i46;
                iVar.E = i56;
                int i57 = iVar.R;
                if (i56 < i57) {
                    iVar.E = i57;
                }
                z17 = 1;
            } else {
                z17 = 1;
                z17 = 1;
                z17 = 1;
                if (i16 == 1) {
                    iVar.f316146J = i46;
                    int i58 = i49 - i46;
                    iVar.F = i58;
                    int i59 = iVar.S;
                    if (i58 < i59) {
                        iVar.F = i59;
                    }
                }
            }
            iVar.f316150b0 = z17;
            i36 = z17;
        } else {
            i36 = 1;
            i36 = 1;
            i36 = 1;
            iVar.f316170p.a(iVar, i16);
            if (i16 == 0) {
                iVar.K = i46;
            } else if (i16 == 1) {
                iVar.L = i46;
            }
        }
        h[] hVarArr = iVar.C;
        if ((i16 == 0 ? hVarArr[0] : i16 == i36 ? hVarArr[i36] : null) == h.MATCH_CONSTRAINT && iVar.G != 0.0f) {
            iVar.f316170p.a(iVar, i16);
        }
        g gVar3 = gVarArr[i28].f316135d;
        if (gVar3 != null && (gVar = gVarArr[i47].f316135d) != null && gVar3.f316133b == (iVar2 = iVar.D) && gVar.f316133b == iVar2) {
            iVar.f316170p.a(iVar, i16);
        }
        return iMax4;
    }

    public static int c(i iVar, int i16) {
        g gVar;
        int i17 = i16 * 2;
        g[] gVarArr = iVar.A;
        g gVar2 = gVarArr[i17];
        g gVar3 = gVarArr[i17 + 1];
        g gVar4 = gVar2.f316135d;
        if (gVar4 == null) {
            return 0;
        }
        i iVar2 = gVar4.f316133b;
        i iVar3 = iVar.D;
        if (iVar2 != iVar3 || (gVar = gVar3.f316135d) == null || gVar.f316133b != iVar3) {
            return 0;
        }
        return (int) ((((iVar3.i(i16) - gVar2.b()) - gVar3.b()) - iVar.i(i16)) * (i16 == 0 ? iVar.V : iVar.W));
    }

    public static int d(i iVar) {
        h[] hVarArr = iVar.C;
        h hVar = hVarArr[0];
        h hVar2 = h.MATCH_CONSTRAINT;
        if (hVar == hVar2) {
            int iH = (int) (iVar.H == 0 ? iVar.h() * iVar.G : iVar.h() / iVar.G);
            iVar.x(iH);
            return iH;
        }
        if (hVarArr[1] != hVar2) {
            return -1;
        }
        int iL = (int) (iVar.H == 1 ? iVar.l() * iVar.G : iVar.l() / iVar.G);
        iVar.t(iL);
        return iL;
    }

    public static void e(List list, int i16, int i17) {
        HashSet<i> hashSet;
        int size = list.size();
        for (int i18 = 0; i18 < size; i18++) {
            k kVar = (k) list.get(i18);
            if (i16 == 0) {
                hashSet = kVar.f316203f;
            } else if (i16 == 1) {
                hashSet = kVar.f316204g;
            } else {
                kVar.getClass();
                hashSet = null;
            }
            for (i iVar : hashSet) {
                if (iVar.f316148a0) {
                    int i19 = i16 * 2;
                    g[] gVarArr = iVar.A;
                    g gVar = gVarArr[i19];
                    g gVar2 = gVarArr[i19 + 1];
                    if ((gVar.f316135d == null || gVar2.f316135d == null) ? false : true) {
                        n.b(iVar, i16, c(iVar, i16) + gVar.b());
                    } else {
                        if (iVar.G != 0.0f) {
                            h[] hVarArr = iVar.C;
                            if ((i16 == 0 ? hVarArr[0] : i16 == 1 ? hVarArr[1] : null) == h.MATCH_CONSTRAINT) {
                                int iD = d(iVar);
                                int i26 = (int) gVarArr[i19].f316132a.f316219g;
                                int i27 = i26 + iD;
                                o oVar = gVar2.f316132a;
                                oVar.f316218f = gVar.f316132a;
                                oVar.f316219g = iD;
                                oVar.f316227b = 1;
                                if (i16 == 0) {
                                    iVar.I = i26;
                                    int i28 = i27 - i26;
                                    iVar.E = i28;
                                    int i29 = iVar.R;
                                    if (i28 < i29) {
                                        iVar.E = i29;
                                    }
                                } else if (i16 == 1) {
                                    iVar.f316146J = i26;
                                    int i36 = i27 - i26;
                                    iVar.F = i36;
                                    int i37 = iVar.S;
                                    if (i36 < i37) {
                                        iVar.F = i37;
                                    }
                                }
                                iVar.f316150b0 = true;
                            }
                        }
                        int i38 = i17 - (i16 == 0 ? iVar.K : i16 == 1 ? iVar.L : 0);
                        int i39 = i38 - iVar.i(i16);
                        if (i16 == 0) {
                            iVar.I = i39;
                            int i46 = i38 - i39;
                            iVar.E = i46;
                            int i47 = iVar.R;
                            if (i46 < i47) {
                                iVar.E = i47;
                            }
                        } else if (i16 == 1) {
                            iVar.f316146J = i39;
                            int i48 = i38 - i39;
                            iVar.F = i48;
                            int i49 = iVar.S;
                            if (i48 < i49) {
                                iVar.F = i49;
                            }
                        }
                        iVar.f316150b0 = true;
                        n.b(iVar, i16, i39);
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:116:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fe  */
    /* JADX WARN: Type inference failed for: r19v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v43 */
    /* JADX WARN: Type inference failed for: r5v44 */
    /* JADX WARN: Type inference failed for: r5v45 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean f(o3.i r17, o3.k r18, java.util.List r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: o3.a.f(o3.i, o3.k, java.util.List, boolean):boolean");
    }
}
