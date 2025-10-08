package e2;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public final class c0 {

    /* renamed from: a */
    public final List f217772a = new ArrayList();

    /* renamed from: b */
    public final b0 f217773b = new b0(0.0f, 0.0f, 3, null);

    /* renamed from: c */
    public final b0 f217774c = new b0(0.0f, 0.0f, 3, null);

    /* renamed from: d */
    public final b0 f217775d = new b0(0.0f, 0.0f, 3, null);

    /* renamed from: e */
    public final b0 f217776e = new b0(0.0f, 0.0f, 3, null);

    public final void a(char c16, float[] args) {
        ArrayList arrayList;
        ArrayList arrayList2;
        List listC;
        List list = this.f217772a;
        kotlin.jvm.internal.o.g(args, "args");
        if (c16 == 'z' || c16 == 'Z') {
            listC = ph5.b0.c(i.f217853c);
        } else {
            char c17 = 2;
            if (c16 == 'm') {
                ji5.i iVarK = ji5.p.k(new ji5.k(0, args.length - 2), 2);
                arrayList2 = new ArrayList(ph5.d0.q(iVarK, 10));
                Iterator it = iVarK.iterator();
                while (((ji5.j) it).hasNext()) {
                    int iB = ((ph5.x0) it).b();
                    float[] fArrN0 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB, iB + 2)));
                    float f16 = fArrN0[0];
                    float f17 = fArrN0[1];
                    a0 uVar = new u(f16, f17);
                    if ((uVar instanceof m) && iB > 0) {
                        uVar = new l(f16, f17);
                    } else if (iB > 0) {
                        uVar = new t(f16, f17);
                    }
                    arrayList2.add(uVar);
                }
            } else if (c16 == 'M') {
                ji5.i iVarK2 = ji5.p.k(new ji5.k(0, args.length - 2), 2);
                arrayList2 = new ArrayList(ph5.d0.q(iVarK2, 10));
                Iterator it5 = iVarK2.iterator();
                while (((ji5.j) it5).hasNext()) {
                    int iB2 = ((ph5.x0) it5).b();
                    float[] fArrN02 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB2, iB2 + 2)));
                    float f18 = fArrN02[0];
                    float f19 = fArrN02[1];
                    a0 mVar = new m(f18, f19);
                    if (iB2 > 0) {
                        mVar = new l(f18, f19);
                    } else if ((mVar instanceof u) && iB2 > 0) {
                        mVar = new t(f18, f19);
                    }
                    arrayList2.add(mVar);
                }
            } else if (c16 == 'l') {
                ji5.i iVarK3 = ji5.p.k(new ji5.k(0, args.length - 2), 2);
                arrayList2 = new ArrayList(ph5.d0.q(iVarK3, 10));
                Iterator it6 = iVarK3.iterator();
                while (((ji5.j) it6).hasNext()) {
                    int iB3 = ((ph5.x0) it6).b();
                    float[] fArrN03 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB3, iB3 + 2)));
                    float f26 = fArrN03[0];
                    float f27 = fArrN03[1];
                    a0 tVar = new t(f26, f27);
                    if ((tVar instanceof m) && iB3 > 0) {
                        tVar = new l(f26, f27);
                    } else if ((tVar instanceof u) && iB3 > 0) {
                        tVar = new t(f26, f27);
                    }
                    arrayList2.add(tVar);
                }
            } else if (c16 == 'L') {
                ji5.i iVarK4 = ji5.p.k(new ji5.k(0, args.length - 2), 2);
                arrayList2 = new ArrayList(ph5.d0.q(iVarK4, 10));
                Iterator it7 = iVarK4.iterator();
                while (((ji5.j) it7).hasNext()) {
                    int iB4 = ((ph5.x0) it7).b();
                    float[] fArrN04 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB4, iB4 + 2)));
                    float f28 = fArrN04[0];
                    float f29 = fArrN04[1];
                    a0 lVar = new l(f28, f29);
                    if ((lVar instanceof m) && iB4 > 0) {
                        lVar = new l(f28, f29);
                    } else if ((lVar instanceof u) && iB4 > 0) {
                        lVar = new t(f28, f29);
                    }
                    arrayList2.add(lVar);
                }
            } else if (c16 == 'h') {
                ji5.i iVarK5 = ji5.p.k(new ji5.k(0, args.length - 1), 1);
                arrayList2 = new ArrayList(ph5.d0.q(iVarK5, 10));
                Iterator it8 = iVarK5.iterator();
                while (((ji5.j) it8).hasNext()) {
                    int iB5 = ((ph5.x0) it8).b();
                    float[] fArrN05 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB5, iB5 + 1)));
                    float f36 = fArrN05[0];
                    a0 sVar = new s(f36);
                    if ((sVar instanceof m) && iB5 > 0) {
                        sVar = new l(f36, fArrN05[1]);
                    } else if ((sVar instanceof u) && iB5 > 0) {
                        sVar = new t(f36, fArrN05[1]);
                    }
                    arrayList2.add(sVar);
                }
            } else if (c16 == 'H') {
                ji5.i iVarK6 = ji5.p.k(new ji5.k(0, args.length - 1), 1);
                arrayList2 = new ArrayList(ph5.d0.q(iVarK6, 10));
                Iterator it9 = iVarK6.iterator();
                while (((ji5.j) it9).hasNext()) {
                    int iB6 = ((ph5.x0) it9).b();
                    float[] fArrN06 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB6, iB6 + 1)));
                    float f37 = fArrN06[0];
                    a0 kVar = new k(f37);
                    if ((kVar instanceof m) && iB6 > 0) {
                        kVar = new l(f37, fArrN06[1]);
                    } else if ((kVar instanceof u) && iB6 > 0) {
                        kVar = new t(f37, fArrN06[1]);
                    }
                    arrayList2.add(kVar);
                }
            } else if (c16 == 'v') {
                ji5.i iVarK7 = ji5.p.k(new ji5.k(0, args.length - 1), 1);
                arrayList2 = new ArrayList(ph5.d0.q(iVarK7, 10));
                Iterator it10 = iVarK7.iterator();
                while (((ji5.j) it10).hasNext()) {
                    int iB7 = ((ph5.x0) it10).b();
                    float[] fArrN07 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB7, iB7 + 1)));
                    float f38 = fArrN07[0];
                    a0 yVar = new y(f38);
                    if ((yVar instanceof m) && iB7 > 0) {
                        yVar = new l(f38, fArrN07[1]);
                    } else if ((yVar instanceof u) && iB7 > 0) {
                        yVar = new t(f38, fArrN07[1]);
                    }
                    arrayList2.add(yVar);
                }
            } else if (c16 == 'V') {
                ji5.i iVarK8 = ji5.p.k(new ji5.k(0, args.length - 1), 1);
                arrayList2 = new ArrayList(ph5.d0.q(iVarK8, 10));
                Iterator it11 = iVarK8.iterator();
                while (((ji5.j) it11).hasNext()) {
                    int iB8 = ((ph5.x0) it11).b();
                    float[] fArrN08 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB8, iB8 + 1)));
                    float f39 = fArrN08[0];
                    a0 zVar = new z(f39);
                    if ((zVar instanceof m) && iB8 > 0) {
                        zVar = new l(f39, fArrN08[1]);
                    } else if ((zVar instanceof u) && iB8 > 0) {
                        zVar = new t(f39, fArrN08[1]);
                    }
                    arrayList2.add(zVar);
                }
            } else {
                char c18 = 5;
                char c19 = 3;
                if (c16 == 'c') {
                    ji5.i iVarK9 = ji5.p.k(new ji5.k(0, args.length - 6), 6);
                    arrayList = new ArrayList(ph5.d0.q(iVarK9, 10));
                    Iterator it12 = iVarK9.iterator();
                    while (((ji5.j) it12).hasNext()) {
                        int iB9 = ((ph5.x0) it12).b();
                        float[] fArrN09 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB9, iB9 + 6)));
                        float f46 = fArrN09[0];
                        float f47 = fArrN09[1];
                        a0 rVar = new r(f46, f47, fArrN09[2], fArrN09[3], fArrN09[4], fArrN09[c18]);
                        arrayList.add((!(rVar instanceof m) || iB9 <= 0) ? (!(rVar instanceof u) || iB9 <= 0) ? rVar : new t(f46, f47) : new l(f46, f47));
                        c18 = 5;
                    }
                } else if (c16 == 'C') {
                    ji5.i iVarK10 = ji5.p.k(new ji5.k(0, args.length - 6), 6);
                    arrayList = new ArrayList(ph5.d0.q(iVarK10, 10));
                    Iterator it13 = iVarK10.iterator();
                    while (((ji5.j) it13).hasNext()) {
                        int iB10 = ((ph5.x0) it13).b();
                        float[] fArrN010 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB10, iB10 + 6)));
                        float f48 = fArrN010[0];
                        float f49 = fArrN010[1];
                        a0 jVar = new j(f48, f49, fArrN010[2], fArrN010[c19], fArrN010[4], fArrN010[5]);
                        if ((jVar instanceof m) && iB10 > 0) {
                            jVar = new l(f48, f49);
                        } else if ((jVar instanceof u) && iB10 > 0) {
                            jVar = new t(f48, f49);
                        }
                        arrayList.add(jVar);
                        c19 = 3;
                    }
                } else if (c16 == 's') {
                    ji5.i iVarK11 = ji5.p.k(new ji5.k(0, args.length - 4), 4);
                    arrayList = new ArrayList(ph5.d0.q(iVarK11, 10));
                    Iterator it14 = iVarK11.iterator();
                    while (((ji5.j) it14).hasNext()) {
                        int iB11 = ((ph5.x0) it14).b();
                        float[] fArrN011 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB11, iB11 + 4)));
                        float f56 = fArrN011[0];
                        float f57 = fArrN011[1];
                        a0 wVar = new w(f56, f57, fArrN011[2], fArrN011[3]);
                        if ((wVar instanceof m) && iB11 > 0) {
                            wVar = new l(f56, f57);
                        } else if ((wVar instanceof u) && iB11 > 0) {
                            wVar = new t(f56, f57);
                        }
                        arrayList.add(wVar);
                    }
                } else if (c16 == 'S') {
                    ji5.i iVarK12 = ji5.p.k(new ji5.k(0, args.length - 4), 4);
                    arrayList = new ArrayList(ph5.d0.q(iVarK12, 10));
                    Iterator it15 = iVarK12.iterator();
                    while (((ji5.j) it15).hasNext()) {
                        int iB12 = ((ph5.x0) it15).b();
                        float[] fArrN012 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB12, iB12 + 4)));
                        float f58 = fArrN012[0];
                        float f59 = fArrN012[1];
                        a0 oVar = new o(f58, f59, fArrN012[2], fArrN012[3]);
                        if ((oVar instanceof m) && iB12 > 0) {
                            oVar = new l(f58, f59);
                        } else if ((oVar instanceof u) && iB12 > 0) {
                            oVar = new t(f58, f59);
                        }
                        arrayList.add(oVar);
                    }
                } else if (c16 == 'q') {
                    ji5.i iVarK13 = ji5.p.k(new ji5.k(0, args.length - 4), 4);
                    arrayList = new ArrayList(ph5.d0.q(iVarK13, 10));
                    Iterator it16 = iVarK13.iterator();
                    while (((ji5.j) it16).hasNext()) {
                        int iB13 = ((ph5.x0) it16).b();
                        float[] fArrN013 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB13, iB13 + 4)));
                        float f66 = fArrN013[0];
                        float f67 = fArrN013[1];
                        a0 vVar = new v(f66, f67, fArrN013[2], fArrN013[3]);
                        if ((vVar instanceof m) && iB13 > 0) {
                            vVar = new l(f66, f67);
                        } else if ((vVar instanceof u) && iB13 > 0) {
                            vVar = new t(f66, f67);
                        }
                        arrayList.add(vVar);
                    }
                } else if (c16 == 'Q') {
                    ji5.i iVarK14 = ji5.p.k(new ji5.k(0, args.length - 4), 4);
                    arrayList = new ArrayList(ph5.d0.q(iVarK14, 10));
                    Iterator it17 = iVarK14.iterator();
                    while (((ji5.j) it17).hasNext()) {
                        int iB14 = ((ph5.x0) it17).b();
                        float[] fArrN014 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB14, iB14 + 4)));
                        float f68 = fArrN014[0];
                        float f69 = fArrN014[1];
                        a0 nVar = new n(f68, f69, fArrN014[2], fArrN014[3]);
                        if ((nVar instanceof m) && iB14 > 0) {
                            nVar = new l(f68, f69);
                        } else if ((nVar instanceof u) && iB14 > 0) {
                            nVar = new t(f68, f69);
                        }
                        arrayList.add(nVar);
                    }
                } else if (c16 == 't') {
                    ji5.i iVarK15 = ji5.p.k(new ji5.k(0, args.length - 2), 2);
                    arrayList2 = new ArrayList(ph5.d0.q(iVarK15, 10));
                    Iterator it18 = iVarK15.iterator();
                    while (((ji5.j) it18).hasNext()) {
                        int iB15 = ((ph5.x0) it18).b();
                        float[] fArrN015 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB15, iB15 + 2)));
                        float f76 = fArrN015[0];
                        float f77 = fArrN015[1];
                        a0 xVar = new x(f76, f77);
                        if ((xVar instanceof m) && iB15 > 0) {
                            xVar = new l(f76, f77);
                        } else if ((xVar instanceof u) && iB15 > 0) {
                            xVar = new t(f76, f77);
                        }
                        arrayList2.add(xVar);
                    }
                } else if (c16 == 'T') {
                    ji5.i iVarK16 = ji5.p.k(new ji5.k(0, args.length - 2), 2);
                    arrayList2 = new ArrayList(ph5.d0.q(iVarK16, 10));
                    Iterator it19 = iVarK16.iterator();
                    while (((ji5.j) it19).hasNext()) {
                        int iB16 = ((ph5.x0) it19).b();
                        float[] fArrN016 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB16, iB16 + 2)));
                        float f78 = fArrN016[0];
                        float f79 = fArrN016[1];
                        a0 pVar = new p(f78, f79);
                        if ((pVar instanceof m) && iB16 > 0) {
                            pVar = new l(f78, f79);
                        } else if ((pVar instanceof u) && iB16 > 0) {
                            pVar = new t(f78, f79);
                        }
                        arrayList2.add(pVar);
                    }
                } else if (c16 == 'a') {
                    ji5.i iVarK17 = ji5.p.k(new ji5.k(0, args.length - 7), 7);
                    arrayList = new ArrayList(ph5.d0.q(iVarK17, 10));
                    Iterator it20 = iVarK17.iterator();
                    while (((ji5.j) it20).hasNext()) {
                        int iB17 = ((ph5.x0) it20).b();
                        float[] fArrN017 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB17, iB17 + 7)));
                        a0 qVar = new q(fArrN017[0], fArrN017[1], fArrN017[2], Float.compare(fArrN017[3], 0.0f) != 0, Float.compare(fArrN017[4], 0.0f) != 0, fArrN017[5], fArrN017[6]);
                        if ((qVar instanceof m) && iB17 > 0) {
                            qVar = new l(fArrN017[0], fArrN017[1]);
                        } else if ((qVar instanceof u) && iB17 > 0) {
                            qVar = new t(fArrN017[0], fArrN017[1]);
                        }
                        arrayList.add(qVar);
                    }
                } else {
                    if (c16 != 'A') {
                        throw new IllegalArgumentException("Unknown command for: " + c16);
                    }
                    ji5.i iVarK18 = ji5.p.k(new ji5.k(0, args.length - 7), 7);
                    arrayList = new ArrayList(ph5.d0.q(iVarK18, 10));
                    Iterator it21 = iVarK18.iterator();
                    while (((ji5.j) it21).hasNext()) {
                        int iB18 = ((ph5.x0) it21).b();
                        float[] fArrN018 = ph5.n0.N0(ph5.z.h0(args, ji5.p.l(iB18, iB18 + 7)));
                        a0 hVar = new h(fArrN018[0], fArrN018[1], fArrN018[c17], Float.compare(fArrN018[3], 0.0f) != 0, Float.compare(fArrN018[4], 0.0f) != 0, fArrN018[5], fArrN018[6]);
                        if ((hVar instanceof m) && iB18 > 0) {
                            hVar = new l(fArrN018[0], fArrN018[1]);
                        } else if ((hVar instanceof u) && iB18 > 0) {
                            hVar = new t(fArrN018[0], fArrN018[1]);
                        }
                        arrayList.add(hVar);
                        c17 = 2;
                    }
                }
                listC = arrayList;
            }
            listC = arrayList2;
        }
        ((ArrayList) list).addAll(listC);
    }

    public final void b(a2.p0 p0Var, double d16, double d17, double d18, double d19, double d26, double d27, double d28, boolean z16, boolean z17) {
        double d29;
        double d36;
        double d37 = d26;
        double d38 = (d28 / 180) * 3.141592653589793d;
        double dCos = Math.cos(d38);
        double dSin = Math.sin(d38);
        double d39 = ((d16 * dCos) + (d17 * dSin)) / d37;
        double d46 = (((-d16) * dSin) + (d17 * dCos)) / d27;
        double d47 = ((d18 * dCos) + (d19 * dSin)) / d37;
        double d48 = (((-d18) * dSin) + (d19 * dCos)) / d27;
        double d49 = d39 - d47;
        double d56 = d46 - d48;
        double d57 = 2;
        double d58 = (d39 + d47) / d57;
        double d59 = (d46 + d48) / d57;
        double d66 = (d49 * d49) + (d56 * d56);
        if (d66 == 0.0d) {
            return;
        }
        double d67 = (1.0d / d66) - 0.25d;
        if (d67 < 0.0d) {
            double dSqrt = (float) (Math.sqrt(d66) / 1.99999d);
            b(p0Var, d16, d17, d18, d19, d37 * dSqrt, d27 * dSqrt, d28, z16, z17);
            return;
        }
        double dSqrt2 = Math.sqrt(d67);
        double d68 = d49 * dSqrt2;
        double d69 = dSqrt2 * d56;
        if (z16 == z17) {
            d29 = d58 - d69;
            d36 = d59 + d68;
        } else {
            d29 = d58 + d69;
            d36 = d59 - d68;
        }
        double dAtan2 = Math.atan2(d46 - d36, d39 - d29);
        double dAtan22 = Math.atan2(d48 - d36, d47 - d29) - dAtan2;
        if (z17 != (dAtan22 >= 0.0d)) {
            dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d76 = d29 * d37;
        double d77 = d36 * d27;
        double d78 = (d76 * dCos) - (d77 * dSin);
        double d79 = (d76 * dSin) + (d77 * dCos);
        double d86 = 4;
        int iCeil = (int) Math.ceil(Math.abs((dAtan22 * d86) / 3.141592653589793d));
        double dCos2 = Math.cos(d38);
        double dSin2 = Math.sin(d38);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d87 = -d37;
        double d88 = d87 * dCos2;
        double d89 = d27 * dSin2;
        double d96 = d87 * dSin2;
        double d97 = d27 * dCos2;
        double d98 = dAtan22 / iCeil;
        double d99 = d16;
        double d100 = (d88 * dSin3) - (d89 * dCos3);
        int i16 = 0;
        double d101 = dAtan2;
        double d102 = (dSin3 * d96) + (dCos3 * d97);
        double d103 = d17;
        while (i16 < iCeil) {
            double d104 = d101 + d98;
            double dSin4 = Math.sin(d104);
            double dCos4 = Math.cos(d104);
            double d105 = d98;
            double d106 = (d78 + ((d37 * dCos2) * dCos4)) - (d89 * dSin4);
            double d107 = d79 + (d37 * dSin2 * dCos4) + (d97 * dSin4);
            double d108 = (d88 * dSin4) - (d89 * dCos4);
            double d109 = (dSin4 * d96) + (dCos4 * d97);
            double d110 = d104 - d101;
            double dTan = Math.tan(d110 / d57);
            double dSin5 = (Math.sin(d110) * (Math.sqrt(d86 + ((3.0d * dTan) * dTan)) - 1)) / 3;
            ((a2.i) p0Var).f721a.cubicTo((float) (d99 + (d100 * dSin5)), (float) (d103 + (d102 * dSin5)), (float) (d106 - (dSin5 * d108)), (float) (d107 - (dSin5 * d109)), (float) d106, (float) d107);
            i16++;
            dSin2 = dSin2;
            d96 = d96;
            d103 = d107;
            d99 = d106;
            iCeil = iCeil;
            d101 = d104;
            d102 = d109;
            d100 = d108;
            d98 = d105;
            d37 = d26;
        }
    }

    public final a2.p0 c(a2.p0 target) {
        int i16;
        int i17;
        b0 b0Var;
        ArrayList arrayList;
        a2.i iVar;
        int i18;
        b0 b0Var2;
        a0 a0Var;
        b0 b0Var3;
        b0 b0Var4;
        kotlin.jvm.internal.o.g(target, "target");
        a2.i iVar2 = (a2.i) target;
        iVar2.c();
        b0 b0Var5 = this.f217773b;
        b0Var5.a();
        b0 b0Var6 = this.f217774c;
        b0Var6.a();
        b0 b0Var7 = this.f217775d;
        b0Var7.a();
        b0 b0Var8 = this.f217776e;
        b0Var8.a();
        ArrayList arrayList2 = (ArrayList) this.f217772a;
        int size = arrayList2.size();
        a0 a0Var2 = null;
        int i19 = 0;
        while (i19 < size) {
            a0 a0Var3 = (a0) arrayList2.get(i19);
            if (a0Var2 == null) {
                a0Var2 = a0Var3;
            }
            boolean z16 = a0Var3 instanceof i;
            Path path = iVar2.f721a;
            Path path2 = iVar2.f721a;
            if (z16) {
                b0Var5.f217758a = b0Var7.f217758a;
                b0Var5.f217759b = b0Var7.f217759b;
                b0Var6.f217758a = b0Var7.f217758a;
                b0Var6.f217759b = b0Var7.f217759b;
                path.close();
                path2.moveTo(b0Var5.f217758a, b0Var5.f217759b);
            } else if (a0Var3 instanceof u) {
                u uVar = (u) a0Var3;
                float f16 = b0Var5.f217758a;
                float f17 = uVar.f217972c;
                b0Var5.f217758a = f16 + f17;
                float f18 = b0Var5.f217759b;
                float f19 = uVar.f217973d;
                b0Var5.f217759b = f18 + f19;
                path.rMoveTo(f17, f19);
                b0Var7.f217758a = b0Var5.f217758a;
                b0Var7.f217759b = b0Var5.f217759b;
            } else if (a0Var3 instanceof m) {
                m mVar = (m) a0Var3;
                float f26 = mVar.f217897c;
                b0Var5.f217758a = f26;
                float f27 = mVar.f217898d;
                b0Var5.f217759b = f27;
                path.moveTo(f26, f27);
                b0Var7.f217758a = b0Var5.f217758a;
                b0Var7.f217759b = b0Var5.f217759b;
            } else if (a0Var3 instanceof t) {
                t tVar = (t) a0Var3;
                float f28 = tVar.f217951c;
                float f29 = tVar.f217952d;
                path.rLineTo(f28, f29);
                b0Var5.f217758a += tVar.f217951c;
                b0Var5.f217759b += f29;
            } else if (a0Var3 instanceof l) {
                l lVar = (l) a0Var3;
                float f36 = lVar.f217893c;
                float f37 = lVar.f217894d;
                path.lineTo(f36, f37);
                b0Var5.f217758a = lVar.f217893c;
                b0Var5.f217759b = f37;
            } else if (a0Var3 instanceof s) {
                s sVar = (s) a0Var3;
                path.rLineTo(sVar.f217947c, 0.0f);
                b0Var5.f217758a += sVar.f217947c;
            } else if (a0Var3 instanceof k) {
                k kVar = (k) a0Var3;
                path.lineTo(kVar.f217890c, b0Var5.f217759b);
                b0Var5.f217758a = kVar.f217890c;
            } else if (a0Var3 instanceof y) {
                y yVar = (y) a0Var3;
                path.rLineTo(0.0f, yVar.f218000c);
                b0Var5.f217759b += yVar.f218000c;
            } else if (a0Var3 instanceof z) {
                z zVar = (z) a0Var3;
                path.lineTo(b0Var5.f217758a, zVar.f218006c);
                b0Var5.f217759b = zVar.f218006c;
            } else {
                if (a0Var3 instanceof r) {
                    r rVar = (r) a0Var3;
                    i16 = size;
                    path.rCubicTo(rVar.f217938c, rVar.f217939d, rVar.f217940e, rVar.f217941f, rVar.f217942g, rVar.f217943h);
                    b0Var6.f217758a = b0Var5.f217758a + rVar.f217940e;
                    b0Var6.f217759b = b0Var5.f217759b + rVar.f217941f;
                    b0Var5.f217758a += rVar.f217942g;
                    b0Var5.f217759b += rVar.f217943h;
                } else {
                    i16 = size;
                    if (a0Var3 instanceof j) {
                        j jVar = (j) a0Var3;
                        path.cubicTo(jVar.f217865c, jVar.f217866d, jVar.f217867e, jVar.f217868f, jVar.f217869g, jVar.f217870h);
                        b0Var6.f217758a = jVar.f217867e;
                        b0Var6.f217759b = jVar.f217868f;
                        b0Var5.f217758a = jVar.f217869g;
                        b0Var5.f217759b = jVar.f217870h;
                    } else if (a0Var3 instanceof w) {
                        w wVar = (w) a0Var3;
                        kotlin.jvm.internal.o.d(a0Var2);
                        if (a0Var2.f217739a) {
                            b0Var8.f217758a = b0Var5.f217758a - b0Var6.f217758a;
                            b0Var8.f217759b = b0Var5.f217759b - b0Var6.f217759b;
                        } else {
                            b0Var8.a();
                        }
                        iVar2.f721a.rCubicTo(b0Var8.f217758a, b0Var8.f217759b, wVar.f217983c, wVar.f217984d, wVar.f217985e, wVar.f217986f);
                        b0Var6.f217758a = b0Var5.f217758a + wVar.f217983c;
                        b0Var6.f217759b = b0Var5.f217759b + wVar.f217984d;
                        b0Var5.f217758a += wVar.f217985e;
                        b0Var5.f217759b += wVar.f217986f;
                    } else if (a0Var3 instanceof o) {
                        o oVar = (o) a0Var3;
                        kotlin.jvm.internal.o.d(a0Var2);
                        if (a0Var2.f217739a) {
                            float f38 = 2;
                            b0Var8.f217758a = (b0Var5.f217758a * f38) - b0Var6.f217758a;
                            b0Var8.f217759b = (f38 * b0Var5.f217759b) - b0Var6.f217759b;
                        } else {
                            b0Var8.f217758a = b0Var5.f217758a;
                            b0Var8.f217759b = b0Var5.f217759b;
                        }
                        iVar2.f721a.cubicTo(b0Var8.f217758a, b0Var8.f217759b, oVar.f217908c, oVar.f217909d, oVar.f217910e, oVar.f217911f);
                        b0Var6.f217758a = oVar.f217908c;
                        b0Var6.f217759b = oVar.f217909d;
                        b0Var5.f217758a = oVar.f217910e;
                        b0Var5.f217759b = oVar.f217911f;
                    } else if (a0Var3 instanceof v) {
                        v vVar = (v) a0Var3;
                        float f39 = vVar.f217977c;
                        float f46 = vVar.f217978d;
                        float f47 = vVar.f217979e;
                        float f48 = vVar.f217980f;
                        path.rQuadTo(f39, f46, f47, f48);
                        b0Var6.f217758a = b0Var5.f217758a + vVar.f217977c;
                        b0Var6.f217759b = b0Var5.f217759b + f46;
                        b0Var5.f217758a += f47;
                        b0Var5.f217759b += f48;
                    } else if (a0Var3 instanceof n) {
                        n nVar = (n) a0Var3;
                        float f49 = nVar.f217901c;
                        float f56 = nVar.f217902d;
                        float f57 = nVar.f217903e;
                        float f58 = nVar.f217904f;
                        path.quadTo(f49, f56, f57, f58);
                        b0Var6.f217758a = nVar.f217901c;
                        b0Var6.f217759b = f56;
                        b0Var5.f217758a = f57;
                        b0Var5.f217759b = f58;
                    } else if (a0Var3 instanceof x) {
                        x xVar = (x) a0Var3;
                        kotlin.jvm.internal.o.d(a0Var2);
                        if (a0Var2.f217740b) {
                            b0Var8.f217758a = b0Var5.f217758a - b0Var6.f217758a;
                            b0Var8.f217759b = b0Var5.f217759b - b0Var6.f217759b;
                        } else {
                            b0Var8.a();
                        }
                        float f59 = b0Var8.f217758a;
                        float f66 = b0Var8.f217759b;
                        float f67 = xVar.f217995c;
                        float f68 = xVar.f217996d;
                        path2.rQuadTo(f59, f66, f67, f68);
                        b0Var6.f217758a = b0Var5.f217758a + b0Var8.f217758a;
                        b0Var6.f217759b = b0Var5.f217759b + b0Var8.f217759b;
                        b0Var5.f217758a += xVar.f217995c;
                        b0Var5.f217759b += f68;
                    } else if (a0Var3 instanceof p) {
                        p pVar = (p) a0Var3;
                        kotlin.jvm.internal.o.d(a0Var2);
                        if (a0Var2.f217740b) {
                            float f69 = 2;
                            b0Var8.f217758a = (b0Var5.f217758a * f69) - b0Var6.f217758a;
                            b0Var8.f217759b = (f69 * b0Var5.f217759b) - b0Var6.f217759b;
                        } else {
                            b0Var8.f217758a = b0Var5.f217758a;
                            b0Var8.f217759b = b0Var5.f217759b;
                        }
                        float f76 = b0Var8.f217758a;
                        float f77 = b0Var8.f217759b;
                        float f78 = pVar.f217924c;
                        float f79 = pVar.f217925d;
                        path2.quadTo(f76, f77, f78, f79);
                        b0Var6.f217758a = b0Var8.f217758a;
                        b0Var6.f217759b = b0Var8.f217759b;
                        b0Var5.f217758a = pVar.f217924c;
                        b0Var5.f217759b = f79;
                    } else {
                        if (a0Var3 instanceof q) {
                            q qVar = (q) a0Var3;
                            float f86 = qVar.f217934h;
                            float f87 = b0Var5.f217758a;
                            float f88 = f86 + f87;
                            float f89 = b0Var5.f217759b;
                            float f96 = qVar.f217935i + f89;
                            i17 = i19;
                            i18 = i16;
                            b0Var = b0Var8;
                            arrayList = arrayList2;
                            b0 b0Var9 = b0Var6;
                            b0Var2 = b0Var7;
                            b0 b0Var10 = b0Var5;
                            iVar = iVar2;
                            b(target, f87, f89, f88, f96, qVar.f217929c, qVar.f217930d, qVar.f217931e, qVar.f217932f, qVar.f217933g);
                            b0Var10.f217758a = f88;
                            b0Var10.f217759b = f96;
                            b0Var9.f217758a = f88;
                            b0Var9.f217759b = f96;
                            b0Var4 = b0Var10;
                            b0Var3 = b0Var9;
                            a0Var = a0Var3;
                        } else {
                            i17 = i19;
                            b0Var = b0Var8;
                            arrayList = arrayList2;
                            iVar = iVar2;
                            b0 b0Var11 = b0Var5;
                            i18 = i16;
                            b0 b0Var12 = b0Var6;
                            b0Var2 = b0Var7;
                            if (a0Var3 instanceof h) {
                                h hVar = (h) a0Var3;
                                double d16 = b0Var11.f217758a;
                                double d17 = b0Var11.f217759b;
                                double d18 = hVar.f217848h;
                                float f97 = hVar.f217849i;
                                a0Var = a0Var3;
                                b(target, d16, d17, d18, f97, hVar.f217843c, hVar.f217844d, hVar.f217845e, hVar.f217846f, hVar.f217847g);
                                float f98 = hVar.f217848h;
                                b0Var4 = b0Var11;
                                b0Var4.f217758a = f98;
                                b0Var4.f217759b = f97;
                                b0Var3 = b0Var12;
                                b0Var3.f217758a = f98;
                                b0Var3.f217759b = f97;
                            } else {
                                a0Var = a0Var3;
                                b0Var3 = b0Var12;
                                b0Var4 = b0Var11;
                            }
                        }
                        i19 = i17 + 1;
                        b0Var5 = b0Var4;
                        b0Var6 = b0Var3;
                        size = i18;
                        arrayList2 = arrayList;
                        b0Var8 = b0Var;
                        a0Var2 = a0Var;
                        b0Var7 = b0Var2;
                        iVar2 = iVar;
                    }
                }
                a0Var = a0Var3;
                i17 = i19;
                b0Var = b0Var8;
                arrayList = arrayList2;
                b0Var3 = b0Var6;
                iVar = iVar2;
                b0Var4 = b0Var5;
                i18 = i16;
                b0Var2 = b0Var7;
                i19 = i17 + 1;
                b0Var5 = b0Var4;
                b0Var6 = b0Var3;
                size = i18;
                arrayList2 = arrayList;
                b0Var8 = b0Var;
                a0Var2 = a0Var;
                b0Var7 = b0Var2;
                iVar2 = iVar;
            }
            a0Var = a0Var3;
            i18 = size;
            i17 = i19;
            b0Var = b0Var8;
            arrayList = arrayList2;
            b0Var3 = b0Var6;
            b0Var2 = b0Var7;
            iVar = iVar2;
            b0Var4 = b0Var5;
            i19 = i17 + 1;
            b0Var5 = b0Var4;
            b0Var6 = b0Var3;
            size = i18;
            arrayList2 = arrayList;
            b0Var8 = b0Var;
            a0Var2 = a0Var;
            b0Var7 = b0Var2;
            iVar2 = iVar;
        }
        return target;
    }
}
