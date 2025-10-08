package com.tencent.map.sdk.utilities.visualization;

import android.graphics.Color;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class Gradient {
    private static final int DEFAULT_COLOR_MAP_SIZE = 1000;
    public final int mColorMapSize;
    public int[] mColors;
    public float[] mStartPoints;

    public class a {

        /* renamed from: a, reason: collision with root package name */
        final int f30120a;

        /* renamed from: b, reason: collision with root package name */
        final int f30121b;

        /* renamed from: c, reason: collision with root package name */
        final float f30122c;

        public /* synthetic */ a(Gradient gradient, int i16, int i17, float f16, byte b16) {
            this(i16, i17, f16);
        }

        private a(int i16, int i17, float f16) {
            this.f30120a = i16;
            this.f30121b = i17;
            this.f30122c = f16;
        }
    }

    public Gradient(int[] iArr, float[] fArr) {
        this(iArr, fArr, 1000);
    }

    private HashMap<Integer, a> generateColorIntervals() {
        HashMap<Integer, a> map = new HashMap<>();
        if (this.mStartPoints[0] != 0.0f) {
            map.put(0, new a(this, Color.argb(0, Color.red(this.mColors[0]), Color.green(this.mColors[0]), Color.blue(this.mColors[0])), this.mColors[0], this.mColorMapSize * this.mStartPoints[0], (byte) 0));
        }
        for (int i16 = 1; i16 < this.mColors.length; i16++) {
            int i17 = i16 - 1;
            Integer numValueOf = Integer.valueOf((int) (this.mColorMapSize * this.mStartPoints[i17]));
            int[] iArr = this.mColors;
            int i18 = iArr[i17];
            int i19 = iArr[i16];
            float f16 = this.mColorMapSize;
            float[] fArr = this.mStartPoints;
            map.put(numValueOf, new a(this, i18, i19, (fArr[i16] - fArr[i17]) * f16, (byte) 0));
        }
        float[] fArr2 = this.mStartPoints;
        if (fArr2[fArr2.length - 1] != 1.0f) {
            int length = fArr2.length - 1;
            Integer numValueOf2 = Integer.valueOf((int) (this.mColorMapSize * fArr2[length]));
            int i26 = this.mColors[length];
            map.put(numValueOf2, new a(this, i26, i26, this.mColorMapSize * (1.0f - this.mStartPoints[length]), (byte) 0));
        }
        return map;
    }

    public static int interpolateColor(int i16, int i17, float f16) {
        int iAlpha = (int) (((Color.alpha(i17) - Color.alpha(i16)) * f16) + Color.alpha(i16));
        float[] fArr = new float[3];
        Color.RGBToHSV(Color.red(i16), Color.green(i16), Color.blue(i16), fArr);
        float[] fArr2 = new float[3];
        Color.RGBToHSV(Color.red(i17), Color.green(i17), Color.blue(i17), fArr2);
        float f17 = fArr[0];
        float f18 = fArr2[0];
        if (f17 - f18 > 180.0f) {
            fArr2[0] = f18 + 360.0f;
        } else if (f18 - f17 > 180.0f) {
            fArr[0] = f17 + 360.0f;
        }
        float[] fArr3 = new float[3];
        for (int i18 = 0; i18 < 3; i18++) {
            float f19 = fArr2[i18];
            float f26 = fArr[i18];
            fArr3[i18] = ((f19 - f26) * f16) + f26;
        }
        return Color.HSVToColor(iAlpha, fArr3);
    }

    public final int[] generateColorMap(double d16) {
        HashMap<Integer, a> mapGenerateColorIntervals = generateColorIntervals();
        int[] iArr = new int[this.mColorMapSize];
        a aVar = mapGenerateColorIntervals.get(0);
        int i16 = 0;
        for (int i17 = 0; i17 < this.mColorMapSize; i17++) {
            if (mapGenerateColorIntervals.containsKey(Integer.valueOf(i17))) {
                aVar = mapGenerateColorIntervals.get(Integer.valueOf(i17));
                i16 = i17;
            }
            iArr[i17] = interpolateColor(aVar.f30120a, aVar.f30121b, (i17 - i16) / aVar.f30122c);
        }
        if (d16 != 1.0d) {
            for (int i18 = 0; i18 < this.mColorMapSize; i18++) {
                int i19 = iArr[i18];
                iArr[i18] = Color.argb((int) (Color.alpha(i19) * d16), Color.red(i19), Color.green(i19), Color.blue(i19));
            }
        }
        return iArr;
    }

    public Gradient(int[] iArr, float[] fArr, int i16) {
        if (iArr.length != fArr.length) {
            throw new IllegalArgumentException("colors and startPoints should be same length");
        }
        if (iArr.length == 0) {
            throw new IllegalArgumentException("No colors have been defined");
        }
        for (int i17 = 1; i17 < fArr.length; i17++) {
            if (fArr[i17] <= fArr[i17 - 1]) {
                throw new IllegalArgumentException("startPoints should be in increasing order");
            }
        }
        this.mColorMapSize = i16;
        int[] iArr2 = new int[iArr.length];
        this.mColors = iArr2;
        this.mStartPoints = new float[fArr.length];
        System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
        System.arraycopy(fArr, 0, this.mStartPoints, 0, fArr.length);
    }
}
