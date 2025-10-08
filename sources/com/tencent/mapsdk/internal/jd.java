package com.tencent.mapsdk.internal;

import android.view.animation.Interpolator;
import com.tencent.mapsdk.internal.je;
import java.util.ArrayList;

/* loaded from: classes15.dex */
final class jd extends jf {

    /* renamed from: g */
    private int f31403g;

    /* renamed from: h */
    private int f31404h;

    /* renamed from: i */
    private int f31405i;

    /* renamed from: j */
    private boolean f31406j;

    public jd(je.b... bVarArr) {
        super(bVarArr);
        this.f31406j = true;
    }

    @Override // com.tencent.mapsdk.internal.jf
    /* renamed from: b */
    public jd clone() {
        ArrayList<je> arrayList = this.f31418e;
        int size = arrayList.size();
        je.b[] bVarArr = new je.b[size];
        for (int i16 = 0; i16 < size; i16++) {
            bVarArr[i16] = (je.b) arrayList.get(i16).e();
        }
        return new jd(bVarArr);
    }

    @Override // com.tencent.mapsdk.internal.jf
    public final Object a(float f16) {
        return Integer.valueOf(b(f16));
    }

    public final int b(float f16) {
        int i16;
        int i17;
        int i18;
        int i19;
        float f17;
        int i26 = this.f31414a;
        if (i26 != 2) {
            if (f16 <= 0.0f) {
                je.b bVar = (je.b) this.f31418e.get(0);
                je.b bVar2 = (je.b) this.f31418e.get(1);
                i18 = bVar.f31412e;
                i19 = bVar2.f31412e;
                float f18 = bVar.f31407a;
                float f19 = bVar2.f31407a;
                Interpolator interpolator = bVar2.f31409c;
                if (interpolator != null) {
                    f16 = interpolator.getInterpolation(f16);
                }
                f17 = (f16 - f18) / (f19 - f18);
                jk jkVar = this.f31419f;
                if (jkVar != null) {
                    return ((Number) jkVar.a(f17, Integer.valueOf(i18), Integer.valueOf(i19))).intValue();
                }
            } else if (f16 >= 1.0f) {
                je.b bVar3 = (je.b) this.f31418e.get(i26 - 2);
                je.b bVar4 = (je.b) this.f31418e.get(this.f31414a - 1);
                i18 = bVar3.f31412e;
                i19 = bVar4.f31412e;
                float f26 = bVar3.f31407a;
                float f27 = bVar4.f31407a;
                Interpolator interpolator2 = bVar4.f31409c;
                if (interpolator2 != null) {
                    f16 = interpolator2.getInterpolation(f16);
                }
                f17 = (f16 - f26) / (f27 - f26);
                jk jkVar2 = this.f31419f;
                if (jkVar2 != null) {
                    return ((Number) jkVar2.a(f17, Integer.valueOf(i18), Integer.valueOf(i19))).intValue();
                }
            } else {
                je.b bVar5 = (je.b) this.f31418e.get(0);
                int i27 = 1;
                while (true) {
                    int i28 = this.f31414a;
                    if (i27 < i28) {
                        je.b bVar6 = (je.b) this.f31418e.get(i27);
                        if (f16 < bVar6.f31407a) {
                            Interpolator interpolator3 = bVar6.f31409c;
                            if (interpolator3 != null) {
                                f16 = interpolator3.getInterpolation(f16);
                            }
                            float f28 = bVar5.f31407a;
                            f16 = (f16 - f28) / (bVar6.f31407a - f28);
                            i16 = bVar5.f31412e;
                            int i29 = bVar6.f31412e;
                            jk jkVar3 = this.f31419f;
                            if (jkVar3 != null) {
                                return ((Number) jkVar3.a(f16, Integer.valueOf(i16), Integer.valueOf(i29))).intValue();
                            }
                            i17 = i29 - i16;
                        } else {
                            i27++;
                            bVar5 = bVar6;
                        }
                    } else {
                        return ((Number) this.f31418e.get(i28 - 1).d()).intValue();
                    }
                }
            }
            return i18 + ((int) (f17 * (i19 - i18)));
        }
        if (this.f31406j) {
            this.f31406j = false;
            this.f31403g = ((je.b) this.f31418e.get(0)).f31412e;
            int i36 = ((je.b) this.f31418e.get(1)).f31412e;
            this.f31404h = i36;
            this.f31405i = i36 - this.f31403g;
        }
        Interpolator interpolator4 = this.f31417d;
        if (interpolator4 != null) {
            f16 = interpolator4.getInterpolation(f16);
        }
        jk jkVar4 = this.f31419f;
        if (jkVar4 == null) {
            i16 = this.f31403g;
            i17 = this.f31405i;
        } else {
            return ((Number) jkVar4.a(f16, Integer.valueOf(this.f31403g), Integer.valueOf(this.f31404h))).intValue();
        }
        return i16 + ((int) (f16 * i17));
    }
}
