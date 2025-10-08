package wa5;

import com.tencent.wxmm.v2helper;

/* loaded from: classes13.dex */
public abstract class f {
    public static final e a(e rotateInSpace, long j16, int i16) {
        kotlin.jvm.internal.o.g(rotateInSpace, "$this$rotateInSpace");
        if (!(i16 % 90 == 0)) {
            throw new IllegalArgumentException(("rotation must be a multiple of 90, rotation: " + i16).toString());
        }
        int i17 = i16 % v2helper.VOIP_ENC_HEIGHT_LV1;
        if (i17 < 0) {
            i17 += v2helper.VOIP_ENC_HEIGHT_LV1;
        }
        int i18 = rotateInSpace.f390236c;
        int i19 = rotateInSpace.f390235b;
        int i26 = rotateInSpace.f390234a;
        int i27 = rotateInSpace.f390237d;
        if (i17 == 90) {
            return new e(g.b(j16) - i27, i26, g.b(j16) - i19, i18);
        }
        if (i17 == 180) {
            int i28 = g.f390239c;
            int i29 = (int) (j16 >> 32);
            return new e(i29 - i18, g.b(j16) - i27, i29 - i26, g.b(j16) - i19);
        }
        if (i17 != 270) {
            return rotateInSpace;
        }
        int i36 = g.f390239c;
        int i37 = (int) (j16 >> 32);
        return new e(i19, i37 - i18, i27, i37 - i26);
    }

    public static final String b(e eVar) {
        kotlin.jvm.internal.o.g(eVar, "<this>");
        return "[" + eVar.f390234a + 'x' + eVar.f390235b + ',' + eVar.f390236c + 'x' + eVar.f390237d + ']';
    }
}
