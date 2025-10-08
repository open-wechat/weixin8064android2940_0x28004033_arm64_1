package m2;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import l2.s;
import ph5.p0;

/* loaded from: classes12.dex */
public abstract class g {
    public static final void a(f fVar, s event) {
        o.g(fVar, "<this>");
        o.g(event, "event");
        List list = event.f295246j;
        if (list == null) {
            list = p0.f327427d;
        }
        int size = list.size();
        int i16 = 0;
        while (true) {
            b[] bVarArr = fVar.f302014a;
            if (i16 >= size) {
                long j16 = event.f295238b;
                long j17 = event.f295239c;
                int i17 = (fVar.f302015b + 1) % 20;
                fVar.f302015b = i17;
                bVarArr[i17] = new b(j17, j16, null);
                return;
            }
            l2.e eVar = (l2.e) list.get(i16);
            long j18 = eVar.f295168a;
            long j19 = eVar.f295169b;
            int i18 = (fVar.f302015b + 1) % 20;
            fVar.f302015b = i18;
            bVarArr[i18] = new b(j19, j18, null);
            i16++;
        }
    }

    public static final c b(List x16, List y16, int i16) {
        o.g(x16, "x");
        o.g(y16, "y");
        if (i16 < 1) {
            throw new IllegalArgumentException("The degree must be at positive integer");
        }
        if (x16.size() != y16.size()) {
            throw new IllegalArgumentException("x and y must be the same length");
        }
        if (x16.isEmpty()) {
            throw new IllegalArgumentException("At least one point must be provided");
        }
        int size = i16 >= x16.size() ? x16.size() - 1 : i16;
        int i17 = i16 + 1;
        ArrayList arrayList = new ArrayList(i17);
        for (int i18 = 0; i18 < i17; i18++) {
            arrayList.add(Float.valueOf(0.0f));
        }
        int size2 = x16.size();
        int i19 = size + 1;
        a aVar = new a(i19, size2);
        int i26 = 0;
        while (true) {
            if (i26 >= size2) {
                break;
            }
            aVar.b(0, i26, 1.0f);
            for (int i27 = 1; i27 < i19; i27++) {
                aVar.b(i27, i26, aVar.a(i27 - 1, i26) * ((Number) x16.get(i26)).floatValue());
            }
            i26++;
        }
        a aVar2 = new a(i19, size2);
        a aVar3 = new a(i19, i19);
        int i28 = 0;
        while (true) {
            d[] dVarArr = aVar2.f302002a;
            if (i28 >= i19) {
                d dVar = new d(size2);
                for (int i29 = 0; i29 < size2; i29++) {
                    dVar.f302008b[i29] = Float.valueOf(((Number) y16.get(i29)).floatValue() * 1.0f);
                }
                int i36 = i19 - 1;
                for (int i37 = i36; -1 < i37; i37--) {
                    arrayList.set(i37, Float.valueOf(dVarArr[i37].a(dVar)));
                    int i38 = i37 + 1;
                    if (i38 <= i36) {
                        int i39 = i36;
                        while (true) {
                            arrayList.set(i37, Float.valueOf(((Number) arrayList.get(i37)).floatValue() - (aVar3.a(i37, i39) * ((Number) arrayList.get(i39)).floatValue())));
                            if (i39 != i38) {
                                i39--;
                            }
                        }
                    }
                    arrayList.set(i37, Float.valueOf(((Number) arrayList.get(i37)).floatValue() / aVar3.a(i37, i37)));
                }
                float fFloatValue = 0.0f;
                for (int i46 = 0; i46 < size2; i46++) {
                    fFloatValue += ((Number) y16.get(i46)).floatValue();
                }
                float f16 = fFloatValue / size2;
                float f17 = 0.0f;
                float f18 = 0.0f;
                for (int i47 = 0; i47 < size2; i47++) {
                    float fFloatValue2 = ((Number) y16.get(i47)).floatValue() - ((Number) arrayList.get(0)).floatValue();
                    float fFloatValue3 = 1.0f;
                    for (int i48 = 1; i48 < i19; i48++) {
                        fFloatValue3 *= ((Number) x16.get(i47)).floatValue();
                        fFloatValue2 -= ((Number) arrayList.get(i48)).floatValue() * fFloatValue3;
                    }
                    f17 += fFloatValue2 * 1.0f * fFloatValue2;
                    float fFloatValue4 = ((Number) y16.get(i47)).floatValue() - f16;
                    f18 += fFloatValue4 * 1.0f * fFloatValue4;
                }
                return new c(arrayList, f18 > 1.0E-6f ? 1.0f - (f17 / f18) : 1.0f);
            }
            for (int i49 = 0; i49 < size2; i49++) {
                aVar2.b(i28, i49, aVar.a(i28, i49));
            }
            for (int i56 = 0; i56 < i28; i56++) {
                float fA = dVarArr[i28].a(dVarArr[i56]);
                for (int i57 = 0; i57 < size2; i57++) {
                    aVar2.b(i28, i57, aVar2.a(i28, i57) - (aVar2.a(i56, i57) * fA));
                }
            }
            d dVar2 = dVarArr[i28];
            float fSqrt = (float) Math.sqrt(dVar2.a(dVar2));
            if (fSqrt < 1.0E-6d) {
                throw new IllegalArgumentException("Vectors are linearly dependent or zero so no solution. TODO(shepshapard), actually determine what this means");
            }
            float f19 = 1.0f / fSqrt;
            for (int i58 = 0; i58 < size2; i58++) {
                aVar2.b(i28, i58, aVar2.a(i28, i58) * f19);
            }
            int i59 = 0;
            while (i59 < i19) {
                aVar3.b(i28, i59, i59 < i28 ? 0.0f : dVarArr[i28].a(aVar.f302002a[i59]));
                i59++;
            }
            i28++;
        }
    }
}
