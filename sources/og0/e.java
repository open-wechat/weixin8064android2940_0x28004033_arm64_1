package og0;

import com.tencent.mm.sdk.platformtools.m2;
import java.lang.reflect.Array;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class e {

    /* renamed from: a */
    public org.tensorflow.lite.d f319452a;

    public e(String str) {
    }

    public float[] a(float[] fArr, int i16) {
        org.tensorflow.lite.d dVar = this.f319452a;
        if (!(dVar != null && fArr != null && dVar.c() == 1 && this.f319452a.b(0).i() == fArr.length)) {
            m2.e("Kara.TfLiteMultiClassifyPredict", "input data invalid", null);
            return null;
        }
        float[][] fArr2 = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 1, i16);
        float[] fArr3 = fArr2[0];
        org.tensorflow.lite.d dVar2 = this.f319452a;
        if (!(dVar2 != null && fArr3 != null && dVar2.i() == 1 && this.f319452a.f(0).i() == fArr3.length)) {
            m2.e("Kara.TfLiteMultiClassifyPredict", "output data invalid", null);
            return null;
        }
        org.tensorflow.lite.d dVar3 = this.f319452a;
        dVar3.getClass();
        HashMap map = new HashMap();
        map.put(0, fArr2);
        dVar3.j(new Object[]{fArr}, map);
        return fArr2[0];
    }
}
