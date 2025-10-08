package nn0;

import java.lang.ref.WeakReference;
import rj.h;

/* loaded from: classes10.dex */
public class b implements h {
    public b(e eVar) {
    }

    @Override // rj.h
    public void a(Object obj, Object obj2, Object obj3) {
        WeakReference weakReference;
        h hVar;
        String str = (String) obj;
        a aVar = (a) obj2;
        a aVar2 = (a) obj3;
        if (aVar == null || (weakReference = aVar.f312815d) == null || weakReference.get() == null || (hVar = (h) weakReference.get()) == null) {
            return;
        }
        hVar.a(str, aVar, aVar2);
    }
}
