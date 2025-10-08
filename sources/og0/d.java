package og0;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class d extends a {
    @Override // mg0.c
    public mg0.a c(of0.b bVar) throws IllegalAccessException, SecurityException, IllegalArgumentException {
        boolean z16;
        mg0.b bVar2;
        Object[] objArrI = ((yf0.e) bVar).i(this.f319448b);
        org.tensorflow.lite.d dVar = this.f319448b;
        if (dVar == null) {
            m2.e("Kara.BinaryClassifyPredict", "tflite null, not allowed", null);
            return null;
        }
        if (dVar == null || objArrI == null || dVar.c() != objArrI.length) {
            z16 = false;
            break;
        }
        for (int i16 = 0; i16 < this.f319448b.c(); i16++) {
            if (this.f319448b.b(i16).i() != ((float[][]) objArrI[i16])[0].length) {
                z16 = false;
                break;
            }
        }
        z16 = true;
        if (!z16) {
            Object[] objArr = new Object[2];
            objArr[0] = Integer.valueOf(objArrI == null ? 0 : objArrI.length);
            objArr[1] = Integer.valueOf(this.f319448b.c());
            m2.e("Kara.BinaryClassifyPredict", "input size not match!!![%d %d]", objArr);
            return null;
        }
        org.tensorflow.lite.d dVar2 = this.f319448b;
        int i17 = dVar2 == null ? 0 : dVar2.f(0).i();
        if (i17 == 1) {
            pg0.e.a(30L);
            bVar2 = new b(this);
        } else if (i17 != 2) {
            bVar2 = null;
        } else {
            pg0.e.a(33L);
            bVar2 = new c(this);
        }
        if (bVar2 == null) {
            m2.e("Kara.BinaryClassifyPredict", "pridict output not match! %d", Integer.valueOf(this.f319448b.f(0).i()));
            return null;
        }
        pg0.e.a(29L);
        mg0.a aVarA = bVar2.a(this.f319448b, objArrI);
        if (aVarA.a(1) > 0.5d) {
            pg0.e.a(22L);
        } else {
            pg0.e.a(23L);
        }
        return aVarA;
    }
}
