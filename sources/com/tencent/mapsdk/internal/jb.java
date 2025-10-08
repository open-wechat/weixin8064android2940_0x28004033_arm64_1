package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.mapsdk.internal.je;
import java.util.ArrayList;

/* loaded from: classes15.dex */
final class jb extends jf {

    /* renamed from: g */
    private double f31399g;

    /* renamed from: h */
    private double f31400h;

    /* renamed from: i */
    private double f31401i;

    /* renamed from: j */
    private boolean f31402j;

    public jb(je.a... aVarArr) {
        super(aVarArr);
        this.f31402j = true;
    }

    @Override // com.tencent.mapsdk.internal.jf
    /* renamed from: b, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public jb clone() {
        ArrayList<je> arrayList = this.f31418e;
        int size = arrayList.size();
        je.a[] aVarArr = new je.a[size];
        for (int i16 = 0; i16 < size; i16++) {
            aVarArr[i16] = (je.a) arrayList.get(i16).e();
        }
        return new jb(aVarArr);
    }

    @Override // com.tencent.mapsdk.internal.jf
    public final Object a(float f16) {
        return Double.valueOf(b(f16));
    }

    public final double b(float f16) {
        double d16;
        double d17;
        float f17;
        int i16 = this.f31414a;
        if (i16 == 2) {
            if (this.f31402j) {
                this.f31402j = false;
                this.f31399g = ((je.a) this.f31418e.get(0)).f31411e;
                double d18 = ((je.a) this.f31418e.get(1)).f31411e;
                this.f31400h = d18;
                this.f31401i = d18 - this.f31399g;
            }
            Interpolator interpolator = this.f31417d;
            if (interpolator != null) {
                f16 = interpolator.getInterpolation(f16);
            }
            jk jkVar = this.f31419f;
            if (jkVar == null) {
                return this.f31399g + (f16 * this.f31401i);
            }
            return ((Number) jkVar.a(f16, Double.valueOf(this.f31399g), Double.valueOf(this.f31400h))).doubleValue();
        }
        if (f16 <= 0.0f) {
            je.a aVar = (je.a) this.f31418e.get(0);
            je.a aVar2 = (je.a) this.f31418e.get(1);
            d16 = aVar.f31411e;
            d17 = aVar2.f31411e;
            float f18 = aVar.f31407a;
            float f19 = aVar2.f31407a;
            Interpolator interpolator2 = aVar2.f31409c;
            if (interpolator2 != null) {
                f16 = interpolator2.getInterpolation(f16);
            }
            f17 = (f16 - f18) / (f19 - f18);
            if (this.f31419f != null) {
                return ((Number) r0.a(f17, Double.valueOf(d16), Double.valueOf(d17))).floatValue();
            }
        } else if (f16 >= 1.0f) {
            je.a aVar3 = (je.a) this.f31418e.get(i16 - 2);
            je.a aVar4 = (je.a) this.f31418e.get(this.f31414a - 1);
            d16 = aVar3.f31411e;
            d17 = aVar4.f31411e;
            float f26 = aVar3.f31407a;
            float f27 = aVar4.f31407a;
            Interpolator interpolator3 = aVar4.f31409c;
            if (interpolator3 != null) {
                f16 = interpolator3.getInterpolation(f16);
            }
            f17 = (f16 - f26) / (f27 - f26);
            if (this.f31419f != null) {
                return ((Number) r0.a(f17, Double.valueOf(d16), Double.valueOf(d17))).floatValue();
            }
        } else {
            je.a aVar5 = (je.a) this.f31418e.get(0);
            int i17 = 1;
            while (true) {
                if (i17 < this.f31414a) {
                    je.a aVar6 = (je.a) this.f31418e.get(i17);
                    if (f16 < aVar6.f31407a) {
                        Interpolator interpolator4 = aVar6.f31409c;
                        if (interpolator4 != null) {
                            f16 = interpolator4.getInterpolation(f16);
                        }
                        float f28 = aVar5.f31407a;
                        float f29 = (f16 - f28) / (aVar6.f31407a - f28);
                        double d19 = aVar5.f31411e;
                        double d26 = aVar6.f31411e;
                        return this.f31419f == null ? d19 + (f29 * (d26 - d19)) : ((Number) r4.a(f29, Double.valueOf(d19), Double.valueOf(d26))).floatValue();
                    }
                    i17++;
                    aVar5 = aVar6;
                } else {
                    return ((Number) this.f31418e.get(r3 - 1).d()).floatValue();
                }
            }
        }
        return d16 + (f17 * (d17 - d16));
    }
}
