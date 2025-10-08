package wa5;

import com.tencent.wxmm.v2helper;

/* loaded from: classes14.dex */
public abstract class o {
    public static final n a(n div, long j16) {
        kotlin.jvm.internal.o.g(div, "$this$div");
        return new n(div.f390255a / q.b(j16), div.f390256b / q.c(j16), div.f390257c / q.b(j16), div.f390258d / q.c(j16));
    }

    public static final n b(n limitTo, long j16) {
        kotlin.jvm.internal.o.g(limitTo, "$this$limitTo");
        float fB = t.b(j16);
        float fA = t.a(j16);
        float f16 = limitTo.f390255a;
        float f17 = limitTo.f390258d;
        float f18 = limitTo.f390257c;
        float f19 = limitTo.f390256b;
        return (f16 < 0.0f || f16 > fB || f19 < 0.0f || f19 > fA || f18 < 0.0f || f18 > fB || f17 < 0.0f || f17 > fA) ? new n(ji5.p.e(f16, 0.0f, fB), ji5.p.e(f19, 0.0f, fA), ji5.p.e(f18, 0.0f, fB), ji5.p.e(f17, 0.0f, fA)) : limitTo;
    }

    public static final n c(n reverseRotateInSpace, long j16, int i16) {
        kotlin.jvm.internal.o.g(reverseRotateInSpace, "$this$reverseRotateInSpace");
        if (i16 % 180 != 0) {
            j16 = u.a(t.a(j16), t.b(j16));
        }
        int i17 = (360 - i16) % v2helper.VOIP_ENC_HEIGHT_LV1;
        if (!(i17 % 90 == 0)) {
            throw new IllegalArgumentException(("rotation must be a multiple of 90, rotation: " + i17).toString());
        }
        int i18 = i17 % v2helper.VOIP_ENC_HEIGHT_LV1;
        if (i18 < 0) {
            i18 += v2helper.VOIP_ENC_HEIGHT_LV1;
        }
        float f16 = reverseRotateInSpace.f390257c;
        float f17 = reverseRotateInSpace.f390256b;
        float f18 = reverseRotateInSpace.f390255a;
        float f19 = reverseRotateInSpace.f390258d;
        return i18 != 90 ? i18 != 180 ? i18 != 270 ? reverseRotateInSpace : new n(f17, t.b(j16) - f16, f19, t.b(j16) - f18) : new n(t.b(j16) - f16, t.a(j16) - f19, t.b(j16) - f18, t.a(j16) - f17) : new n(t.a(j16) - f19, f18, t.a(j16) - f17, f16);
    }

    public static final e d(n nVar) {
        kotlin.jvm.internal.o.g(nVar, "<this>");
        return new e(fi5.d.b(nVar.f390255a), fi5.d.b(nVar.f390256b), fi5.d.b(nVar.f390257c), fi5.d.b(nVar.f390258d));
    }

    public static final String e(n nVar) {
        kotlin.jvm.internal.o.g(nVar, "<this>");
        return "[" + b.c(nVar.f390255a, 2) + 'x' + b.c(nVar.f390256b, 2) + ',' + b.c(nVar.f390257c, 2) + 'x' + b.c(nVar.f390258d, 2) + ']';
    }
}
