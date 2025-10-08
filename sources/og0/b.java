package og0;

import java.lang.reflect.Array;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class b extends mg0.b {

    /* renamed from: a */
    public final /* synthetic */ d f319450a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(d dVar) {
        super(dVar);
        this.f319450a = dVar;
    }

    @Override // mg0.b
    public mg0.a a(org.tensorflow.lite.d dVar, Object[] objArr) {
        HashMap map = new HashMap();
        float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 1, 1);
        map.put(0, fArr);
        dVar.j(objArr, map);
        mg0.a aVar = new mg0.a(this.f319450a);
        aVar.b(1, fArr[0][0]);
        if (fArr[0][0] > 0.5d) {
            pg0.e.a(31L);
        } else {
            pg0.e.a(32L);
        }
        return aVar;
    }
}
