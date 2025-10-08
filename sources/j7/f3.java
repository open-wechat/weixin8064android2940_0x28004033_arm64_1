package j7;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.Base64;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Stack;

/* loaded from: classes14.dex */
public class f3 {

    /* renamed from: h */
    public static HashSet f277796h;

    /* renamed from: a */
    public final Canvas f277797a;

    /* renamed from: b */
    public final float f277798b;

    /* renamed from: c */
    public t2 f277799c;

    /* renamed from: d */
    public b3 f277800d;

    /* renamed from: e */
    public Stack f277801e;

    /* renamed from: f */
    public Stack f277802f;

    /* renamed from: g */
    public Stack f277803g;

    public f3(Canvas canvas, float f16) {
        this.f277797a = canvas;
        this.f277798b = f16;
    }

    public static void a(float f16, float f17, float f18, float f19, float f26, boolean z16, boolean z17, float f27, float f28, b1 b1Var) {
        if (f16 == f27 && f17 == f28) {
            return;
        }
        if (f18 == 0.0f || f19 == 0.0f) {
            float f29 = f28;
            b1 b1Var2 = b1Var;
            b1Var2.b(f27, f29);
            return;
        }
        float fAbs = Math.abs(f18);
        float fAbs2 = Math.abs(f19);
        double radians = Math.toRadians(f26 % 360.0d);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d16 = (f16 - f27) / 2.0d;
        double d17 = (f17 - f28) / 2.0d;
        double d18 = (dCos * d16) + (dSin * d17);
        double d19 = ((-dSin) * d16) + (d17 * dCos);
        double d26 = fAbs * fAbs;
        double d27 = fAbs2 * fAbs2;
        double d28 = d18 * d18;
        double d29 = d19 * d19;
        double d36 = (d28 / d26) + (d29 / d27);
        if (d36 > 0.99999d) {
            double dSqrt = Math.sqrt(d36) * 1.00001d;
            fAbs = (float) (fAbs * dSqrt);
            fAbs2 = (float) (dSqrt * fAbs2);
            d26 = fAbs * fAbs;
            d27 = fAbs2 * fAbs2;
        }
        double d37 = z16 == z17 ? -1.0d : 1.0d;
        double d38 = d26 * d27;
        double d39 = d26 * d29;
        double d46 = d27 * d28;
        double d47 = ((d38 - d39) - d46) / (d39 + d46);
        if (d47 < 0.0d) {
            d47 = 0.0d;
        }
        double dSqrt2 = d37 * Math.sqrt(d47);
        double d48 = fAbs;
        double d49 = fAbs2;
        double d56 = ((d48 * d19) / d49) * dSqrt2;
        float f36 = fAbs;
        float f37 = fAbs2;
        double d57 = dSqrt2 * (-((d49 * d18) / d48));
        double d58 = ((f16 + f27) / 2.0d) + ((dCos * d56) - (dSin * d57));
        double d59 = ((f17 + f28) / 2.0d) + (dSin * d56) + (dCos * d57);
        double d66 = (d18 - d56) / d48;
        double d67 = (d19 - d57) / d49;
        double d68 = ((-d18) - d56) / d48;
        double d69 = ((-d19) - d57) / d49;
        double d76 = (d66 * d66) + (d67 * d67);
        double dAcos = (d67 < 0.0d ? -1.0d : 1.0d) * Math.acos(d66 / Math.sqrt(d76));
        double dSqrt3 = ((d66 * d68) + (d67 * d69)) / Math.sqrt(d76 * ((d68 * d68) + (d69 * d69)));
        double dAcos2 = ((d66 * d69) - (d67 * d68) < 0.0d ? -1.0d : 1.0d) * (dSqrt3 < -1.0d ? 3.141592653589793d : dSqrt3 > 1.0d ? 0.0d : Math.acos(dSqrt3));
        if (dAcos2 == 0.0d) {
            b1Var.b(f27, f28);
            return;
        }
        if (!z17 && dAcos2 > 0.0d) {
            dAcos2 -= 6.283185307179586d;
        } else if (z17 && dAcos2 < 0.0d) {
            dAcos2 += 6.283185307179586d;
        }
        double d77 = dAcos2 % 6.283185307179586d;
        double d78 = dAcos % 6.283185307179586d;
        int iCeil = (int) Math.ceil((Math.abs(d77) * 2.0d) / 3.141592653589793d);
        double d79 = d77 / iCeil;
        double d86 = d79 / 2.0d;
        double dSin2 = (Math.sin(d86) * 1.3333333333333333d) / (Math.cos(d86) + 1.0d);
        int i16 = iCeil * 6;
        float[] fArr = new float[i16];
        int i17 = 0;
        int i18 = 0;
        while (i17 < iCeil) {
            double d87 = (i17 * d79) + d78;
            double dCos2 = Math.cos(d87);
            double dSin3 = Math.sin(d87);
            int i19 = i18 + 1;
            int i26 = iCeil;
            int i27 = i16;
            fArr[i18] = (float) (dCos2 - (dSin2 * dSin3));
            int i28 = i19 + 1;
            double d88 = d59;
            fArr[i19] = (float) (dSin3 + (dCos2 * dSin2));
            double d89 = d87 + d79;
            double dCos3 = Math.cos(d89);
            double dSin4 = Math.sin(d89);
            int i29 = i28 + 1;
            double d96 = d79;
            fArr[i28] = (float) ((dSin2 * dSin4) + dCos3);
            int i36 = i29 + 1;
            fArr[i29] = (float) (dSin4 - (dSin2 * dCos3));
            int i37 = i36 + 1;
            fArr[i36] = (float) dCos3;
            i18 = i37 + 1;
            fArr[i37] = (float) dSin4;
            i17++;
            d59 = d88;
            d79 = d96;
            dSin2 = dSin2;
            iCeil = i26;
            i16 = i27;
        }
        int i38 = i16;
        Matrix matrix = new Matrix();
        matrix.postScale(f36, f37);
        matrix.postRotate(f26);
        matrix.postTranslate((float) d58, (float) d59);
        matrix.mapPoints(fArr);
        fArr[i38 - 2] = f27;
        fArr[i38 - 1] = f28;
        for (int i39 = 0; i39 < i38; i39 += 6) {
            b1Var.d(fArr[i39], fArr[i39 + 1], fArr[i39 + 2], fArr[i39 + 3], fArr[i39 + 4], fArr[i39 + 5]);
        }
    }

    public static int i(int i16, float f16) {
        int i17 = 255;
        int iRound = Math.round(((i16 >> 24) & 255) * f16);
        if (iRound < 0) {
            i17 = 0;
        } else if (iRound <= 255) {
            i17 = iRound;
        }
        return (i16 & 16777215) | (i17 << 24);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Path A(j7.f1 r24) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.f3.A(j7.f1):android.graphics.Path");
    }

    public final f0 B(t0 t0Var, t0 t0Var2, t0 t0Var3, t0 t0Var4) {
        float fD = t0Var != null ? t0Var.d(this) : 0.0f;
        float fE = t0Var2 != null ? t0Var2.e(this) : 0.0f;
        b3 b3Var = this.f277800d;
        f0 f0Var = b3Var.f277743g;
        if (f0Var == null) {
            f0Var = b3Var.f277742f;
        }
        return new f0(fD, fE, t0Var3 != null ? t0Var3.d(this) : f0Var.f277788c, t0Var4 != null ? t0Var4.e(this) : f0Var.f277789d);
    }

    public final Path C(x1 x1Var, boolean z16) {
        Path pathA;
        Path pathB;
        this.f277801e.push(this.f277800d);
        b3 b3Var = new b3(this, this.f277800d);
        this.f277800d = b3Var;
        U(b3Var, x1Var);
        if (!k() || !W()) {
            this.f277800d = (b3) this.f277801e.pop();
            return null;
        }
        if (x1Var instanceof r2) {
            if (!z16) {
                String.format("<use> elements inside a <clipPath> cannot reference another <use>", new Object[0]);
            }
            r2 r2Var = (r2) x1Var;
            a2 a2VarH = x1Var.f277728a.h(r2Var.f277952o);
            if (a2VarH == null) {
                String.format("Use reference '%s' not found", r2Var.f277952o);
                this.f277800d = (b3) this.f277801e.pop();
                return null;
            }
            if (!(a2VarH instanceof x1)) {
                this.f277800d = (b3) this.f277801e.pop();
                return null;
            }
            pathA = C((x1) a2VarH, false);
            if (pathA == null) {
                return null;
            }
            if (r2Var.f278033h == null) {
                r2Var.f278033h = c(pathA);
            }
            Matrix matrix = r2Var.f277917n;
            if (matrix != null) {
                pathA.transform(matrix);
            }
        } else if (x1Var instanceof p0) {
            p0 p0Var = (p0) x1Var;
            if (x1Var instanceof z0) {
                pathA = new x2(((z0) x1Var).f278051o).f278034a;
                if (x1Var.f278033h == null) {
                    x1Var.f278033h = c(pathA);
                }
            } else {
                pathA = x1Var instanceof f1 ? A((f1) x1Var) : x1Var instanceof h0 ? x((h0) x1Var) : x1Var instanceof m0 ? y((m0) x1Var) : x1Var instanceof d1 ? z((d1) x1Var) : null;
            }
            if (pathA == null) {
                return null;
            }
            if (p0Var.f278033h == null) {
                p0Var.f278033h = c(pathA);
            }
            Matrix matrix2 = p0Var.f277908n;
            if (matrix2 != null) {
                pathA.transform(matrix2);
            }
            pathA.setFillType(v());
        } else {
            if (!(x1Var instanceof j2)) {
                String.format("Invalid %s element found in clipPath definition", x1Var.o());
                return null;
            }
            j2 j2Var = (j2) x1Var;
            List list = j2Var.f277881n;
            float fE = 0.0f;
            float fD = (list == null || ((ArrayList) list).size() == 0) ? 0.0f : ((t0) ((ArrayList) j2Var.f277881n).get(0)).d(this);
            List list2 = j2Var.f277882o;
            float fE2 = (list2 == null || ((ArrayList) list2).size() == 0) ? 0.0f : ((t0) ((ArrayList) j2Var.f277882o).get(0)).e(this);
            List list3 = j2Var.f277883p;
            float fD2 = (list3 == null || ((ArrayList) list3).size() == 0) ? 0.0f : ((t0) ((ArrayList) j2Var.f277883p).get(0)).d(this);
            List list4 = j2Var.f277884q;
            if (list4 != null && ((ArrayList) list4).size() != 0) {
                fE = ((t0) ((ArrayList) j2Var.f277884q).get(0)).e(this);
            }
            if (this.f277800d.f277737a.A != n1.Start) {
                float fD3 = d(j2Var);
                if (this.f277800d.f277737a.A == n1.Middle) {
                    fD3 /= 2.0f;
                }
                fD -= fD3;
            }
            if (j2Var.f278033h == null) {
                c3 c3Var = new c3(this, fD, fE2);
                n(j2Var, c3Var);
                RectF rectF = c3Var.f277763c;
                j2Var.f278033h = new f0(rectF.left, rectF.top, rectF.width(), rectF.height());
            }
            Path path = new Path();
            n(j2Var, new a3(this, fD + fD2, fE2 + fE, path));
            Matrix matrix3 = j2Var.f277839r;
            if (matrix3 != null) {
                path.transform(matrix3);
            }
            path.setFillType(v());
            pathA = path;
        }
        if (this.f277800d.f277737a.K != null && (pathB = b(x1Var, x1Var.f278033h)) != null) {
            pathA.op(pathB, Path.Op.INTERSECT);
        }
        this.f277800d = (b3) this.f277801e.pop();
        return pathA;
    }

    public final void D(x1 x1Var) {
        E(x1Var, x1Var.f278033h);
    }

    public final void E(x1 x1Var, f0 f0Var) {
        if (this.f277800d.f277737a.M != null) {
            Paint paint = new Paint();
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            Canvas canvas = this.f277797a;
            canvas.saveLayer(null, paint, 31);
            Paint paint2 = new Paint();
            paint2.setColorFilter(new ColorMatrixColorFilter(new ColorMatrix(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.2127f, 0.7151f, 0.0722f, 0.0f, 0.0f})));
            canvas.saveLayer(null, paint2, 31);
            w0 w0Var = (w0) this.f277799c.h(this.f277800d.f277737a.M);
            M(w0Var, x1Var, f0Var);
            canvas.restore();
            Paint paint3 = new Paint();
            paint3.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
            canvas.saveLayer(null, paint3, 31);
            M(w0Var, x1Var, f0Var);
            canvas.restore();
            canvas.restore();
        }
        P();
    }

    public final boolean F() {
        a2 a2VarH;
        int i16 = 0;
        if (!(this.f277800d.f277737a.f277944s.floatValue() < 1.0f || this.f277800d.f277737a.M != null)) {
            return false;
        }
        int iFloatValue = (int) (this.f277800d.f277737a.f277944s.floatValue() * 256.0f);
        if (iFloatValue >= 0) {
            i16 = 255;
            if (iFloatValue <= 255) {
                i16 = iFloatValue;
            }
        }
        this.f277797a.saveLayerAlpha(null, i16, 31);
        this.f277801e.push(this.f277800d);
        b3 b3Var = new b3(this, this.f277800d);
        this.f277800d = b3Var;
        String str = b3Var.f277737a.M;
        if (str != null && ((a2VarH = this.f277799c.h(str)) == null || !(a2VarH instanceof w0))) {
            String.format("Mask reference '%s' not found", this.f277800d.f277737a.M);
            this.f277800d.f277737a.M = null;
        }
        return true;
    }

    public final void G(s1 s1Var, f0 f0Var, f0 f0Var2, c0 c0Var) {
        if (f0Var.f277788c == 0.0f || f0Var.f277789d == 0.0f) {
            return;
        }
        if (c0Var == null && (c0Var = s1Var.f277760n) == null) {
            c0Var = c0.f277749d;
        }
        U(this.f277800d, s1Var);
        if (k()) {
            b3 b3Var = this.f277800d;
            b3Var.f277742f = f0Var;
            if (!b3Var.f277737a.B.booleanValue()) {
                f0 f0Var3 = this.f277800d.f277742f;
                N(f0Var3.f277786a, f0Var3.f277787b, f0Var3.f277788c, f0Var3.f277789d);
            }
            f(s1Var, this.f277800d.f277742f);
            Canvas canvas = this.f277797a;
            if (f0Var2 != null) {
                canvas.concat(e(this.f277800d.f277742f, f0Var2, c0Var));
                this.f277800d.f277743g = s1Var.f277783o;
            } else {
                f0 f0Var4 = this.f277800d.f277742f;
                canvas.translate(f0Var4.f277786a, f0Var4.f277787b);
            }
            boolean zF = F();
            V();
            I(s1Var, true);
            if (zF) {
                E(s1Var, s1Var.f278033h);
            }
            S(s1Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(a2 a2Var) {
        t0 t0Var;
        String str;
        int iIndexOf;
        Set setG;
        t0 t0Var2;
        Boolean bool;
        if (a2Var instanceof x0) {
            return;
        }
        Q();
        if ((a2Var instanceof y1) && (bool = ((y1) a2Var).f278042d) != null) {
            this.f277800d.f277744h = bool.booleanValue();
        }
        if (a2Var instanceof s1) {
            s1 s1Var = (s1) a2Var;
            G(s1Var, B(s1Var.f277972p, s1Var.f277973q, s1Var.f277974r, s1Var.f277975s), s1Var.f277783o, s1Var.f277760n);
        } else {
            Bitmap bitmap = null;
            if (a2Var instanceof r2) {
                r2 r2Var = (r2) a2Var;
                t0 t0Var3 = r2Var.f277955r;
                if ((t0Var3 == null || !t0Var3.g()) && ((t0Var2 = r2Var.f277956s) == null || !t0Var2.g())) {
                    U(this.f277800d, r2Var);
                    if (k()) {
                        a2 a2VarH = r2Var.f277728a.h(r2Var.f277952o);
                        if (a2VarH == null) {
                            String.format("Use reference '%s' not found", r2Var.f277952o);
                        } else {
                            Matrix matrix = r2Var.f277917n;
                            Canvas canvas = this.f277797a;
                            if (matrix != null) {
                                canvas.concat(matrix);
                            }
                            t0 t0Var4 = r2Var.f277953p;
                            float fD = t0Var4 != null ? t0Var4.d(this) : 0.0f;
                            t0 t0Var5 = r2Var.f277954q;
                            canvas.translate(fD, t0Var5 != null ? t0Var5.e(this) : 0.0f);
                            f(r2Var, r2Var.f278033h);
                            boolean zF = F();
                            this.f277802f.push(r2Var);
                            this.f277803g.push(this.f277797a.getMatrix());
                            if (a2VarH instanceof s1) {
                                s1 s1Var2 = (s1) a2VarH;
                                f0 f0VarB = B(null, null, r2Var.f277955r, r2Var.f277956s);
                                Q();
                                G(s1Var2, f0VarB, s1Var2.f277783o, s1Var2.f277760n);
                                P();
                            } else if (a2VarH instanceof g2) {
                                t0 t0Var6 = r2Var.f277955r;
                                q2 q2Var = q2.percent;
                                if (t0Var6 == null) {
                                    t0Var6 = new t0(100.0f, q2Var);
                                }
                                t0 t0Var7 = r2Var.f277956s;
                                if (t0Var7 == null) {
                                    t0Var7 = new t0(100.0f, q2Var);
                                }
                                f0 f0VarB2 = B(null, null, t0Var6, t0Var7);
                                Q();
                                g2 g2Var = (g2) a2VarH;
                                if (f0VarB2.f277788c != 0.0f && f0VarB2.f277789d != 0.0f) {
                                    c0 c0Var = g2Var.f277760n;
                                    if (c0Var == null) {
                                        c0Var = c0.f277749d;
                                    }
                                    U(this.f277800d, g2Var);
                                    b3 b3Var = this.f277800d;
                                    b3Var.f277742f = f0VarB2;
                                    if (!b3Var.f277737a.B.booleanValue()) {
                                        f0 f0Var = this.f277800d.f277742f;
                                        N(f0Var.f277786a, f0Var.f277787b, f0Var.f277788c, f0Var.f277789d);
                                    }
                                    f0 f0Var2 = g2Var.f277783o;
                                    if (f0Var2 != null) {
                                        canvas.concat(e(this.f277800d.f277742f, f0Var2, c0Var));
                                        this.f277800d.f277743g = g2Var.f277783o;
                                    } else {
                                        f0 f0Var3 = this.f277800d.f277742f;
                                        canvas.translate(f0Var3.f277786a, f0Var3.f277787b);
                                    }
                                    boolean zF2 = F();
                                    I(g2Var, true);
                                    if (zF2) {
                                        E(g2Var, g2Var.f278033h);
                                    }
                                    S(g2Var);
                                }
                                P();
                            } else {
                                H(a2VarH);
                            }
                            this.f277802f.pop();
                            this.f277803g.pop();
                            if (zF) {
                                E(r2Var, r2Var.f278033h);
                            }
                            S(r2Var);
                        }
                    }
                }
            } else if (a2Var instanceof f2) {
                f2 f2Var = (f2) a2Var;
                U(this.f277800d, f2Var);
                if (k()) {
                    Matrix matrix2 = f2Var.f277917n;
                    if (matrix2 != null) {
                        this.f277797a.concat(matrix2);
                    }
                    f(f2Var, f2Var.f278033h);
                    boolean zF3 = F();
                    String language = Locale.getDefault().getLanguage();
                    Iterator it = f2Var.f277989i.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        a2 a2Var2 = (a2) it.next();
                        if (a2Var2 instanceof t1) {
                            t1 t1Var = (t1) a2Var2;
                            if (t1Var.a() == null && ((setG = t1Var.g()) == null || (!setG.isEmpty() && setG.contains(language)))) {
                                Set setJ = t1Var.j();
                                if (setJ != null) {
                                    if (f277796h == null) {
                                        synchronized (f3.class) {
                                            HashSet hashSet = new HashSet();
                                            f277796h = hashSet;
                                            hashSet.add("Structure");
                                            f277796h.add("BasicStructure");
                                            f277796h.add("ConditionalProcessing");
                                            f277796h.add("Image");
                                            f277796h.add("Style");
                                            f277796h.add("ViewportAttribute");
                                            f277796h.add("Shape");
                                            f277796h.add("BasicText");
                                            f277796h.add("PaintAttribute");
                                            f277796h.add("BasicPaintAttribute");
                                            f277796h.add("OpacityAttribute");
                                            f277796h.add("BasicGraphicsAttribute");
                                            f277796h.add("Marker");
                                            f277796h.add("Gradient");
                                            f277796h.add("Pattern");
                                            f277796h.add("Clip");
                                            f277796h.add("BasicClip");
                                            f277796h.add("Mask");
                                            f277796h.add("View");
                                        }
                                    }
                                    if (setJ.isEmpty() || !f277796h.containsAll(setJ)) {
                                    }
                                }
                                Set setE = t1Var.e();
                                if (setE == null) {
                                    Set setN = t1Var.n();
                                    if (setN == null) {
                                        H(a2Var2);
                                        break;
                                    }
                                    setN.isEmpty();
                                } else {
                                    setE.isEmpty();
                                }
                            }
                        }
                    }
                    if (zF3) {
                        E(f2Var, f2Var.f278033h);
                    }
                    S(f2Var);
                }
            } else if (a2Var instanceof q0) {
                q0 q0Var = (q0) a2Var;
                q0Var.o();
                U(this.f277800d, q0Var);
                if (k()) {
                    Matrix matrix3 = q0Var.f277917n;
                    if (matrix3 != null) {
                        this.f277797a.concat(matrix3);
                    }
                    f(q0Var, q0Var.f278033h);
                    boolean zF4 = F();
                    I(q0Var, true);
                    if (zF4) {
                        E(q0Var, q0Var.f278033h);
                    }
                    S(q0Var);
                }
            } else {
                if (a2Var instanceof s0) {
                    s0 s0Var = (s0) a2Var;
                    t0 t0Var8 = s0Var.f277969r;
                    if (t0Var8 != null && !t0Var8.g() && (t0Var = s0Var.f277970s) != null && !t0Var.g() && (str = s0Var.f277966o) != null) {
                        c0 c0Var2 = s0Var.f277760n;
                        if (c0Var2 == null) {
                            c0Var2 = c0.f277749d;
                        }
                        if (str.startsWith("data:") && str.length() >= 14 && (iIndexOf = str.indexOf(44)) >= 12 && ";base64".equals(str.substring(iIndexOf - 7, iIndexOf))) {
                            try {
                                byte[] bArrDecode = Base64.decode(str.substring(iIndexOf + 1), 0);
                                int length = bArrDecode.length;
                                ArrayList arrayList = new ArrayList();
                                ThreadLocal threadLocal = je0.c.f279565a;
                                arrayList.add(Integer.valueOf(length));
                                arrayList.add(0);
                                arrayList.add(bArrDecode);
                                Object obj = new Object();
                                Collections.reverse(arrayList);
                                ie0.a.d(obj, arrayList.toArray(), "com/caverock/androidsvg/SVGAndroidRenderer", "checkForImageDataURL", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                                Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
                                ie0.a.e(obj, bitmapDecodeByteArray, "com/caverock/androidsvg/SVGAndroidRenderer", "checkForImageDataURL", "(Ljava/lang/String;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                                bitmap = bitmapDecodeByteArray;
                            } catch (Exception unused) {
                            }
                        }
                        if (bitmap != null) {
                            f0 f0Var4 = new f0(0.0f, 0.0f, bitmap.getWidth(), bitmap.getHeight());
                            U(this.f277800d, s0Var);
                            if (k() && W()) {
                                Matrix matrix4 = s0Var.f277971t;
                                Canvas canvas2 = this.f277797a;
                                if (matrix4 != null) {
                                    canvas2.concat(matrix4);
                                }
                                t0 t0Var9 = s0Var.f277967p;
                                float fD2 = t0Var9 != null ? t0Var9.d(this) : 0.0f;
                                t0 t0Var10 = s0Var.f277968q;
                                float fE = t0Var10 != null ? t0Var10.e(this) : 0.0f;
                                float fD3 = s0Var.f277969r.d(this);
                                float fD4 = s0Var.f277970s.d(this);
                                b3 b3Var2 = this.f277800d;
                                b3Var2.f277742f = new f0(fD2, fE, fD3, fD4);
                                if (!b3Var2.f277737a.B.booleanValue()) {
                                    f0 f0Var5 = this.f277800d.f277742f;
                                    N(f0Var5.f277786a, f0Var5.f277787b, f0Var5.f277788c, f0Var5.f277789d);
                                }
                                s0Var.f278033h = this.f277800d.f277742f;
                                S(s0Var);
                                f(s0Var, s0Var.f278033h);
                                boolean zF5 = F();
                                V();
                                canvas2.save();
                                canvas2.concat(e(this.f277800d.f277742f, f0Var4, c0Var2));
                                canvas2.drawBitmap(bitmap, 0.0f, 0.0f, new Paint(this.f277800d.f277737a.T != m1.optimizeSpeed ? 2 : 0));
                                canvas2.restore();
                                if (zF5) {
                                    E(s0Var, s0Var.f278033h);
                                }
                            }
                        }
                    }
                } else if (a2Var instanceof z0) {
                    z0 z0Var = (z0) a2Var;
                    if (z0Var.f278051o != null) {
                        U(this.f277800d, z0Var);
                        if (k() && W()) {
                            b3 b3Var3 = this.f277800d;
                            if (b3Var3.f277739c || b3Var3.f277738b) {
                                Matrix matrix5 = z0Var.f277908n;
                                if (matrix5 != null) {
                                    this.f277797a.concat(matrix5);
                                }
                                Path path = new x2(z0Var.f278051o).f278034a;
                                if (z0Var.f278033h == null) {
                                    z0Var.f278033h = c(path);
                                }
                                S(z0Var);
                                g(z0Var);
                                f(z0Var, z0Var.f278033h);
                                boolean zF6 = F();
                                b3 b3Var4 = this.f277800d;
                                if (b3Var4.f277738b) {
                                    i1 i1Var = b3Var4.f277737a.f277934f;
                                    path.setFillType((i1Var == null || i1Var != i1.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                    l(z0Var, path);
                                }
                                if (this.f277800d.f277739c) {
                                    m(path);
                                }
                                L(z0Var);
                                if (zF6) {
                                    E(z0Var, z0Var.f278033h);
                                }
                            }
                        }
                    }
                } else if (a2Var instanceof f1) {
                    f1 f1Var = (f1) a2Var;
                    t0 t0Var11 = f1Var.f277792q;
                    if (t0Var11 != null && f1Var.f277793r != null && !t0Var11.g() && !f1Var.f277793r.g()) {
                        U(this.f277800d, f1Var);
                        if (k() && W()) {
                            Matrix matrix6 = f1Var.f277908n;
                            if (matrix6 != null) {
                                this.f277797a.concat(matrix6);
                            }
                            Path pathA = A(f1Var);
                            S(f1Var);
                            g(f1Var);
                            f(f1Var, f1Var.f278033h);
                            boolean zF7 = F();
                            if (this.f277800d.f277738b) {
                                l(f1Var, pathA);
                            }
                            if (this.f277800d.f277739c) {
                                m(pathA);
                            }
                            if (zF7) {
                                E(f1Var, f1Var.f278033h);
                            }
                        }
                    }
                } else if (a2Var instanceof h0) {
                    h0 h0Var = (h0) a2Var;
                    t0 t0Var12 = h0Var.f277817q;
                    if (t0Var12 != null && !t0Var12.g()) {
                        U(this.f277800d, h0Var);
                        if (k() && W()) {
                            Matrix matrix7 = h0Var.f277908n;
                            if (matrix7 != null) {
                                this.f277797a.concat(matrix7);
                            }
                            Path pathX = x(h0Var);
                            S(h0Var);
                            g(h0Var);
                            f(h0Var, h0Var.f278033h);
                            boolean zF8 = F();
                            if (this.f277800d.f277738b) {
                                l(h0Var, pathX);
                            }
                            if (this.f277800d.f277739c) {
                                m(pathX);
                            }
                            if (zF8) {
                                E(h0Var, h0Var.f278033h);
                            }
                        }
                    }
                } else if (a2Var instanceof m0) {
                    m0 m0Var = (m0) a2Var;
                    t0 t0Var13 = m0Var.f277861q;
                    if (t0Var13 != null && m0Var.f277862r != null && !t0Var13.g() && !m0Var.f277862r.g()) {
                        U(this.f277800d, m0Var);
                        if (k() && W()) {
                            Matrix matrix8 = m0Var.f277908n;
                            if (matrix8 != null) {
                                this.f277797a.concat(matrix8);
                            }
                            Path pathY = y(m0Var);
                            S(m0Var);
                            g(m0Var);
                            f(m0Var, m0Var.f278033h);
                            boolean zF9 = F();
                            if (this.f277800d.f277738b) {
                                l(m0Var, pathY);
                            }
                            if (this.f277800d.f277739c) {
                                m(pathY);
                            }
                            if (zF9) {
                                E(m0Var, m0Var.f278033h);
                            }
                        }
                    }
                } else if (a2Var instanceof u0) {
                    u0 u0Var = (u0) a2Var;
                    U(this.f277800d, u0Var);
                    if (k() && W() && this.f277800d.f277739c) {
                        Matrix matrix9 = u0Var.f277908n;
                        if (matrix9 != null) {
                            this.f277797a.concat(matrix9);
                        }
                        t0 t0Var14 = u0Var.f277985o;
                        float fD5 = t0Var14 == null ? 0.0f : t0Var14.d(this);
                        t0 t0Var15 = u0Var.f277986p;
                        float fE2 = t0Var15 == null ? 0.0f : t0Var15.e(this);
                        t0 t0Var16 = u0Var.f277987q;
                        float fD6 = t0Var16 == null ? 0.0f : t0Var16.d(this);
                        t0 t0Var17 = u0Var.f277988r;
                        fE = t0Var17 != null ? t0Var17.e(this) : 0.0f;
                        if (u0Var.f278033h == null) {
                            u0Var.f278033h = new f0(Math.min(fD5, fD6), Math.min(fE2, fE), Math.abs(fD6 - fD5), Math.abs(fE - fE2));
                        }
                        Path path2 = new Path();
                        path2.moveTo(fD5, fE2);
                        path2.lineTo(fD6, fE);
                        S(u0Var);
                        g(u0Var);
                        f(u0Var, u0Var.f278033h);
                        boolean zF10 = F();
                        m(path2);
                        L(u0Var);
                        if (zF10) {
                            E(u0Var, u0Var.f278033h);
                        }
                    }
                } else if (a2Var instanceof e1) {
                    d1 d1Var = (e1) a2Var;
                    U(this.f277800d, d1Var);
                    if (k() && W()) {
                        b3 b3Var5 = this.f277800d;
                        if (b3Var5.f277739c || b3Var5.f277738b) {
                            Matrix matrix10 = d1Var.f277908n;
                            if (matrix10 != null) {
                                this.f277797a.concat(matrix10);
                            }
                            if (d1Var.f277775o.length >= 2) {
                                Path pathZ = z(d1Var);
                                S(d1Var);
                                g(d1Var);
                                f(d1Var, d1Var.f278033h);
                                boolean zF11 = F();
                                if (this.f277800d.f277738b) {
                                    l(d1Var, pathZ);
                                }
                                if (this.f277800d.f277739c) {
                                    m(pathZ);
                                }
                                L(d1Var);
                                if (zF11) {
                                    E(d1Var, d1Var.f278033h);
                                }
                            }
                        }
                    }
                } else if (a2Var instanceof d1) {
                    d1 d1Var2 = (d1) a2Var;
                    U(this.f277800d, d1Var2);
                    if (k() && W()) {
                        b3 b3Var6 = this.f277800d;
                        if (b3Var6.f277739c || b3Var6.f277738b) {
                            Matrix matrix11 = d1Var2.f277908n;
                            if (matrix11 != null) {
                                this.f277797a.concat(matrix11);
                            }
                            if (d1Var2.f277775o.length >= 2) {
                                Path pathZ2 = z(d1Var2);
                                S(d1Var2);
                                i1 i1Var2 = this.f277800d.f277737a.f277934f;
                                pathZ2.setFillType((i1Var2 == null || i1Var2 != i1.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD);
                                g(d1Var2);
                                f(d1Var2, d1Var2.f278033h);
                                boolean zF12 = F();
                                if (this.f277800d.f277738b) {
                                    l(d1Var2, pathZ2);
                                }
                                if (this.f277800d.f277739c) {
                                    m(pathZ2);
                                }
                                L(d1Var2);
                                if (zF12) {
                                    E(d1Var2, d1Var2.f278033h);
                                }
                            }
                        }
                    }
                } else if (a2Var instanceof j2) {
                    j2 j2Var = (j2) a2Var;
                    U(this.f277800d, j2Var);
                    if (k()) {
                        Matrix matrix12 = j2Var.f277839r;
                        if (matrix12 != null) {
                            this.f277797a.concat(matrix12);
                        }
                        List list = j2Var.f277881n;
                        float fD7 = (list == null || ((ArrayList) list).size() == 0) ? 0.0f : ((t0) ((ArrayList) j2Var.f277881n).get(0)).d(this);
                        List list2 = j2Var.f277882o;
                        float fE3 = (list2 == null || ((ArrayList) list2).size() == 0) ? 0.0f : ((t0) ((ArrayList) j2Var.f277882o).get(0)).e(this);
                        List list3 = j2Var.f277883p;
                        float fD8 = (list3 == null || ((ArrayList) list3).size() == 0) ? 0.0f : ((t0) ((ArrayList) j2Var.f277883p).get(0)).d(this);
                        List list4 = j2Var.f277884q;
                        if (list4 != null && ((ArrayList) list4).size() != 0) {
                            fE = ((t0) ((ArrayList) j2Var.f277884q).get(0)).e(this);
                        }
                        n1 n1VarU = u();
                        if (n1VarU != n1.Start) {
                            float fD9 = d(j2Var);
                            if (n1VarU == n1.Middle) {
                                fD9 /= 2.0f;
                            }
                            fD7 -= fD9;
                        }
                        if (j2Var.f278033h == null) {
                            c3 c3Var = new c3(this, fD7, fE3);
                            n(j2Var, c3Var);
                            RectF rectF = c3Var.f277763c;
                            j2Var.f278033h = new f0(rectF.left, rectF.top, rectF.width(), rectF.height());
                        }
                        S(j2Var);
                        g(j2Var);
                        f(j2Var, j2Var.f278033h);
                        boolean zF13 = F();
                        n(j2Var, new z2(this, fD7 + fD8, fE3 + fE));
                        if (zF13) {
                            E(j2Var, j2Var.f278033h);
                        }
                    }
                }
            }
        }
        P();
    }

    public final void I(w1 w1Var, boolean z16) {
        if (z16) {
            this.f277802f.push(w1Var);
            this.f277803g.push(this.f277797a.getMatrix());
        }
        Iterator it = w1Var.f().iterator();
        while (it.hasNext()) {
            H((a2) it.next());
        }
        if (z16) {
            this.f277802f.pop();
            this.f277803g.pop();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0070  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void J(j7.t2 r10, j7.d0 r11) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.f3.J(j7.t2, j7.d0):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x00fc A[PHI: r1
  0x00fc: PHI (r1v1 float) = (r1v0 float), (r1v2 float) binds: [B:141:0x00f1, B:145:0x00fb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void K(j7.v0 r13, j7.w2 r14) {
        /*
            Method dump skipped, instructions count: 336
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.f3.K(j7.v0, j7.w2):void");
    }

    public final void L(p0 p0Var) {
        v0 v0Var;
        v0 v0Var2;
        v0 v0Var3;
        float f16;
        float f17;
        List list;
        int size;
        r1 r1Var = this.f277800d.f277737a;
        String str = r1Var.D;
        if (str == null && r1Var.E == null && r1Var.F == null) {
            return;
        }
        if (str == null) {
            v0Var = null;
        } else {
            a2 a2VarH = p0Var.f277728a.h(str);
            if (a2VarH != null) {
                v0Var = (v0) a2VarH;
            } else {
                String.format("Marker reference '%s' not found", this.f277800d.f277737a.D);
                v0Var = null;
            }
        }
        String str2 = this.f277800d.f277737a.E;
        if (str2 == null) {
            v0Var2 = null;
        } else {
            a2 a2VarH2 = p0Var.f277728a.h(str2);
            if (a2VarH2 != null) {
                v0Var2 = (v0) a2VarH2;
            } else {
                String.format("Marker reference '%s' not found", this.f277800d.f277737a.E);
                v0Var2 = null;
            }
        }
        String str3 = this.f277800d.f277737a.F;
        if (str3 == null) {
            v0Var3 = null;
        } else {
            a2 a2VarH3 = p0Var.f277728a.h(str3);
            if (a2VarH3 != null) {
                v0Var3 = (v0) a2VarH3;
            } else {
                String.format("Marker reference '%s' not found", this.f277800d.f277737a.F);
                v0Var3 = null;
            }
        }
        if (p0Var instanceof z0) {
            list = new v2(this, ((z0) p0Var).f278051o).f278009a;
        } else if (p0Var instanceof u0) {
            u0 u0Var = (u0) p0Var;
            t0 t0Var = u0Var.f277985o;
            float fD = t0Var != null ? t0Var.d(this) : 0.0f;
            t0 t0Var2 = u0Var.f277986p;
            float fE = t0Var2 != null ? t0Var2.e(this) : 0.0f;
            t0 t0Var3 = u0Var.f277987q;
            float fD2 = t0Var3 != null ? t0Var3.d(this) : 0.0f;
            t0 t0Var4 = u0Var.f277988r;
            float fE2 = t0Var4 != null ? t0Var4.e(this) : 0.0f;
            ArrayList arrayList = new ArrayList(2);
            float f18 = fD2 - fD;
            float f19 = fE2 - fE;
            arrayList.add(new w2(this, fD, fE, f18, f19));
            arrayList.add(new w2(this, fD2, fE2, f18, f19));
            list = arrayList;
        } else {
            d1 d1Var = (d1) p0Var;
            int length = d1Var.f277775o.length;
            if (length < 2) {
                list = null;
            } else {
                ArrayList arrayList2 = new ArrayList();
                float[] fArr = d1Var.f277775o;
                w2 w2Var = new w2(this, fArr[0], fArr[1], 0.0f, 0.0f);
                int i16 = 2;
                float f26 = 0.0f;
                float f27 = 0.0f;
                while (true) {
                    f16 = w2Var.f278026b;
                    f17 = w2Var.f278025a;
                    if (i16 >= length) {
                        break;
                    }
                    float[] fArr2 = d1Var.f277775o;
                    float f28 = fArr2[i16];
                    float f29 = fArr2[i16 + 1];
                    w2Var.a(f28, f29);
                    arrayList2.add(w2Var);
                    w2Var = new w2(this, f28, f29, f28 - f17, f29 - f16);
                    i16 += 2;
                    f27 = f29;
                    f26 = f28;
                }
                if (d1Var instanceof e1) {
                    float[] fArr3 = d1Var.f277775o;
                    float f36 = fArr3[0];
                    if (f26 != f36) {
                        float f37 = fArr3[1];
                        if (f27 != f37) {
                            w2Var.a(f36, f37);
                            arrayList2.add(w2Var);
                            w2 w2Var2 = new w2(this, f36, f37, f36 - f17, f37 - f16);
                            w2Var2.b((w2) arrayList2.get(0));
                            arrayList2.add(w2Var2);
                            arrayList2.set(0, w2Var2);
                        }
                    }
                } else {
                    arrayList2.add(w2Var);
                }
                list = arrayList2;
            }
        }
        if (list == null || (size = list.size()) == 0) {
            return;
        }
        r1 r1Var2 = this.f277800d.f277737a;
        r1Var2.F = null;
        r1Var2.E = null;
        r1Var2.D = null;
        if (v0Var != null) {
            K(v0Var, (w2) list.get(0));
        }
        if (v0Var2 != null && list.size() > 2) {
            int i17 = 1;
            w2 w2Var3 = (w2) list.get(0);
            w2 w2Var4 = (w2) list.get(1);
            while (i17 < size - 1) {
                i17++;
                w2 w2Var5 = (w2) list.get(i17);
                if (w2Var4.f278029e) {
                    float f38 = w2Var4.f278027c;
                    float f39 = w2Var4.f278028d;
                    float f46 = w2Var3.f278025a;
                    float f47 = w2Var4.f278025a;
                    float f48 = w2Var4.f278026b;
                    float f49 = ((f47 - f46) * f38) + ((f48 - w2Var3.f278026b) * f39);
                    if (f49 == 0.0f) {
                        f49 = ((w2Var5.f278025a - f47) * f38) + ((w2Var5.f278026b - f48) * f39);
                    }
                    if (f49 <= 0.0f && (f49 != 0.0f || (f38 <= 0.0f && f39 < 0.0f))) {
                        w2Var4.f278027c = -f38;
                        w2Var4.f278028d = -f39;
                    }
                }
                K(v0Var2, w2Var4);
                w2Var3 = w2Var4;
                w2Var4 = w2Var5;
            }
        }
        if (v0Var3 != null) {
            K(v0Var3, (w2) list.get(size - 1));
        }
    }

    public final void M(w0 w0Var, x1 x1Var, f0 f0Var) {
        float fD;
        float fE;
        Boolean bool = w0Var.f278021n;
        boolean z16 = true;
        if (bool != null && bool.booleanValue()) {
            t0 t0Var = w0Var.f278023p;
            fD = t0Var != null ? t0Var.d(this) : f0Var.f277788c;
            t0 t0Var2 = w0Var.f278024q;
            fE = t0Var2 != null ? t0Var2.e(this) : f0Var.f277789d;
        } else {
            t0 t0Var3 = w0Var.f278023p;
            float fC = t0Var3 != null ? t0Var3.c(this, 1.0f) : 1.2f;
            t0 t0Var4 = w0Var.f278024q;
            float fC2 = t0Var4 != null ? t0Var4.c(this, 1.0f) : 1.2f;
            fD = fC * f0Var.f277788c;
            fE = fC2 * f0Var.f277789d;
        }
        if (fD == 0.0f || fE == 0.0f) {
            return;
        }
        Q();
        b3 b3VarS = s(w0Var);
        this.f277800d = b3VarS;
        b3VarS.f277737a.f277944s = Float.valueOf(1.0f);
        boolean zF = F();
        Canvas canvas = this.f277797a;
        canvas.save();
        Boolean bool2 = w0Var.f278022o;
        if (bool2 != null && !bool2.booleanValue()) {
            z16 = false;
        }
        if (!z16) {
            canvas.translate(f0Var.f277786a, f0Var.f277787b);
            canvas.scale(f0Var.f277788c, f0Var.f277789d);
        }
        I(w0Var, false);
        canvas.restore();
        if (zF) {
            E(x1Var, f0Var);
        }
        P();
    }

    public final void N(float f16, float f17, float f18, float f19) {
        float fD = f18 + f16;
        float fE = f19 + f17;
        g0 g0Var = this.f277800d.f277737a.C;
        if (g0Var != null) {
            f16 += g0Var.f277811d.d(this);
            f17 += this.f277800d.f277737a.C.f277808a.e(this);
            fD -= this.f277800d.f277737a.C.f277809b.d(this);
            fE -= this.f277800d.f277737a.C.f277810c.e(this);
        }
        this.f277797a.clipRect(f16, f17, fD, fE);
    }

    public final void O(b3 b3Var, boolean z16, b2 b2Var) {
        int i16;
        r1 r1Var = b3Var.f277737a;
        float fFloatValue = (z16 ? r1Var.f277935g : r1Var.f277937i).floatValue();
        if (b2Var instanceof j0) {
            i16 = ((j0) b2Var).f277834d;
        } else if (!(b2Var instanceof k0)) {
            return;
        } else {
            i16 = b3Var.f277737a.f277945t.f277834d;
        }
        int i17 = i(i16, fFloatValue);
        if (z16) {
            b3Var.f277740d.setColor(i17);
        } else {
            b3Var.f277741e.setColor(i17);
        }
    }

    public final void P() {
        this.f277797a.restore();
        this.f277800d = (b3) this.f277801e.pop();
    }

    public final void Q() {
        this.f277797a.save();
        this.f277801e.push(this.f277800d);
        this.f277800d = new b3(this, this.f277800d);
    }

    public final String R(String str, boolean z16, boolean z17) {
        if (this.f277800d.f277744h) {
            return str.replaceAll("[\\n\\t]", " ");
        }
        String strReplaceAll = str.replaceAll("\\n", "").replaceAll("\\t", " ");
        if (z16) {
            strReplaceAll = strReplaceAll.replaceAll("^\\s+", "");
        }
        if (z17) {
            strReplaceAll = strReplaceAll.replaceAll("\\s+$", "");
        }
        return strReplaceAll.replaceAll("\\s{2,}", " ");
    }

    public final void S(x1 x1Var) {
        if (x1Var.f277729b == null || x1Var.f278033h == null) {
            return;
        }
        Matrix matrix = new Matrix();
        if (((Matrix) this.f277803g.peek()).invert(matrix)) {
            f0 f0Var = x1Var.f278033h;
            float f16 = f0Var.f277786a;
            float f17 = f0Var.f277787b;
            float f18 = f0Var.f277788c + f16;
            float f19 = f17 + f0Var.f277789d;
            float[] fArr = {f16, f17, f18, f17, f18, f19, f16, f19};
            matrix.preConcat(this.f277797a.getMatrix());
            matrix.mapPoints(fArr);
            float f26 = fArr[0];
            float f27 = fArr[1];
            RectF rectF = new RectF(f26, f27, f26, f27);
            for (int i16 = 2; i16 <= 6; i16 += 2) {
                float f28 = fArr[i16];
                if (f28 < rectF.left) {
                    rectF.left = f28;
                }
                if (f28 > rectF.right) {
                    rectF.right = f28;
                }
                float f29 = fArr[i16 + 1];
                if (f29 < rectF.top) {
                    rectF.top = f29;
                }
                if (f29 > rectF.bottom) {
                    rectF.bottom = f29;
                }
            }
            x1 x1Var2 = (x1) this.f277802f.peek();
            f0 f0Var2 = x1Var2.f278033h;
            if (f0Var2 == null) {
                float f36 = rectF.left;
                float f37 = rectF.top;
                x1Var2.f278033h = new f0(f36, f37, rectF.right - f36, rectF.bottom - f37);
                return;
            }
            float f38 = rectF.left;
            float f39 = rectF.top;
            float f46 = rectF.right - f38;
            float f47 = rectF.bottom - f39;
            if (f38 < f0Var2.f277786a) {
                f0Var2.f277786a = f38;
            }
            if (f39 < f0Var2.f277787b) {
                f0Var2.f277787b = f39;
            }
            float f48 = f38 + f46;
            float f49 = f0Var2.f277786a;
            if (f48 > f0Var2.f277788c + f49) {
                f0Var2.f277788c = f48 - f49;
            }
            float f56 = f39 + f47;
            float f57 = f0Var2.f277787b;
            if (f56 > f0Var2.f277789d + f57) {
                f0Var2.f277789d = f56 - f57;
            }
        }
    }

    public final void T(b3 b3Var, r1 r1Var) {
        r1 r1Var2;
        if (w(r1Var, 4096L)) {
            b3Var.f277737a.f277945t = r1Var.f277945t;
        }
        if (w(r1Var, 2048L)) {
            b3Var.f277737a.f277944s = r1Var.f277944s;
        }
        boolean zW = w(r1Var, 1L);
        j0 j0Var = j0.f277833f;
        if (zW) {
            b3Var.f277737a.f277933e = r1Var.f277933e;
            b2 b2Var = r1Var.f277933e;
            b3Var.f277738b = (b2Var == null || b2Var == j0Var) ? false : true;
        }
        if (w(r1Var, 4L)) {
            b3Var.f277737a.f277935g = r1Var.f277935g;
        }
        if (w(r1Var, 6149L)) {
            O(b3Var, true, b3Var.f277737a.f277933e);
        }
        if (w(r1Var, 2L)) {
            b3Var.f277737a.f277934f = r1Var.f277934f;
        }
        if (w(r1Var, 8L)) {
            b3Var.f277737a.f277936h = r1Var.f277936h;
            b2 b2Var2 = r1Var.f277936h;
            b3Var.f277739c = (b2Var2 == null || b2Var2 == j0Var) ? false : true;
        }
        if (w(r1Var, 16L)) {
            b3Var.f277737a.f277937i = r1Var.f277937i;
        }
        if (w(r1Var, 6168L)) {
            O(b3Var, false, b3Var.f277737a.f277936h);
        }
        if (w(r1Var, 34359738368L)) {
            b3Var.f277737a.S = r1Var.S;
        }
        if (w(r1Var, 32L)) {
            r1 r1Var3 = b3Var.f277737a;
            t0 t0Var = r1Var.f277938m;
            r1Var3.f277938m = t0Var;
            b3Var.f277741e.setStrokeWidth(t0Var.b(this));
        }
        if (w(r1Var, 64L)) {
            b3Var.f277737a.f277939n = r1Var.f277939n;
            int iOrdinal = r1Var.f277939n.ordinal();
            Paint paint = b3Var.f277741e;
            if (iOrdinal == 0) {
                paint.setStrokeCap(Paint.Cap.BUTT);
            } else if (iOrdinal == 1) {
                paint.setStrokeCap(Paint.Cap.ROUND);
            } else if (iOrdinal == 2) {
                paint.setStrokeCap(Paint.Cap.SQUARE);
            }
        }
        if (w(r1Var, 128L)) {
            b3Var.f277737a.f277940o = r1Var.f277940o;
            int iOrdinal2 = r1Var.f277940o.ordinal();
            Paint paint2 = b3Var.f277741e;
            if (iOrdinal2 == 0) {
                paint2.setStrokeJoin(Paint.Join.MITER);
            } else if (iOrdinal2 == 1) {
                paint2.setStrokeJoin(Paint.Join.ROUND);
            } else if (iOrdinal2 == 2) {
                paint2.setStrokeJoin(Paint.Join.BEVEL);
            }
        }
        if (w(r1Var, 256L)) {
            b3Var.f277737a.f277941p = r1Var.f277941p;
            b3Var.f277741e.setStrokeMiter(r1Var.f277941p.floatValue());
        }
        if (w(r1Var, 512L)) {
            b3Var.f277737a.f277942q = r1Var.f277942q;
        }
        if (w(r1Var, 1024L)) {
            b3Var.f277737a.f277943r = r1Var.f277943r;
        }
        Typeface typefaceH = null;
        if (w(r1Var, 1536L)) {
            t0[] t0VarArr = b3Var.f277737a.f277942q;
            Paint paint3 = b3Var.f277741e;
            if (t0VarArr == null) {
                paint3.setPathEffect(null);
            } else {
                int length = t0VarArr.length;
                int i16 = length % 2 == 0 ? length : length * 2;
                float[] fArr = new float[i16];
                int i17 = 0;
                float f16 = 0.0f;
                while (true) {
                    r1Var2 = b3Var.f277737a;
                    if (i17 >= i16) {
                        break;
                    }
                    float fB = r1Var2.f277942q[i17 % length].b(this);
                    fArr[i17] = fB;
                    f16 += fB;
                    i17++;
                }
                if (f16 == 0.0f) {
                    paint3.setPathEffect(null);
                } else {
                    float fB2 = r1Var2.f277943r.b(this);
                    if (fB2 < 0.0f) {
                        fB2 = (fB2 % f16) + f16;
                    }
                    paint3.setPathEffect(new DashPathEffect(fArr, fB2));
                }
            }
        }
        if (w(r1Var, 16384L)) {
            float textSize = this.f277800d.f277740d.getTextSize();
            b3Var.f277737a.f277947v = r1Var.f277947v;
            b3Var.f277740d.setTextSize(r1Var.f277947v.c(this, textSize));
            b3Var.f277741e.setTextSize(r1Var.f277947v.c(this, textSize));
        }
        if (w(r1Var, 8192L)) {
            b3Var.f277737a.f277946u = r1Var.f277946u;
        }
        if (w(r1Var, 32768L)) {
            if (r1Var.f277948w.intValue() == -1 && b3Var.f277737a.f277948w.intValue() > 100) {
                r1 r1Var4 = b3Var.f277737a;
                r1Var4.f277948w = Integer.valueOf(r1Var4.f277948w.intValue() - 100);
            } else if (r1Var.f277948w.intValue() != 1 || b3Var.f277737a.f277948w.intValue() >= 900) {
                b3Var.f277737a.f277948w = r1Var.f277948w;
            } else {
                r1 r1Var5 = b3Var.f277737a;
                r1Var5.f277948w = Integer.valueOf(r1Var5.f277948w.intValue() + 100);
            }
        }
        if (w(r1Var, 65536L)) {
            b3Var.f277737a.f277949x = r1Var.f277949x;
        }
        if (w(r1Var, 106496L)) {
            r1 r1Var6 = b3Var.f277737a;
            List list = r1Var6.f277946u;
            if (list != null && this.f277799c != null) {
                Iterator it = list.iterator();
                while (it.hasNext() && (typefaceH = h((String) it.next(), r1Var6.f277948w, r1Var6.f277949x)) == null) {
                }
            }
            if (typefaceH == null) {
                typefaceH = h("serif", r1Var6.f277948w, r1Var6.f277949x);
            }
            b3Var.f277740d.setTypeface(typefaceH);
            b3Var.f277741e.setTypeface(typefaceH);
        }
        if (w(r1Var, 131072L)) {
            b3Var.f277737a.f277950y = r1Var.f277950y;
            Paint paint4 = b3Var.f277740d;
            o1 o1Var = r1Var.f277950y;
            o1 o1Var2 = o1.LineThrough;
            paint4.setStrikeThruText(o1Var == o1Var2);
            o1 o1Var3 = r1Var.f277950y;
            o1 o1Var4 = o1.Underline;
            paint4.setUnderlineText(o1Var3 == o1Var4);
            Paint paint5 = b3Var.f277741e;
            paint5.setStrikeThruText(r1Var.f277950y == o1Var2);
            paint5.setUnderlineText(r1Var.f277950y == o1Var4);
        }
        if (w(r1Var, 68719476736L)) {
            b3Var.f277737a.f277951z = r1Var.f277951z;
        }
        if (w(r1Var, 262144L)) {
            b3Var.f277737a.A = r1Var.A;
        }
        if (w(r1Var, 524288L)) {
            b3Var.f277737a.B = r1Var.B;
        }
        if (w(r1Var, 2097152L)) {
            b3Var.f277737a.D = r1Var.D;
        }
        if (w(r1Var, 4194304L)) {
            b3Var.f277737a.E = r1Var.E;
        }
        if (w(r1Var, 8388608L)) {
            b3Var.f277737a.F = r1Var.F;
        }
        if (w(r1Var, 16777216L)) {
            b3Var.f277737a.G = r1Var.G;
        }
        if (w(r1Var, 33554432L)) {
            b3Var.f277737a.H = r1Var.H;
        }
        if (w(r1Var, 1048576L)) {
            b3Var.f277737a.C = r1Var.C;
        }
        if (w(r1Var, 268435456L)) {
            b3Var.f277737a.K = r1Var.K;
        }
        if (w(r1Var, 536870912L)) {
            b3Var.f277737a.L = r1Var.L;
        }
        if (w(r1Var, 1073741824L)) {
            b3Var.f277737a.M = r1Var.M;
        }
        if (w(r1Var, 67108864L)) {
            b3Var.f277737a.I = r1Var.I;
        }
        if (w(r1Var, 134217728L)) {
            b3Var.f277737a.f277931J = r1Var.f277931J;
        }
        if (w(r1Var, 8589934592L)) {
            b3Var.f277737a.Q = r1Var.Q;
        }
        if (w(r1Var, 17179869184L)) {
            b3Var.f277737a.R = r1Var.R;
        }
        if (w(r1Var, 137438953472L)) {
            b3Var.f277737a.T = r1Var.T;
        }
    }

    public final void U(b3 b3Var, y1 y1Var) {
        boolean z16 = y1Var.f277729b == null;
        r1 r1Var = b3Var.f277737a;
        Boolean bool = Boolean.TRUE;
        r1Var.G = bool;
        if (!z16) {
            bool = Boolean.FALSE;
        }
        r1Var.B = bool;
        r1Var.C = null;
        r1Var.K = null;
        r1Var.f277944s = Float.valueOf(1.0f);
        r1Var.I = j0.f277832e;
        r1Var.f277931J = Float.valueOf(1.0f);
        r1Var.M = null;
        r1Var.N = null;
        r1Var.P = Float.valueOf(1.0f);
        r1Var.Q = null;
        r1Var.R = Float.valueOf(1.0f);
        r1Var.S = q1.None;
        r1 r1Var2 = y1Var.f278043e;
        if (r1Var2 != null) {
            T(b3Var, r1Var2);
        }
        List list = this.f277799c.f277981c.f277976a;
        if (true ^ (list == null || ((ArrayList) list).isEmpty())) {
            Iterator it = ((ArrayList) this.f277799c.f277981c.f277976a).iterator();
            while (it.hasNext()) {
                r rVar = (r) it.next();
                if (x.g(null, rVar.f277928a, y1Var)) {
                    T(b3Var, rVar.f277929b);
                }
            }
        }
        r1 r1Var3 = y1Var.f278044f;
        if (r1Var3 != null) {
            T(b3Var, r1Var3);
        }
    }

    public final void V() {
        int i16;
        r1 r1Var = this.f277800d.f277737a;
        b2 b2Var = r1Var.Q;
        if (b2Var instanceof j0) {
            i16 = ((j0) b2Var).f277834d;
        } else if (!(b2Var instanceof k0)) {
            return;
        } else {
            i16 = r1Var.f277945t.f277834d;
        }
        Float f16 = r1Var.R;
        if (f16 != null) {
            i16 = i(i16, f16.floatValue());
        }
        this.f277797a.drawColor(i16);
    }

    public final boolean W() {
        Boolean bool = this.f277800d.f277737a.H;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final Path b(x1 x1Var, f0 f0Var) {
        Path pathC;
        a2 a2VarH = x1Var.f277728a.h(this.f277800d.f277737a.K);
        if (a2VarH == null) {
            String.format("ClipPath reference '%s' not found", this.f277800d.f277737a.K);
            return null;
        }
        i0 i0Var = (i0) a2VarH;
        this.f277801e.push(this.f277800d);
        this.f277800d = s(i0Var);
        Boolean bool = i0Var.f277821o;
        boolean z16 = bool == null || bool.booleanValue();
        Matrix matrix = new Matrix();
        if (!z16) {
            matrix.preTranslate(f0Var.f277786a, f0Var.f277787b);
            matrix.preScale(f0Var.f277788c, f0Var.f277789d);
        }
        Matrix matrix2 = i0Var.f277917n;
        if (matrix2 != null) {
            matrix.preConcat(matrix2);
        }
        Path path = new Path();
        for (a2 a2Var : i0Var.f277989i) {
            if ((a2Var instanceof x1) && (pathC = C((x1) a2Var, true)) != null) {
                path.op(pathC, Path.Op.UNION);
            }
        }
        if (this.f277800d.f277737a.K != null) {
            if (i0Var.f278033h == null) {
                i0Var.f278033h = c(path);
            }
            Path pathB = b(i0Var, i0Var.f278033h);
            if (pathB != null) {
                path.op(pathB, Path.Op.INTERSECT);
            }
        }
        path.transform(matrix);
        this.f277800d = (b3) this.f277801e.pop();
        return path;
    }

    public final f0 c(Path path) {
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        return new f0(rectF.left, rectF.top, rectF.width(), rectF.height());
    }

    public final float d(l2 l2Var) {
        e3 e3Var = new e3(this, null);
        n(l2Var, e3Var);
        return e3Var.f277784a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x0060, code lost:
    
        if (r6 != 9) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x007d A[PHI: r5
  0x007d: PHI (r5v2 float) = (r5v1 float), (r5v3 float) binds: [B:71:0x0070, B:75:0x007c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Matrix e(j7.f0 r10, j7.f0 r11, j7.c0 r12) {
        /*
            r9 = this;
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            if (r12 == 0) goto L8a
            j7.a0 r1 = r12.f277750a
            if (r1 != 0) goto Ld
            goto L8a
        Ld:
            float r2 = r10.f277788c
            float r3 = r11.f277788c
            float r2 = r2 / r3
            float r3 = r10.f277789d
            float r4 = r11.f277789d
            float r3 = r3 / r4
            float r4 = r11.f277786a
            float r4 = -r4
            float r5 = r11.f277787b
            float r5 = -r5
            j7.c0 r6 = j7.c0.f277748c
            boolean r6 = r12.equals(r6)
            if (r6 == 0) goto L33
            float r11 = r10.f277786a
            float r10 = r10.f277787b
            r0.preTranslate(r11, r10)
            r0.preScale(r2, r3)
            r0.preTranslate(r4, r5)
            return r0
        L33:
            j7.b0 r6 = j7.b0.slice
            j7.b0 r12 = r12.f277751b
            if (r12 != r6) goto L3e
            float r12 = java.lang.Math.max(r2, r3)
            goto L42
        L3e:
            float r12 = java.lang.Math.min(r2, r3)
        L42:
            float r2 = r10.f277788c
            float r2 = r2 / r12
            float r3 = r10.f277789d
            float r3 = r3 / r12
            int r6 = r1.ordinal()
            r7 = 2
            r8 = 1073741824(0x40000000, float:2.0)
            if (r6 == r7) goto L67
            r7 = 3
            if (r6 == r7) goto L63
            r7 = 5
            if (r6 == r7) goto L67
            r7 = 6
            if (r6 == r7) goto L63
            r7 = 8
            if (r6 == r7) goto L67
            r7 = 9
            if (r6 == r7) goto L63
            goto L6c
        L63:
            float r6 = r11.f277788c
            float r6 = r6 - r2
            goto L6b
        L67:
            float r6 = r11.f277788c
            float r6 = r6 - r2
            float r6 = r6 / r8
        L6b:
            float r4 = r4 - r6
        L6c:
            int r1 = r1.ordinal()
            switch(r1) {
                case 4: goto L78;
                case 5: goto L78;
                case 6: goto L78;
                case 7: goto L74;
                case 8: goto L74;
                case 9: goto L74;
                default: goto L73;
            }
        L73:
            goto L7d
        L74:
            float r11 = r11.f277789d
            float r11 = r11 - r3
            goto L7c
        L78:
            float r11 = r11.f277789d
            float r11 = r11 - r3
            float r11 = r11 / r8
        L7c:
            float r5 = r5 - r11
        L7d:
            float r11 = r10.f277786a
            float r10 = r10.f277787b
            r0.preTranslate(r11, r10)
            r0.preScale(r12, r12)
            r0.preTranslate(r4, r5)
        L8a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.f3.e(j7.f0, j7.f0, j7.c0):android.graphics.Matrix");
    }

    public final void f(x1 x1Var, f0 f0Var) {
        Path pathB;
        if (this.f277800d.f277737a.K == null || (pathB = b(x1Var, f0Var)) == null) {
            return;
        }
        this.f277797a.clipPath(pathB);
    }

    public final void g(x1 x1Var) {
        b2 b2Var = this.f277800d.f277737a.f277933e;
        if (b2Var instanceof y0) {
            j(true, x1Var.f278033h, (y0) b2Var);
        }
        b2 b2Var2 = this.f277800d.f277737a.f277936h;
        if (b2Var2 instanceof y0) {
            j(false, x1Var.f278033h, (y0) b2Var2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Typeface h(java.lang.String r6, java.lang.Integer r7, j7.j1 r8) {
        /*
            r5 = this;
            j7.j1 r0 = j7.j1.Italic
            r1 = 1
            r2 = 0
            if (r8 != r0) goto L8
            r8 = r1
            goto L9
        L8:
            r8 = r2
        L9:
            int r7 = r7.intValue()
            r0 = 500(0x1f4, float:7.0E-43)
            r3 = 3
            r4 = 2
            if (r7 <= r0) goto L19
            if (r8 == 0) goto L17
            r7 = r3
            goto L1e
        L17:
            r7 = r1
            goto L1e
        L19:
            if (r8 == 0) goto L1d
            r7 = r4
            goto L1e
        L1d:
            r7 = r2
        L1e:
            r6.getClass()
            int r8 = r6.hashCode()
            r0 = -1
            switch(r8) {
                case -1536685117: goto L55;
                case -1431958525: goto L4c;
                case -1081737434: goto L41;
                case 109326717: goto L36;
                case 1126973893: goto L2b;
                default: goto L29;
            }
        L29:
            r1 = r0
            goto L5f
        L2b:
            java.lang.String r8 = "cursive"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L34
            goto L29
        L34:
            r1 = 4
            goto L5f
        L36:
            java.lang.String r8 = "serif"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L3f
            goto L29
        L3f:
            r1 = r3
            goto L5f
        L41:
            java.lang.String r8 = "fantasy"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L4a
            goto L29
        L4a:
            r1 = r4
            goto L5f
        L4c:
            java.lang.String r8 = "monospace"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L5f
            goto L29
        L55:
            java.lang.String r8 = "sans-serif"
            boolean r6 = r6.equals(r8)
            if (r6 != 0) goto L5e
            goto L29
        L5e:
            r1 = r2
        L5f:
            switch(r1) {
                case 0: goto L80;
                case 1: goto L79;
                case 2: goto L72;
                case 3: goto L6b;
                case 4: goto L64;
                default: goto L62;
            }
        L62:
            r6 = 0
            goto L86
        L64:
            android.graphics.Typeface r6 = android.graphics.Typeface.SANS_SERIF
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            goto L86
        L6b:
            android.graphics.Typeface r6 = android.graphics.Typeface.SERIF
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            goto L86
        L72:
            android.graphics.Typeface r6 = android.graphics.Typeface.SANS_SERIF
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            goto L86
        L79:
            android.graphics.Typeface r6 = android.graphics.Typeface.MONOSPACE
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
            goto L86
        L80:
            android.graphics.Typeface r6 = android.graphics.Typeface.SANS_SERIF
            android.graphics.Typeface r6 = android.graphics.Typeface.create(r6, r7)
        L86:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.f3.h(java.lang.String, java.lang.Integer, j7.j1):android.graphics.Typeface");
    }

    public final void j(boolean z16, f0 f0Var, y0 y0Var) {
        float fC;
        float f16;
        float fC2;
        float fC3;
        float fC4;
        float fC5;
        float fC6;
        float f17;
        float f18;
        float f19;
        float f26;
        a2 a2VarH = this.f277799c.h(y0Var.f278039d);
        if (a2VarH == null) {
            Object[] objArr = new Object[2];
            objArr[0] = z16 ? "Fill" : "Stroke";
            objArr[1] = y0Var.f278039d;
            String.format("%s reference '%s' not found", objArr);
            b2 b2Var = y0Var.f278040e;
            if (b2Var != null) {
                O(this.f277800d, z16, b2Var);
                return;
            } else if (z16) {
                this.f277800d.f277738b = false;
                return;
            } else {
                this.f277800d.f277739c = false;
                return;
            }
        }
        boolean z17 = a2VarH instanceof z1;
        j0 j0Var = j0.f277832e;
        o0 o0Var = o0.repeat;
        o0 o0Var2 = o0.reflect;
        if (z17) {
            z1 z1Var = (z1) a2VarH;
            String str = z1Var.f277876l;
            if (str != null) {
                p(z1Var, str);
            }
            Boolean bool = z1Var.f277873i;
            boolean z18 = bool != null && bool.booleanValue();
            b3 b3Var = this.f277800d;
            Paint paint = z16 ? b3Var.f277740d : b3Var.f277741e;
            if (z18) {
                f0 f0Var2 = b3Var.f277743g;
                if (f0Var2 == null) {
                    f0Var2 = b3Var.f277742f;
                }
                t0 t0Var = z1Var.f278052m;
                fC3 = t0Var != null ? t0Var.d(this) : 0.0f;
                t0 t0Var2 = z1Var.f278053n;
                fC4 = t0Var2 != null ? t0Var2.e(this) : 0.0f;
                t0 t0Var3 = z1Var.f278054o;
                fC5 = t0Var3 != null ? t0Var3.d(this) : f0Var2.f277788c;
                t0 t0Var4 = z1Var.f278055p;
                if (t0Var4 != null) {
                    fC6 = t0Var4.e(this);
                    f17 = fC5;
                    f18 = fC4;
                    f26 = fC6;
                    f19 = fC3;
                }
                f17 = fC5;
                f18 = fC4;
                f19 = fC3;
                f26 = 0.0f;
            } else {
                t0 t0Var5 = z1Var.f278052m;
                fC3 = t0Var5 != null ? t0Var5.c(this, 1.0f) : 0.0f;
                t0 t0Var6 = z1Var.f278053n;
                fC4 = t0Var6 != null ? t0Var6.c(this, 1.0f) : 0.0f;
                t0 t0Var7 = z1Var.f278054o;
                fC5 = t0Var7 != null ? t0Var7.c(this, 1.0f) : 1.0f;
                t0 t0Var8 = z1Var.f278055p;
                if (t0Var8 != null) {
                    fC6 = t0Var8.c(this, 1.0f);
                    f17 = fC5;
                    f18 = fC4;
                    f26 = fC6;
                    f19 = fC3;
                }
                f17 = fC5;
                f18 = fC4;
                f19 = fC3;
                f26 = 0.0f;
            }
            Q();
            this.f277800d = s(z1Var);
            Matrix matrix = new Matrix();
            if (!z18) {
                matrix.preTranslate(f0Var.f277786a, f0Var.f277787b);
                matrix.preScale(f0Var.f277788c, f0Var.f277789d);
            }
            Matrix matrix2 = z1Var.f277874j;
            if (matrix2 != null) {
                matrix.preConcat(matrix2);
            }
            int size = z1Var.f277872h.size();
            if (size == 0) {
                P();
                if (z16) {
                    this.f277800d.f277738b = false;
                    return;
                } else {
                    this.f277800d.f277739c = false;
                    return;
                }
            }
            int[] iArr = new int[size];
            float[] fArr = new float[size];
            Iterator it = z1Var.f277872h.iterator();
            int i16 = 0;
            float f27 = -1.0f;
            while (it.hasNext()) {
                h1 h1Var = (h1) ((a2) it.next());
                Float f28 = h1Var.f277818h;
                float fFloatValue = f28 != null ? f28.floatValue() : 0.0f;
                if (i16 == 0 || fFloatValue >= f27) {
                    fArr[i16] = fFloatValue;
                    f27 = fFloatValue;
                } else {
                    fArr[i16] = f27;
                }
                Q();
                U(this.f277800d, h1Var);
                r1 r1Var = this.f277800d.f277737a;
                j0 j0Var2 = (j0) r1Var.I;
                if (j0Var2 == null) {
                    j0Var2 = j0Var;
                }
                iArr[i16] = i(j0Var2.f277834d, r1Var.f277931J.floatValue());
                i16++;
                P();
            }
            if ((f19 == f17 && f18 == f26) || size == 1) {
                P();
                paint.setColor(iArr[size - 1]);
                return;
            }
            Shader.TileMode tileMode = Shader.TileMode.CLAMP;
            o0 o0Var3 = z1Var.f277875k;
            if (o0Var3 != null) {
                if (o0Var3 == o0Var2) {
                    tileMode = Shader.TileMode.MIRROR;
                } else if (o0Var3 == o0Var) {
                    tileMode = Shader.TileMode.REPEAT;
                }
            }
            P();
            LinearGradient linearGradient = new LinearGradient(f19, f18, f17, f26, iArr, fArr, tileMode);
            linearGradient.setLocalMatrix(matrix);
            paint.setShader(linearGradient);
            int iFloatValue = (int) (this.f277800d.f277737a.f277935g.floatValue() * 256.0f);
            paint.setAlpha(iFloatValue < 0 ? 0 : iFloatValue > 255 ? 255 : iFloatValue);
            return;
        }
        if (!(a2VarH instanceof d2)) {
            if (a2VarH instanceof g1) {
                g1 g1Var = (g1) a2VarH;
                if (z16) {
                    if (w(g1Var.f278043e, 2147483648L)) {
                        b3 b3Var2 = this.f277800d;
                        r1 r1Var2 = b3Var2.f277737a;
                        b2 b2Var2 = g1Var.f278043e.N;
                        r1Var2.f277933e = b2Var2;
                        b3Var2.f277738b = b2Var2 != null;
                    }
                    if (w(g1Var.f278043e, 4294967296L)) {
                        this.f277800d.f277737a.f277935g = g1Var.f278043e.P;
                    }
                    if (w(g1Var.f278043e, 6442450944L)) {
                        b3 b3Var3 = this.f277800d;
                        O(b3Var3, z16, b3Var3.f277737a.f277933e);
                        return;
                    }
                    return;
                }
                if (w(g1Var.f278043e, 2147483648L)) {
                    b3 b3Var4 = this.f277800d;
                    r1 r1Var3 = b3Var4.f277737a;
                    b2 b2Var3 = g1Var.f278043e.N;
                    r1Var3.f277936h = b2Var3;
                    b3Var4.f277739c = b2Var3 != null;
                }
                if (w(g1Var.f278043e, 4294967296L)) {
                    this.f277800d.f277737a.f277937i = g1Var.f278043e.P;
                }
                if (w(g1Var.f278043e, 6442450944L)) {
                    b3 b3Var5 = this.f277800d;
                    O(b3Var5, z16, b3Var5.f277737a.f277936h);
                    return;
                }
                return;
            }
            return;
        }
        d2 d2Var = (d2) a2VarH;
        String str2 = d2Var.f277876l;
        if (str2 != null) {
            p(d2Var, str2);
        }
        Boolean bool2 = d2Var.f277873i;
        boolean z19 = bool2 != null && bool2.booleanValue();
        b3 b3Var6 = this.f277800d;
        Paint paint2 = z16 ? b3Var6.f277740d : b3Var6.f277741e;
        if (z19) {
            t0 t0Var9 = new t0(50.0f, q2.percent);
            t0 t0Var10 = d2Var.f277776m;
            float fD = t0Var10 != null ? t0Var10.d(this) : t0Var9.d(this);
            t0 t0Var11 = d2Var.f277777n;
            fC = t0Var11 != null ? t0Var11.e(this) : t0Var9.e(this);
            t0 t0Var12 = d2Var.f277778o;
            fC2 = t0Var12 != null ? t0Var12.b(this) : t0Var9.b(this);
            f16 = fD;
        } else {
            t0 t0Var13 = d2Var.f277776m;
            float fC7 = t0Var13 != null ? t0Var13.c(this, 1.0f) : 0.5f;
            t0 t0Var14 = d2Var.f277777n;
            fC = t0Var14 != null ? t0Var14.c(this, 1.0f) : 0.5f;
            t0 t0Var15 = d2Var.f277778o;
            f16 = fC7;
            fC2 = t0Var15 != null ? t0Var15.c(this, 1.0f) : 0.5f;
        }
        float f29 = fC;
        Q();
        this.f277800d = s(d2Var);
        Matrix matrix3 = new Matrix();
        if (!z19) {
            matrix3.preTranslate(f0Var.f277786a, f0Var.f277787b);
            matrix3.preScale(f0Var.f277788c, f0Var.f277789d);
        }
        Matrix matrix4 = d2Var.f277874j;
        if (matrix4 != null) {
            matrix3.preConcat(matrix4);
        }
        int size2 = d2Var.f277872h.size();
        if (size2 == 0) {
            P();
            if (z16) {
                this.f277800d.f277738b = false;
                return;
            } else {
                this.f277800d.f277739c = false;
                return;
            }
        }
        int[] iArr2 = new int[size2];
        float[] fArr2 = new float[size2];
        Iterator it5 = d2Var.f277872h.iterator();
        int i17 = 0;
        float f36 = -1.0f;
        while (it5.hasNext()) {
            h1 h1Var2 = (h1) ((a2) it5.next());
            Float f37 = h1Var2.f277818h;
            float fFloatValue2 = f37 != null ? f37.floatValue() : 0.0f;
            if (i17 == 0 || fFloatValue2 >= f36) {
                fArr2[i17] = fFloatValue2;
                f36 = fFloatValue2;
            } else {
                fArr2[i17] = f36;
            }
            Q();
            U(this.f277800d, h1Var2);
            r1 r1Var4 = this.f277800d.f277737a;
            j0 j0Var3 = (j0) r1Var4.I;
            if (j0Var3 == null) {
                j0Var3 = j0Var;
            }
            iArr2[i17] = i(j0Var3.f277834d, r1Var4.f277931J.floatValue());
            i17++;
            P();
        }
        if (fC2 == 0.0f || size2 == 1) {
            P();
            paint2.setColor(iArr2[size2 - 1]);
            return;
        }
        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
        o0 o0Var4 = d2Var.f277875k;
        if (o0Var4 != null) {
            if (o0Var4 == o0Var2) {
                tileMode2 = Shader.TileMode.MIRROR;
            } else if (o0Var4 == o0Var) {
                tileMode2 = Shader.TileMode.REPEAT;
            }
        }
        P();
        RadialGradient radialGradient = new RadialGradient(f16, f29, fC2, iArr2, fArr2, tileMode2);
        radialGradient.setLocalMatrix(matrix3);
        paint2.setShader(radialGradient);
        int iFloatValue2 = (int) (this.f277800d.f277737a.f277935g.floatValue() * 256.0f);
        if (iFloatValue2 < 0) {
            iFloatValue2 = 0;
        } else if (iFloatValue2 > 255) {
            iFloatValue2 = 255;
        }
        paint2.setAlpha(iFloatValue2);
    }

    public final boolean k() {
        Boolean bool = this.f277800d.f277737a.G;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:202:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void l(j7.x1 r21, android.graphics.Path r22) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j7.f3.l(j7.x1, android.graphics.Path):void");
    }

    public final void m(Path path) {
        b3 b3Var = this.f277800d;
        q1 q1Var = b3Var.f277737a.S;
        q1 q1Var2 = q1.NonScalingStroke;
        Canvas canvas = this.f277797a;
        if (q1Var != q1Var2) {
            canvas.drawPath(path, b3Var.f277741e);
            return;
        }
        Matrix matrix = canvas.getMatrix();
        Path path2 = new Path();
        path.transform(matrix, path2);
        canvas.setMatrix(new Matrix());
        Shader shader = this.f277800d.f277741e.getShader();
        Matrix matrix2 = new Matrix();
        if (shader != null) {
            shader.getLocalMatrix(matrix2);
            Matrix matrix3 = new Matrix(matrix2);
            matrix3.postConcat(matrix);
            shader.setLocalMatrix(matrix3);
        }
        canvas.drawPath(path2, this.f277800d.f277741e);
        canvas.setMatrix(matrix);
        if (shader != null) {
            shader.setLocalMatrix(matrix2);
        }
    }

    public final void n(l2 l2Var, d3 d3Var) {
        float fD;
        float fE;
        float fD2;
        n1 n1VarU;
        if (k()) {
            Iterator it = l2Var.f277989i.iterator();
            boolean z16 = true;
            while (it.hasNext()) {
                a2 a2Var = (a2) it.next();
                if (a2Var instanceof p2) {
                    d3Var.b(R(((p2) a2Var).f277912c, z16, !it.hasNext()));
                } else if (d3Var.a((l2) a2Var)) {
                    boolean z17 = a2Var instanceof m2;
                    n1 n1Var = n1.Middle;
                    n1 n1Var2 = n1.Start;
                    float fE2 = 0.0f;
                    if (z17) {
                        Q();
                        m2 m2Var = (m2) a2Var;
                        U(this.f277800d, m2Var);
                        if (k() && W()) {
                            a2 a2VarH = m2Var.f277728a.h(m2Var.f277867n);
                            if (a2VarH == null) {
                                String.format("TextPath reference '%s' not found", m2Var.f277867n);
                            } else {
                                z0 z0Var = (z0) a2VarH;
                                Path path = new x2(z0Var.f278051o).f278034a;
                                Matrix matrix = z0Var.f277908n;
                                if (matrix != null) {
                                    path.transform(matrix);
                                }
                                PathMeasure pathMeasure = new PathMeasure(path, false);
                                t0 t0Var = m2Var.f277868o;
                                float fC = t0Var != null ? t0Var.c(this, pathMeasure.getLength()) : 0.0f;
                                n1 n1VarU2 = u();
                                if (n1VarU2 != n1Var2) {
                                    float fD3 = d(m2Var);
                                    if (n1VarU2 == n1Var) {
                                        fD3 /= 2.0f;
                                    }
                                    fC -= fD3;
                                }
                                g((x1) m2Var.f277869p);
                                boolean zF = F();
                                n(m2Var, new y2(this, path, fC, 0.0f));
                                if (zF) {
                                    E(m2Var, m2Var.f278033h);
                                }
                            }
                        }
                        P();
                    } else if (a2Var instanceof i2) {
                        Q();
                        i2 i2Var = (i2) a2Var;
                        U(this.f277800d, i2Var);
                        if (k()) {
                            List list = i2Var.f277881n;
                            boolean z18 = list != null && ((ArrayList) list).size() > 0;
                            boolean z19 = d3Var instanceof z2;
                            if (z19) {
                                fD = !z18 ? ((z2) d3Var).f278056a : ((t0) ((ArrayList) i2Var.f277881n).get(0)).d(this);
                                List list2 = i2Var.f277882o;
                                fE = (list2 == null || ((ArrayList) list2).size() == 0) ? ((z2) d3Var).f278057b : ((t0) ((ArrayList) i2Var.f277882o).get(0)).e(this);
                                List list3 = i2Var.f277883p;
                                fD2 = (list3 == null || ((ArrayList) list3).size() == 0) ? 0.0f : ((t0) ((ArrayList) i2Var.f277883p).get(0)).d(this);
                                List list4 = i2Var.f277884q;
                                if (list4 != null && ((ArrayList) list4).size() != 0) {
                                    fE2 = ((t0) ((ArrayList) i2Var.f277884q).get(0)).e(this);
                                }
                            } else {
                                fD = 0.0f;
                                fE = 0.0f;
                                fD2 = 0.0f;
                            }
                            if (z18 && (n1VarU = u()) != n1Var2) {
                                float fD4 = d(i2Var);
                                if (n1VarU == n1Var) {
                                    fD4 /= 2.0f;
                                }
                                fD -= fD4;
                            }
                            g((x1) i2Var.f277825r);
                            if (z19) {
                                z2 z2Var = (z2) d3Var;
                                z2Var.f278056a = fD + fD2;
                                z2Var.f278057b = fE + fE2;
                            }
                            boolean zF2 = F();
                            n(i2Var, d3Var);
                            if (zF2) {
                                E(i2Var, i2Var.f278033h);
                            }
                        }
                        P();
                    } else if (a2Var instanceof h2) {
                        Q();
                        h2 h2Var = (h2) a2Var;
                        U(this.f277800d, h2Var);
                        if (k()) {
                            g((x1) h2Var.f277820o);
                            a2 a2VarH2 = a2Var.f277728a.h(h2Var.f277819n);
                            if (a2VarH2 == null || !(a2VarH2 instanceof l2)) {
                                String.format("Tref reference '%s' not found", h2Var.f277819n);
                            } else {
                                StringBuilder sb6 = new StringBuilder();
                                o((l2) a2VarH2, sb6);
                                if (sb6.length() > 0) {
                                    d3Var.b(sb6.toString());
                                }
                            }
                        }
                        P();
                    }
                }
                z16 = false;
            }
        }
    }

    public final void o(l2 l2Var, StringBuilder sb6) {
        Iterator it = l2Var.f277989i.iterator();
        boolean z16 = true;
        while (it.hasNext()) {
            a2 a2Var = (a2) it.next();
            if (a2Var instanceof l2) {
                o((l2) a2Var, sb6);
            } else if (a2Var instanceof p2) {
                sb6.append(R(((p2) a2Var).f277912c, z16, !it.hasNext()));
            }
            z16 = false;
        }
    }

    public final void p(n0 n0Var, String str) {
        a2 a2VarH = n0Var.f277728a.h(str);
        if (a2VarH == null) {
            String.format("Gradient reference '%s' not found", str);
            return;
        }
        if (!(a2VarH instanceof n0)) {
            String.format("Gradient href attributes must point to other gradient elements", new Object[0]);
            return;
        }
        if (a2VarH == n0Var) {
            String.format("Circular reference in gradient href attribute '%s'", str);
            return;
        }
        n0 n0Var2 = (n0) a2VarH;
        if (n0Var.f277873i == null) {
            n0Var.f277873i = n0Var2.f277873i;
        }
        if (n0Var.f277874j == null) {
            n0Var.f277874j = n0Var2.f277874j;
        }
        if (n0Var.f277875k == null) {
            n0Var.f277875k = n0Var2.f277875k;
        }
        if (n0Var.f277872h.isEmpty()) {
            n0Var.f277872h = n0Var2.f277872h;
        }
        try {
            if (n0Var instanceof z1) {
                z1 z1Var = (z1) n0Var;
                z1 z1Var2 = (z1) a2VarH;
                if (z1Var.f278052m == null) {
                    z1Var.f278052m = z1Var2.f278052m;
                }
                if (z1Var.f278053n == null) {
                    z1Var.f278053n = z1Var2.f278053n;
                }
                if (z1Var.f278054o == null) {
                    z1Var.f278054o = z1Var2.f278054o;
                }
                if (z1Var.f278055p == null) {
                    z1Var.f278055p = z1Var2.f278055p;
                }
            } else {
                q((d2) n0Var, (d2) a2VarH);
            }
        } catch (ClassCastException unused) {
        }
        String str2 = n0Var2.f277876l;
        if (str2 != null) {
            p(n0Var, str2);
        }
    }

    public final void q(d2 d2Var, d2 d2Var2) {
        if (d2Var.f277776m == null) {
            d2Var.f277776m = d2Var2.f277776m;
        }
        if (d2Var.f277777n == null) {
            d2Var.f277777n = d2Var2.f277777n;
        }
        if (d2Var.f277778o == null) {
            d2Var.f277778o = d2Var2.f277778o;
        }
        if (d2Var.f277779p == null) {
            d2Var.f277779p = d2Var2.f277779p;
        }
        if (d2Var.f277780q == null) {
            d2Var.f277780q = d2Var2.f277780q;
        }
    }

    public final void r(c1 c1Var, String str) {
        a2 a2VarH = c1Var.f277728a.h(str);
        if (a2VarH == null) {
            String.format("Pattern reference '%s' not found", str);
            return;
        }
        if (!(a2VarH instanceof c1)) {
            String.format("Pattern href attributes must point to other pattern elements", new Object[0]);
            return;
        }
        if (a2VarH == c1Var) {
            String.format("Circular reference in pattern href attribute '%s'", str);
            return;
        }
        c1 c1Var2 = (c1) a2VarH;
        if (c1Var.f277752p == null) {
            c1Var.f277752p = c1Var2.f277752p;
        }
        if (c1Var.f277753q == null) {
            c1Var.f277753q = c1Var2.f277753q;
        }
        if (c1Var.f277754r == null) {
            c1Var.f277754r = c1Var2.f277754r;
        }
        if (c1Var.f277755s == null) {
            c1Var.f277755s = c1Var2.f277755s;
        }
        if (c1Var.f277756t == null) {
            c1Var.f277756t = c1Var2.f277756t;
        }
        if (c1Var.f277757u == null) {
            c1Var.f277757u = c1Var2.f277757u;
        }
        if (c1Var.f277758v == null) {
            c1Var.f277758v = c1Var2.f277758v;
        }
        if (c1Var.f277989i.isEmpty()) {
            c1Var.f277989i = c1Var2.f277989i;
        }
        if (c1Var.f277783o == null) {
            c1Var.f277783o = c1Var2.f277783o;
        }
        if (c1Var.f277760n == null) {
            c1Var.f277760n = c1Var2.f277760n;
        }
        String str2 = c1Var2.f277759w;
        if (str2 != null) {
            r(c1Var, str2);
        }
    }

    public final b3 s(a2 a2Var) {
        b3 b3Var = new b3(this);
        T(b3Var, r1.a());
        t(a2Var, b3Var);
        return b3Var;
    }

    public final b3 t(a2 a2Var, b3 b3Var) {
        ArrayList arrayList = new ArrayList();
        while (true) {
            if (a2Var instanceof y1) {
                arrayList.add(0, (y1) a2Var);
            }
            Object obj = a2Var.f277729b;
            if (obj == null) {
                break;
            }
            a2Var = (a2) obj;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            U(b3Var, (y1) it.next());
        }
        b3 b3Var2 = this.f277800d;
        b3Var.f277743g = b3Var2.f277743g;
        b3Var.f277742f = b3Var2.f277742f;
        return b3Var;
    }

    public final n1 u() {
        n1 n1Var;
        r1 r1Var = this.f277800d.f277737a;
        if (r1Var.f277951z == p1.LTR || (n1Var = r1Var.A) == n1.Middle) {
            return r1Var.A;
        }
        n1 n1Var2 = n1.Start;
        return n1Var == n1Var2 ? n1.End : n1Var2;
    }

    public final Path.FillType v() {
        i1 i1Var = this.f277800d.f277737a.L;
        return (i1Var == null || i1Var != i1.EvenOdd) ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
    }

    public final boolean w(r1 r1Var, long j16) {
        return (r1Var.f277932d & j16) != 0;
    }

    public final Path x(h0 h0Var) {
        t0 t0Var = h0Var.f277815o;
        float fD = t0Var != null ? t0Var.d(this) : 0.0f;
        t0 t0Var2 = h0Var.f277816p;
        float fE = t0Var2 != null ? t0Var2.e(this) : 0.0f;
        float fB = h0Var.f277817q.b(this);
        float f16 = fD - fB;
        float f17 = fE - fB;
        float f18 = fD + fB;
        float f19 = fE + fB;
        if (h0Var.f278033h == null) {
            float f26 = 2.0f * fB;
            h0Var.f278033h = new f0(f16, f17, f26, f26);
        }
        float f27 = 0.5522848f * fB;
        Path path = new Path();
        path.moveTo(fD, f17);
        float f28 = fD + f27;
        float f29 = fE - f27;
        path.cubicTo(f28, f17, f18, f29, f18, fE);
        float f36 = fE + f27;
        path.cubicTo(f18, f36, f28, f19, fD, f19);
        float f37 = fD - f27;
        path.cubicTo(f37, f19, f16, f36, f16, fE);
        path.cubicTo(f16, f29, f37, f17, fD, f17);
        path.close();
        return path;
    }

    public final Path y(m0 m0Var) {
        t0 t0Var = m0Var.f277859o;
        float fD = t0Var != null ? t0Var.d(this) : 0.0f;
        t0 t0Var2 = m0Var.f277860p;
        float fE = t0Var2 != null ? t0Var2.e(this) : 0.0f;
        float fD2 = m0Var.f277861q.d(this);
        float fE2 = m0Var.f277862r.e(this);
        float f16 = fD - fD2;
        float f17 = fE - fE2;
        float f18 = fD + fD2;
        float f19 = fE + fE2;
        if (m0Var.f278033h == null) {
            m0Var.f278033h = new f0(f16, f17, fD2 * 2.0f, 2.0f * fE2);
        }
        float f26 = fD2 * 0.5522848f;
        float f27 = 0.5522848f * fE2;
        Path path = new Path();
        path.moveTo(fD, f17);
        float f28 = fD + f26;
        float f29 = fE - f27;
        path.cubicTo(f28, f17, f18, f29, f18, fE);
        float f36 = f27 + fE;
        path.cubicTo(f18, f36, f28, f19, fD, f19);
        float f37 = fD - f26;
        path.cubicTo(f37, f19, f16, f36, f16, fE);
        path.cubicTo(f16, f29, f37, f17, fD, f17);
        path.close();
        return path;
    }

    public final Path z(d1 d1Var) {
        Path path = new Path();
        float[] fArr = d1Var.f277775o;
        path.moveTo(fArr[0], fArr[1]);
        int i16 = 2;
        while (true) {
            float[] fArr2 = d1Var.f277775o;
            if (i16 >= fArr2.length) {
                break;
            }
            path.lineTo(fArr2[i16], fArr2[i16 + 1]);
            i16 += 2;
        }
        if (d1Var instanceof e1) {
            path.close();
        }
        if (d1Var.f278033h == null) {
            d1Var.f278033h = c(path);
        }
        return path;
    }
}
