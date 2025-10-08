package x3;

import android.graphics.Path;
import com.tencent.qqmusic.mediaplayer.PlayerException;

/* loaded from: classes12.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public char f419672a;

    /* renamed from: b, reason: collision with root package name */
    public final float[] f419673b;

    public e(char c16, float[] fArr) {
        this.f419672a = c16;
        this.f419673b = fArr;
    }

    public static void a(Path path, float f16, float f17, float f18, float f19, float f26, float f27, float f28, boolean z16, boolean z17) {
        double d16;
        double d17;
        double radians = Math.toRadians(f28);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d18 = f16;
        double d19 = f17;
        double d26 = (d18 * dCos) + (d19 * dSin);
        double d27 = d18;
        double d28 = f26;
        double d29 = d26 / d28;
        double d36 = d19;
        double d37 = f27;
        double d38 = (((-f16) * dSin) + (d19 * dCos)) / d37;
        double d39 = f19;
        double d46 = ((f18 * dCos) + (d39 * dSin)) / d28;
        double d47 = (((-f18) * dSin) + (d39 * dCos)) / d37;
        double d48 = d29 - d46;
        double d49 = d38 - d47;
        double d56 = (d29 + d46) / 2.0d;
        double d57 = (d38 + d47) / 2.0d;
        double d58 = (d48 * d48) + (d49 * d49);
        if (d58 == 0.0d) {
            return;
        }
        double d59 = (1.0d / d58) - 0.25d;
        if (d59 < 0.0d) {
            float fSqrt = (float) (Math.sqrt(d58) / 1.99999d);
            a(path, f16, f17, f18, f19, f26 * fSqrt, f27 * fSqrt, f28, z16, z17);
            return;
        }
        double dSqrt = Math.sqrt(d59);
        double d66 = d48 * dSqrt;
        double d67 = dSqrt * d49;
        if (z16 == z17) {
            d16 = d56 - d67;
            d17 = d57 + d66;
        } else {
            d16 = d56 + d67;
            d17 = d57 - d66;
        }
        double dAtan2 = Math.atan2(d38 - d17, d29 - d16);
        double dAtan22 = Math.atan2(d47 - d17, d46 - d16) - dAtan2;
        if (z17 != (dAtan22 >= 0.0d)) {
            dAtan22 = dAtan22 > 0.0d ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
        }
        double d68 = d16 * d28;
        double d69 = d17 * d37;
        double d76 = (d68 * dCos) - (d69 * dSin);
        double d77 = (d68 * dSin) + (d69 * dCos);
        int iCeil = (int) Math.ceil(Math.abs((dAtan22 * 4.0d) / 3.141592653589793d));
        double dCos2 = Math.cos(radians);
        double dSin2 = Math.sin(radians);
        double dCos3 = Math.cos(dAtan2);
        double dSin3 = Math.sin(dAtan2);
        double d78 = d28;
        double d79 = -d78;
        double d86 = d79 * dCos2;
        double d87 = d37 * dSin2;
        double d88 = (d86 * dSin3) - (d87 * dCos3);
        double d89 = d79 * dSin2;
        double d96 = d37 * dCos2;
        double d97 = (dSin3 * d89) + (dCos3 * d96);
        double d98 = d89;
        double d99 = dAtan22 / iCeil;
        double d100 = dAtan2;
        int i16 = 0;
        while (i16 < iCeil) {
            double d101 = d100 + d99;
            double dSin4 = Math.sin(d101);
            double dCos4 = Math.cos(d101);
            double d102 = d76;
            double d103 = (d76 + ((d78 * dCos2) * dCos4)) - (d87 * dSin4);
            double d104 = d99;
            double d105 = d77 + (d78 * dSin2 * dCos4) + (d96 * dSin4);
            double d106 = (d86 * dSin4) - (d87 * dCos4);
            double d107 = d98;
            double d108 = (dSin4 * d107) + (dCos4 * d96);
            double d109 = d101 - d100;
            double dTan = Math.tan(d109 / 2.0d);
            double dSin5 = (Math.sin(d109) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
            double d110 = d96;
            double d111 = d27 + (d88 * dSin5);
            double d112 = d78;
            path.rLineTo(0.0f, 0.0f);
            path.cubicTo((float) d111, (float) (d36 + (d97 * dSin5)), (float) (d103 - (dSin5 * d106)), (float) (d105 - (dSin5 * d108)), (float) d103, (float) d105);
            i16++;
            d96 = d110;
            dCos2 = dCos2;
            d36 = d105;
            d100 = d101;
            dSin2 = dSin2;
            iCeil = iCeil;
            d78 = d112;
            d97 = d108;
            d88 = d106;
            d98 = d107;
            d99 = d104;
            d27 = d103;
            d76 = d102;
        }
    }

    public static void b(e[] eVarArr, Path path) {
        int i16;
        int i17;
        float[] fArr;
        char c16;
        int i18;
        float f16;
        float f17;
        float f18;
        float f19;
        float f26;
        float f27;
        float f28;
        float f29;
        float f36;
        float f37;
        float f38;
        float f39;
        float f46;
        float f47;
        float f48;
        float f49;
        float f56;
        float f57;
        float f58;
        float f59;
        float f66;
        e[] eVarArr2 = eVarArr;
        int i19 = 6;
        float[] fArr2 = new float[6];
        char c17 = 'm';
        int i26 = 0;
        char c18 = 'm';
        int i27 = 0;
        while (i27 < eVarArr2.length) {
            e eVar = eVarArr2[i27];
            char c19 = eVar.f419672a;
            float[] fArr3 = eVar.f419673b;
            float f67 = fArr2[i26];
            float f68 = fArr2[1];
            float f69 = fArr2[2];
            float f76 = fArr2[3];
            float f77 = fArr2[4];
            float f78 = fArr2[5];
            switch (c19) {
                case 'A':
                case PlayerException.EXCEPTION_IN_RELEASE /* 97 */:
                    i16 = 7;
                    break;
                case 'C':
                case 'c':
                    i16 = i19;
                    break;
                case 'H':
                case com.tencent.mm.plugin.appbrand.jsapi.pay.l.CTRL_INDEX /* 86 */:
                case 'h':
                case 'v':
                    i16 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i16 = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f77, f78);
                    f67 = f77;
                    f69 = f67;
                    f68 = f78;
                    f76 = f68;
                default:
                    i16 = 2;
                    break;
            }
            float f79 = f77;
            float f86 = f78;
            float f87 = f67;
            float f88 = f68;
            int i28 = i26;
            while (i28 < fArr3.length) {
                if (c19 != 'A') {
                    if (c19 != 'C') {
                        if (c19 == 'H') {
                            i17 = i28;
                            fArr = fArr3;
                            c16 = c19;
                            i18 = i27;
                            int i29 = i17 + 0;
                            path.lineTo(fArr[i29], f88);
                            f87 = fArr[i29];
                        } else if (c19 == 'Q') {
                            i17 = i28;
                            fArr = fArr3;
                            c16 = c19;
                            i18 = i27;
                            int i36 = i17 + 0;
                            int i37 = i17 + 1;
                            int i38 = i17 + 2;
                            int i39 = i17 + 3;
                            path.quadTo(fArr[i36], fArr[i37], fArr[i38], fArr[i39]);
                            f16 = fArr[i36];
                            f17 = fArr[i37];
                            f87 = fArr[i38];
                            f88 = fArr[i39];
                        } else if (c19 == 'V') {
                            i17 = i28;
                            fArr = fArr3;
                            c16 = c19;
                            i18 = i27;
                            int i46 = i17 + 0;
                            path.lineTo(f87, fArr[i46]);
                            f88 = fArr[i46];
                        } else if (c19 != 'a') {
                            if (c19 != 'c') {
                                if (c19 == 'h') {
                                    i17 = i28;
                                    int i47 = i17 + 0;
                                    path.rLineTo(fArr3[i47], 0.0f);
                                    f87 += fArr3[i47];
                                } else if (c19 != 'q') {
                                    if (c19 != 'v') {
                                        if (c19 != 'L') {
                                            if (c19 == 'M') {
                                                i17 = i28;
                                                f39 = fArr3[i17 + 0];
                                                f46 = fArr3[i17 + 1];
                                                if (i17 > 0) {
                                                    path.lineTo(f39, f46);
                                                } else {
                                                    path.moveTo(f39, f46);
                                                    f87 = f39;
                                                    f88 = f46;
                                                }
                                            } else if (c19 == 'S') {
                                                i17 = i28;
                                                float f89 = f88;
                                                float f96 = f87;
                                                if (c18 == 'c' || c18 == 's' || c18 == 'C' || c18 == 'S') {
                                                    f47 = (f89 * 2.0f) - f76;
                                                    f48 = (f96 * 2.0f) - f69;
                                                } else {
                                                    f48 = f96;
                                                    f47 = f89;
                                                }
                                                int i48 = i17 + 0;
                                                int i49 = i17 + 1;
                                                int i56 = i17 + 2;
                                                int i57 = i17 + 3;
                                                path.cubicTo(f48, f47, fArr3[i48], fArr3[i49], fArr3[i56], fArr3[i57]);
                                                float f97 = fArr3[i48];
                                                float f98 = fArr3[i49];
                                                f36 = fArr3[i56];
                                                f29 = fArr3[i57];
                                                f69 = f97;
                                                f76 = f98;
                                                f87 = f36;
                                                f88 = f29;
                                            } else if (c19 == 'T') {
                                                i17 = i28;
                                                float f99 = f88;
                                                float f100 = f87;
                                                if (c18 == 'q' || c18 == 't' || c18 == 'Q' || c18 == 'T') {
                                                    f49 = (f100 * 2.0f) - f69;
                                                    f56 = (f99 * 2.0f) - f76;
                                                } else {
                                                    f49 = f100;
                                                    f56 = f99;
                                                }
                                                int i58 = i17 + 0;
                                                int i59 = i17 + 1;
                                                path.quadTo(f49, f56, fArr3[i58], fArr3[i59]);
                                                f76 = f56;
                                                f69 = f49;
                                                fArr = fArr3;
                                                c16 = c19;
                                                i18 = i27;
                                                f87 = fArr3[i58];
                                                f88 = fArr3[i59];
                                            } else if (c19 == 'l') {
                                                i17 = i28;
                                                f37 = f88;
                                                int i66 = i17 + 0;
                                                int i67 = i17 + 1;
                                                path.rLineTo(fArr3[i66], fArr3[i67]);
                                                f87 += fArr3[i66];
                                                f38 = fArr3[i67];
                                            } else if (c19 == c17) {
                                                i17 = i28;
                                                float f101 = fArr3[i17 + 0];
                                                f87 += f101;
                                                float f102 = fArr3[i17 + 1];
                                                f88 += f102;
                                                if (i17 > 0) {
                                                    path.rLineTo(f101, f102);
                                                } else {
                                                    path.rMoveTo(f101, f102);
                                                }
                                            } else if (c19 != 's') {
                                                if (c19 == 't') {
                                                    if (c18 == 'q' || c18 == 't' || c18 == 'Q' || c18 == 'T') {
                                                        f59 = f87 - f69;
                                                        f66 = f88 - f76;
                                                    } else {
                                                        f66 = 0.0f;
                                                        f59 = 0.0f;
                                                    }
                                                    int i68 = i28 + 0;
                                                    int i69 = i28 + 1;
                                                    path.rQuadTo(f59, f66, fArr3[i68], fArr3[i69]);
                                                    f69 = f59 + f87;
                                                    float f103 = f66 + f88;
                                                    f87 += fArr3[i68];
                                                    f88 += fArr3[i69];
                                                    f76 = f103;
                                                }
                                                i17 = i28;
                                            } else {
                                                if (c18 == 'c' || c18 == 's' || c18 == 'C' || c18 == 'S') {
                                                    f57 = f88 - f76;
                                                    f58 = f87 - f69;
                                                } else {
                                                    f58 = 0.0f;
                                                    f57 = 0.0f;
                                                }
                                                int i76 = i28 + 0;
                                                int i77 = i28 + 1;
                                                int i78 = i28 + 2;
                                                int i79 = i28 + 3;
                                                i17 = i28;
                                                f18 = f88;
                                                float f104 = f87;
                                                path.rCubicTo(f58, f57, fArr3[i76], fArr3[i77], fArr3[i78], fArr3[i79]);
                                                f19 = fArr3[i76] + f104;
                                                f26 = fArr3[i77] + f18;
                                                f27 = f104 + fArr3[i78];
                                                f28 = fArr3[i79];
                                            }
                                            f86 = f88;
                                            f79 = f87;
                                        } else {
                                            i17 = i28;
                                            int i86 = i17 + 0;
                                            int i87 = i17 + 1;
                                            path.lineTo(fArr3[i86], fArr3[i87]);
                                            f39 = fArr3[i86];
                                            f46 = fArr3[i87];
                                        }
                                        f87 = f39;
                                        f88 = f46;
                                    } else {
                                        i17 = i28;
                                        f37 = f88;
                                        int i88 = i17 + 0;
                                        path.rLineTo(0.0f, fArr3[i88]);
                                        f38 = fArr3[i88];
                                    }
                                    f88 = f37 + f38;
                                } else {
                                    i17 = i28;
                                    f18 = f88;
                                    float f105 = f87;
                                    int i89 = i17 + 0;
                                    int i96 = i17 + 1;
                                    int i97 = i17 + 2;
                                    int i98 = i17 + 3;
                                    path.rQuadTo(fArr3[i89], fArr3[i96], fArr3[i97], fArr3[i98]);
                                    f19 = fArr3[i89] + f105;
                                    f26 = fArr3[i96] + f18;
                                    float f106 = f105 + fArr3[i97];
                                    float f107 = fArr3[i98];
                                    f27 = f106;
                                    f28 = f107;
                                }
                                fArr = fArr3;
                                c16 = c19;
                                i18 = i27;
                            } else {
                                i17 = i28;
                                f18 = f88;
                                float f108 = f87;
                                int i99 = i17 + 2;
                                int i100 = i17 + 3;
                                int i101 = i17 + 4;
                                int i102 = i17 + 5;
                                path.rCubicTo(fArr3[i17 + 0], fArr3[i17 + 1], fArr3[i99], fArr3[i100], fArr3[i101], fArr3[i102]);
                                f19 = fArr3[i99] + f108;
                                f26 = fArr3[i100] + f18;
                                f27 = f108 + fArr3[i101];
                                f28 = fArr3[i102];
                            }
                            f29 = f18 + f28;
                            f69 = f19;
                            f76 = f26;
                            f36 = f27;
                            f87 = f36;
                            f88 = f29;
                            fArr = fArr3;
                            c16 = c19;
                            i18 = i27;
                        } else {
                            i17 = i28;
                            float f109 = f88;
                            float f110 = f87;
                            int i103 = i17 + 5;
                            int i104 = i17 + 6;
                            fArr = fArr3;
                            c16 = c19;
                            i18 = i27;
                            a(path, f110, f109, fArr3[i103] + f110, fArr3[i104] + f109, fArr3[i17 + 0], fArr3[i17 + 1], fArr3[i17 + 2], fArr3[i17 + 3] != 0.0f, fArr3[i17 + 4] != 0.0f);
                            f87 = f110 + fArr[i103];
                            f88 = f109 + fArr[i104];
                        }
                        i28 = i17 + i16;
                        c18 = c16;
                        c19 = c18;
                        fArr3 = fArr;
                        i27 = i18;
                        c17 = 'm';
                        i26 = 0;
                    } else {
                        i17 = i28;
                        fArr = fArr3;
                        c16 = c19;
                        i18 = i27;
                        int i105 = i17 + 2;
                        int i106 = i17 + 3;
                        int i107 = i17 + 4;
                        int i108 = i17 + 5;
                        path.cubicTo(fArr[i17 + 0], fArr[i17 + 1], fArr[i105], fArr[i106], fArr[i107], fArr[i108]);
                        f87 = fArr[i107];
                        f88 = fArr[i108];
                        f16 = fArr[i105];
                        f17 = fArr[i106];
                    }
                    f69 = f16;
                    f76 = f17;
                    i28 = i17 + i16;
                    c18 = c16;
                    c19 = c18;
                    fArr3 = fArr;
                    i27 = i18;
                    c17 = 'm';
                    i26 = 0;
                } else {
                    i17 = i28;
                    fArr = fArr3;
                    c16 = c19;
                    i18 = i27;
                    int i109 = i17 + 5;
                    int i110 = i17 + 6;
                    a(path, f87, f88, fArr[i109], fArr[i110], fArr[i17 + 0], fArr[i17 + 1], fArr[i17 + 2], fArr[i17 + 3] != 0.0f, fArr[i17 + 4] != 0.0f);
                    f87 = fArr[i109];
                    f88 = fArr[i110];
                }
                f76 = f88;
                f69 = f87;
                i28 = i17 + i16;
                c18 = c16;
                c19 = c18;
                fArr3 = fArr;
                i27 = i18;
                c17 = 'm';
                i26 = 0;
            }
            int i111 = i27;
            int i112 = i26;
            fArr2[i112] = f87;
            fArr2[1] = f88;
            fArr2[2] = f69;
            fArr2[3] = f76;
            fArr2[4] = f79;
            fArr2[5] = f86;
            i27 = i111 + 1;
            i19 = 6;
            c17 = 'm';
            i26 = i112;
            c18 = eVarArr[i111].f419672a;
            eVarArr2 = eVarArr;
        }
    }
}
