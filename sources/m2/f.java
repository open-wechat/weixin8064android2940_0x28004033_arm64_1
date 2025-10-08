package m2;

import i3.x;
import java.util.ArrayList;

/* loaded from: classes12.dex */
public final class f {

    /* renamed from: a */
    public final b[] f302014a;

    /* renamed from: b */
    public int f302015b;

    public f() {
        b[] bVarArr = new b[20];
        for (int i16 = 0; i16 < 20; i16++) {
            bVarArr[i16] = null;
        }
        this.f302014a = bVarArr;
    }

    public final long a() {
        b bVar;
        long j16;
        e eVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i16 = this.f302015b;
        b[] bVarArr = this.f302014a;
        b bVar2 = bVarArr[i16];
        if (bVar2 == null) {
            eVar = e.f302009e;
        } else {
            int i17 = 0;
            b bVar3 = bVar2;
            while (true) {
                b bVar4 = bVarArr[i16];
                long j17 = bVar2.f302004b;
                if (bVar4 == null) {
                    bVar = bVar2;
                    j16 = j17;
                    break;
                }
                long j18 = bVar4.f302004b;
                b[] bVarArr2 = bVarArr;
                bVar = bVar2;
                float f16 = j17 - j18;
                j16 = j17;
                float fAbs = Math.abs(j18 - bVar3.f302004b);
                if (f16 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                long j19 = bVar4.f302003a;
                arrayList.add(Float.valueOf(z1.e.c(j19)));
                arrayList2.add(Float.valueOf(z1.e.d(j19)));
                arrayList3.add(Float.valueOf(-f16));
                if (i16 == 0) {
                    i16 = 20;
                }
                i16--;
                i17++;
                bVar3 = bVar4;
                if (i17 >= 20) {
                    break;
                }
                bVarArr = bVarArr2;
                bVar2 = bVar;
            }
            long j26 = bVar.f302003a;
            long j27 = bVar3.f302004b;
            long j28 = bVar3.f302003a;
            if (i17 >= 3) {
                try {
                    c cVarB = g.b(arrayList3, arrayList, 2);
                    c cVarB2 = g.b(arrayList3, arrayList2, 2);
                    float f17 = 1000;
                    eVar = new e(z1.f.a(((Number) cVarB.f302005a.get(1)).floatValue() * f17, ((Number) cVarB2.f302005a.get(1)).floatValue() * f17), cVarB.f302006b * cVarB2.f302006b, j16 - j27, z1.e.e(j26, j28), null);
                } catch (IllegalArgumentException unused) {
                    eVar = e.f302009e;
                }
            } else {
                eVar = new e(z1.e.f441007b, 1.0f, j16 - j27, z1.e.e(j26, j28), null);
            }
        }
        long j29 = eVar.f302010a;
        return x.a(z1.e.c(j29), z1.e.d(j29));
    }
}
