package w3;

import android.graphics.Color;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final float f388691a;

    /* renamed from: b, reason: collision with root package name */
    public final float f388692b;

    /* renamed from: c, reason: collision with root package name */
    public final float f388693c;

    /* renamed from: d, reason: collision with root package name */
    public final float f388694d;

    /* renamed from: e, reason: collision with root package name */
    public final float f388695e;

    /* renamed from: f, reason: collision with root package name */
    public final float f388696f;

    public a(float f16, float f17, float f18, float f19, float f26, float f27, float f28, float f29, float f36) {
        this.f388691a = f16;
        this.f388692b = f17;
        this.f388693c = f18;
        this.f388694d = f28;
        this.f388695e = f29;
        this.f388696f = f36;
    }

    public static a a(int i16) {
        s sVar = s.f388729k;
        float fB = b.b(Color.red(i16));
        float fB2 = b.b(Color.green(i16));
        float fB3 = b.b(Color.blue(i16));
        float[][] fArr = b.f388700d;
        float[] fArr2 = fArr[0];
        float f16 = (fArr2[0] * fB) + (fArr2[1] * fB2) + (fArr2[2] * fB3);
        float[] fArr3 = fArr[1];
        float f17 = (fArr3[0] * fB) + (fArr3[1] * fB2) + (fArr3[2] * fB3);
        float[] fArr4 = fArr[2];
        float f18 = (fB * fArr4[0]) + (fB2 * fArr4[1]) + (fB3 * fArr4[2]);
        float[] fArr5 = {f16, f17, f18};
        float[][] fArr6 = b.f388697a;
        float[] fArr7 = fArr6[0];
        float f19 = (fArr7[0] * f16) + (fArr7[1] * f17) + (fArr7[2] * f18);
        float[] fArr8 = fArr6[1];
        float f26 = (fArr8[0] * f16) + (fArr8[1] * f17) + (fArr8[2] * f18);
        float[] fArr9 = fArr6[2];
        float f27 = (f16 * fArr9[0]) + (f17 * fArr9[1]) + (f18 * fArr9[2]);
        float[] fArr10 = sVar.f388736g;
        float f28 = fArr10[0] * f19;
        float f29 = fArr10[1] * f26;
        float f36 = fArr10[2] * f27;
        float fAbs = Math.abs(f28);
        float f37 = sVar.f388737h;
        float fPow = (float) Math.pow((fAbs * f37) / 100.0d, 0.42d);
        float fPow2 = (float) Math.pow((Math.abs(f29) * f37) / 100.0d, 0.42d);
        float fPow3 = (float) Math.pow((f37 * Math.abs(f36)) / 100.0d, 0.42d);
        float fSignum = ((Math.signum(f28) * 400.0f) * fPow) / (fPow + 27.13f);
        float fSignum2 = ((Math.signum(f29) * 400.0f) * fPow2) / (fPow2 + 27.13f);
        float fSignum3 = ((Math.signum(f36) * 400.0f) * fPow3) / (fPow3 + 27.13f);
        double d16 = fSignum3;
        float f38 = ((float) (((fSignum * 11.0d) + (fSignum2 * (-12.0d))) + d16)) / 11.0f;
        float f39 = ((float) ((fSignum + fSignum2) - (d16 * 2.0d))) / 9.0f;
        float f46 = fSignum2 * 20.0f;
        float f47 = (((fSignum * 20.0f) + f46) + (21.0f * fSignum3)) / 20.0f;
        float f48 = (((fSignum * 40.0f) + f46) + fSignum3) / 20.0f;
        float fAtan2 = (((float) Math.atan2(f39, f38)) * 180.0f) / 3.1415927f;
        if (fAtan2 < 0.0f) {
            fAtan2 += 360.0f;
        } else if (fAtan2 >= 360.0f) {
            fAtan2 -= 360.0f;
        }
        float f49 = (3.1415927f * fAtan2) / 180.0f;
        float f56 = f48 * sVar.f388731b;
        float f57 = sVar.f388730a;
        double d17 = f56 / f57;
        float f58 = sVar.f388739j;
        float f59 = sVar.f388733d;
        float fPow4 = ((float) Math.pow(d17, f58 * f59)) * 100.0f;
        float fSqrt = (4.0f / f59) * ((float) Math.sqrt(fPow4 / 100.0f)) * (f57 + 4.0f);
        float f66 = sVar.f388738i;
        float f67 = fSqrt * f66;
        float fSqrt2 = ((float) Math.sqrt(fPow4 / 100.0d)) * ((float) Math.pow(1.64d - Math.pow(0.29d, sVar.f388735f), 0.73d)) * ((float) Math.pow((((((((float) (Math.cos((((((double) fAtan2) < 20.14d ? 360.0f + fAtan2 : fAtan2) * 3.141592653589793d) / 180.0d) + 2.0d) + 3.8d)) * 0.25f) * 3846.1538f) * sVar.f388734e) * sVar.f388732c) * ((float) Math.sqrt((f38 * f38) + (f39 * f39)))) / (f47 + 0.305f), 0.9d));
        float f68 = f66 * fSqrt2;
        float fSqrt3 = ((float) Math.sqrt((r1 * f59) / r8)) * 50.0f;
        float f69 = (1.7f * fPow4) / ((0.007f * fPow4) + 1.0f);
        float fLog = ((float) Math.log((0.0228f * f68) + 1.0f)) * 43.85965f;
        double d18 = f49;
        float fCos = ((float) Math.cos(d18)) * fLog;
        float fSin = fLog * ((float) Math.sin(d18));
        fArr5[0] = fAtan2;
        fArr5[1] = fSqrt2;
        return new a(fArr5[0], fArr5[1], fPow4, f67, f68, fSqrt3, f69, fCos, fSin);
    }

    public static a b(float f16, float f17, float f18) {
        s sVar = s.f388729k;
        float fSqrt = (4.0f / sVar.f388733d) * ((float) Math.sqrt(f16 / 100.0d));
        float f19 = sVar.f388730a + 4.0f;
        float f26 = sVar.f388738i;
        float f27 = fSqrt * f19 * f26;
        float f28 = f26 * f17;
        float fSqrt2 = ((float) Math.sqrt(((f17 / ((float) Math.sqrt(r4))) * sVar.f388733d) / f19)) * 50.0f;
        float f29 = (1.7f * f16) / ((0.007f * f16) + 1.0f);
        float fLog = ((float) Math.log((f28 * 0.0228d) + 1.0d)) * 43.85965f;
        double d16 = (3.1415927f * f18) / 180.0f;
        return new a(f18, f17, f16, f27, f28, fSqrt2, f29, fLog * ((float) Math.cos(d16)), fLog * ((float) Math.sin(d16)));
    }

    public int c(s sVar) {
        double d16 = this.f388692b;
        float f16 = this.f388693c;
        float fPow = (float) Math.pow(((d16 == 0.0d || ((double) f16) == 0.0d) ? 0.0f : r2 / ((float) Math.sqrt(f16 / 100.0d))) / Math.pow(1.64d - Math.pow(0.29d, sVar.f388735f), 0.73d), 1.1111111111111112d);
        double d17 = (this.f388691a * 3.1415927f) / 180.0f;
        float fCos = ((float) (Math.cos(2.0d + d17) + 3.8d)) * 0.25f;
        float fPow2 = sVar.f388730a * ((float) Math.pow(f16 / 100.0d, (1.0d / sVar.f388733d) / sVar.f388739j));
        float f17 = fCos * 3846.1538f * sVar.f388734e * sVar.f388732c;
        float f18 = fPow2 / sVar.f388731b;
        float fSin = (float) Math.sin(d17);
        float fCos2 = (float) Math.cos(d17);
        float f19 = (((0.305f + f18) * 23.0f) * fPow) / (((f17 * 23.0f) + ((11.0f * fPow) * fCos2)) + ((fPow * 108.0f) * fSin));
        float f26 = fCos2 * f19;
        float f27 = f19 * fSin;
        float f28 = f18 * 460.0f;
        float f29 = (((451.0f * f26) + f28) + (288.0f * f27)) / 1403.0f;
        float f36 = ((f28 - (891.0f * f26)) - (261.0f * f27)) / 1403.0f;
        float f37 = ((f28 - (f26 * 220.0f)) - (f27 * 6300.0f)) / 1403.0f;
        float fMax = (float) Math.max(0.0d, (Math.abs(f29) * 27.13d) / (400.0d - Math.abs(f29)));
        float fSignum = Math.signum(f29);
        float f38 = sVar.f388737h;
        float fPow3 = fSignum * (100.0f / f38) * ((float) Math.pow(fMax, 2.380952380952381d));
        float fSignum2 = Math.signum(f36) * (100.0f / f38) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f36) * 27.13d) / (400.0d - Math.abs(f36))), 2.380952380952381d));
        float fSignum3 = Math.signum(f37) * (100.0f / f38) * ((float) Math.pow((float) Math.max(0.0d, (Math.abs(f37) * 27.13d) / (400.0d - Math.abs(f37))), 2.380952380952381d));
        float[] fArr = sVar.f388736g;
        float f39 = fPow3 / fArr[0];
        float f46 = fSignum2 / fArr[1];
        float f47 = fSignum3 / fArr[2];
        float[][] fArr2 = b.f388698b;
        float[] fArr3 = fArr2[0];
        float f48 = (fArr3[0] * f39) + (fArr3[1] * f46) + (fArr3[2] * f47);
        float[] fArr4 = fArr2[1];
        float f49 = (fArr4[0] * f39) + (fArr4[1] * f46) + (fArr4[2] * f47);
        float[] fArr5 = fArr2[2];
        return x3.b.b(f48, f49, (f39 * fArr5[0]) + (f46 * fArr5[1]) + (f47 * fArr5[2]));
    }
}
