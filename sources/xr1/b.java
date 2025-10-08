package xr1;

import java.lang.ref.WeakReference;
import java.util.Map;
import sq1.d;
import ym5.l;

/* loaded from: classes11.dex */
public class b implements oq1.a {
    @Override // oq1.a
    public int a() {
        return 2;
    }

    @Override // oq1.a
    public boolean b(long j16, String str, Map map, d dVar) {
        oq1.b bVar;
        if (!l.e(str) && dVar != null) {
            oq1.b bVar2 = dVar.f357945f;
            if (bVar2 != null) {
                bVar2.a(j16, str, map);
            }
            WeakReference weakReference = dVar.f357944e;
            if (weakReference != null && (bVar = (oq1.b) weakReference.get()) != null) {
                bVar.a(j16, str, map);
            }
        }
        return false;
    }
}
