package pa1;

import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;
import java.util.Set;
import kb1.a0;
import kb1.t;

/* loaded from: classes8.dex */
public class n extends na1.c {
    @Override // na1.a
    public int a() {
        return 1;
    }

    @Override // na1.c
    public void b(lf0.g gVar, na1.d dVar) {
        String api = gVar.optString("apiName");
        t8 t8Var = dVar.f309527b;
        boolean zContains = false;
        Set setB = t.f288088d.b(t8Var.getAppId(), false);
        if (setB != null) {
            synchronized (setB) {
                zContains = setB.contains(api);
            }
        }
        if (zContains) {
            c(dVar, 1);
        } else {
            kotlin.jvm.internal.o.g(api, "api");
            t.c(new a0(t8Var, api, null, null, 0), new m(this, dVar, api));
        }
    }

    public final void c(na1.d dVar, int i16) {
        HashMap map = new HashMap();
        map.put("result", Integer.valueOf(i16));
        dVar.c(map);
    }
}
