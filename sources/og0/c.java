package og0;

import java.lang.reflect.Array;
import java.util.HashMap;

/* loaded from: classes11.dex */
public class c extends mg0.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d f319451a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(dVar);
        this.f319451a = dVar;
    }

    @Override // mg0.b
    public mg0.a a(org.tensorflow.lite.d dVar, Object[] objArr) {
        HashMap map = new HashMap();
        float[][] fArr = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 1, 2);
        map.put(0, fArr);
        dVar.j(objArr, map);
        mg0.a aVar = new mg0.a(this.f319451a);
        aVar.b(0, fArr[0][0]);
        aVar.b(1, fArr[0][1]);
        if (fArr[0][1] > 0.5d) {
            pg0.e.a(34L);
        } else {
            pg0.e.a(35L);
        }
        return aVar;
    }
}
