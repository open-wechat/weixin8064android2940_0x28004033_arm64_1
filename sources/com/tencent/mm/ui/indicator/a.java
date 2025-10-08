package com.tencent.mm.ui.indicator;

import android.graphics.Color;

/* loaded from: classes9.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int[] f195781a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f195782b;

    public a(int i16, int i17, int i18) {
        this.f195781a = new int[]{Color.alpha(i16), Color.red(i16), Color.green(i16), Color.blue(i16)};
        this.f195782b = new int[]{Color.alpha(i17), Color.red(i17), Color.green(i17), Color.blue(i17)};
    }

    public int a(int i16) {
        int[] iArr = new int[4];
        int i17 = 0;
        while (true) {
            if (i17 >= this.f195782b.length) {
                return Color.argb(iArr[0], iArr[1], iArr[2], iArr[3]);
            }
            iArr[i17] = (int) (this.f195781a[i17] + ((((r3[i17] - r4) * 1.0d) / 100) * i16));
            i17++;
        }
    }
}
