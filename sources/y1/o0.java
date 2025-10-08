package y1;

/* loaded from: classes12.dex */
public abstract class o0 {
    /* JADX WARN: Removed duplicated region for block: B:36:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(z1.g r16, z1.g r17, z1.g r18, int r19) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.o0.a(z1.g, z1.g, z1.g, int):boolean");
    }

    public static final boolean b(z1.g gVar, int i16, z1.g gVar2) {
        if (!((i16 == 3) || i16 == 4)) {
            if (!((i16 == 5) || i16 == 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            if (gVar.f441015c <= gVar2.f441013a || gVar.f441013a >= gVar2.f441015c) {
                return false;
            }
        } else if (gVar.f441016d <= gVar2.f441014b || gVar.f441014b >= gVar2.f441016d) {
            return false;
        }
        return true;
    }

    public static final p c(k1.i iVar, z1.g gVar, int i16) {
        z1.g gVarC;
        if (i16 == 3) {
            gVarC = gVar.c((gVar.f441015c - gVar.f441013a) + 1, 0.0f);
        } else {
            if (i16 == 4) {
                gVarC = gVar.c(-((gVar.f441015c - gVar.f441013a) + 1), 0.0f);
            } else {
                if (i16 == 5) {
                    gVarC = gVar.c(0.0f, (gVar.f441016d - gVar.f441014b) + 1);
                } else {
                    if (!(i16 == 6)) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                    }
                    gVarC = gVar.c(0.0f, -((gVar.f441016d - gVar.f441014b) + 1));
                }
            }
        }
        int i17 = iVar.f285542f;
        p pVar = null;
        if (i17 > 0) {
            Object[] objArr = iVar.f285540d;
            int i18 = 0;
            do {
                p pVar2 = (p) objArr[i18];
                if (l0.e(pVar2)) {
                    z1.g gVarD = l0.d(pVar2);
                    if (e(gVarD, i16, gVar) && (!e(gVarC, i16, gVar) || a(gVar, gVarD, gVarC, i16) || (!a(gVar, gVarC, gVarD, i16) && f(i16, gVar, gVarD) < f(i16, gVar, gVarC)))) {
                        pVar = pVar2;
                        gVarC = gVarD;
                    }
                }
                i18++;
            } while (i18 < i17);
        }
        return pVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x0137, code lost:
    
        r0 = (a1.i) r7.f292782d;
        kotlin.jvm.internal.o.g(r0, "interval");
        r13.k(r0);
        r0 = r12.f201j;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0143, code lost:
    
        if (r0 == null) goto L106;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0145, code lost:
    
        ((q2.w) r0).i();
     */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean d(y1.p r17, y1.p r18, int r19, di5.l r20) {
        /*
            Method dump skipped, instructions count: 354
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y1.o0.d(y1.p, y1.p, int, di5.l):boolean");
    }

    public static final boolean e(z1.g gVar, int i16, z1.g gVar2) {
        if (i16 == 3) {
            float f16 = gVar2.f441015c;
            float f17 = gVar.f441015c;
            float f18 = gVar2.f441013a;
            if ((f16 > f17 || f18 >= f17) && f18 > gVar.f441013a) {
                return true;
            }
        } else {
            if (i16 == 4) {
                float f19 = gVar2.f441013a;
                float f26 = gVar.f441013a;
                float f27 = gVar2.f441015c;
                if ((f19 < f26 || f27 <= f26) && f27 < gVar.f441015c) {
                    return true;
                }
            } else {
                if (i16 == 5) {
                    float f28 = gVar2.f441016d;
                    float f29 = gVar.f441016d;
                    float f36 = gVar2.f441014b;
                    if ((f28 > f29 || f36 >= f29) && f36 > gVar.f441014b) {
                        return true;
                    }
                } else {
                    if (!(i16 == 6)) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                    }
                    float f37 = gVar2.f441014b;
                    float f38 = gVar.f441014b;
                    float f39 = gVar2.f441016d;
                    if ((f37 < f38 || f39 <= f38) && f39 < gVar.f441016d) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static final long f(int i16, z1.g gVar, z1.g gVar2) {
        float f16;
        float f17;
        float f18;
        float f19;
        float f26;
        float f27;
        boolean z16 = true;
        if (i16 == 3) {
            f16 = gVar.f441013a;
            f17 = gVar2.f441015c;
        } else {
            if (i16 == 4) {
                f16 = gVar2.f441013a;
                f17 = gVar.f441015c;
            } else {
                if (i16 == 5) {
                    f16 = gVar.f441014b;
                    f17 = gVar2.f441016d;
                } else {
                    if (!(i16 == 6)) {
                        throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
                    }
                    f16 = gVar2.f441014b;
                    f17 = gVar.f441016d;
                }
            }
        }
        long jAbs = (long) Math.abs(Math.max(0.0f, f16 - f17));
        if ((i16 == 3) || i16 == 4) {
            float f28 = gVar.f441016d;
            float f29 = gVar.f441014b;
            f18 = 2;
            f19 = f29 + ((f28 - f29) / f18);
            f26 = gVar2.f441014b;
            f27 = gVar2.f441016d;
        } else {
            if (!(i16 == 5)) {
                z16 = i16 == 6;
            }
            if (!z16) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            float f36 = gVar.f441015c;
            float f37 = gVar.f441013a;
            f18 = 2;
            f19 = f37 + ((f36 - f37) / f18);
            f26 = gVar2.f441013a;
            f27 = gVar2.f441015c;
        }
        long jAbs2 = (long) Math.abs(f19 - (f26 + ((f27 - f26) / f18)));
        return (13 * jAbs * jAbs) + (jAbs2 * jAbs2);
    }

    public static final boolean g(p pVar, p pVar2, int i16, di5.l lVar) {
        p pVarC;
        k1.i iVar = new k1.i(new p[pVar.f428673e.f285542f], 0);
        iVar.d(iVar.f285542f, pVar.f428673e);
        while (iVar.j() && (pVarC = c(iVar, l0.d(pVar2), i16)) != null) {
            if (!pVarC.f428674f.h()) {
                return ((Boolean) lVar.invoke(pVarC)).booleanValue();
            }
            if (g(pVarC, pVar2, i16, lVar)) {
                return true;
            }
            iVar.k(pVarC);
        }
        return false;
    }

    public static final boolean h(p twoDimensionalFocusSearch, int i16, di5.l onFound) {
        z1.g gVar;
        kotlin.jvm.internal.o.g(twoDimensionalFocusSearch, "$this$twoDimensionalFocusSearch");
        kotlin.jvm.internal.o.g(onFound, "onFound");
        int iOrdinal = twoDimensionalFocusSearch.f428674f.ordinal();
        boolean z16 = true;
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    if (iOrdinal == 3) {
                        return false;
                    }
                    if (iOrdinal != 4) {
                        if (iOrdinal == 5) {
                            return ((Boolean) onFound.invoke(twoDimensionalFocusSearch)).booleanValue();
                        }
                        throw new oh5.j();
                    }
                }
            }
            p pVar = twoDimensionalFocusSearch.f428675g;
            if (pVar == null) {
                throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
            }
            int iOrdinal2 = pVar.f428674f.ordinal();
            if (iOrdinal2 != 0) {
                if (iOrdinal2 != 1) {
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            if (iOrdinal2 != 4) {
                                if (iOrdinal2 != 5) {
                                    throw new oh5.j();
                                }
                            }
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                }
                if (!h(pVar, i16, onFound)) {
                    j0 j0Var = pVar.f428674f;
                    if (!(j0Var == j0.ActiveParent || j0Var == j0.DeactivatedParent)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    p pVarB = l0.b(pVar);
                    if (pVarB == null) {
                        throw new IllegalStateException("ActiveParent must have a focusedChild".toString());
                    }
                    if (!d(twoDimensionalFocusSearch, pVarB, i16, onFound)) {
                        return false;
                    }
                }
                return true;
            }
            return d(twoDimensionalFocusSearch, pVar, i16, onFound);
        }
        k1.i iVarA = l0.a(twoDimensionalFocusSearch);
        if (iVarA.f285542f <= 1) {
            p pVar2 = (p) (iVarA.i() ? null : iVarA.f285540d[0]);
            if (pVar2 != null) {
                return ((Boolean) onFound.invoke(pVar2)).booleanValue();
            }
            return false;
        }
        if ((i16 == 4) || i16 == 6) {
            z1.g gVarD = l0.d(twoDimensionalFocusSearch);
            float f16 = gVarD.f441013a;
            float f17 = gVarD.f441014b;
            gVar = new z1.g(f16, f17, f16, f17);
        } else {
            if (!(i16 == 3) && i16 != 5) {
                z16 = false;
            }
            if (!z16) {
                throw new IllegalStateException("This function should only be used for 2-D focus search".toString());
            }
            z1.g gVarD2 = l0.d(twoDimensionalFocusSearch);
            float f18 = gVarD2.f441015c;
            float f19 = gVarD2.f441016d;
            gVar = new z1.g(f18, f19, f18, f19);
        }
        p pVarC = c(iVarA, gVar, i16);
        if (pVarC != null) {
            return ((Boolean) onFound.invoke(pVarC)).booleanValue();
        }
        return false;
    }
}
