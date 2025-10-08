package pa1;

import com.tencent.mm.plugin.appbrand.t8;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class b extends na1.e {
    @Override // na1.a
    public int a() {
        return 2;
    }

    @Override // na1.e
    public String b(lf0.g gVar, na1.d dVar) {
        t8 t8Var = dVar.f309527b;
        HashMap map = new HashMap();
        map.put("state", Integer.valueOf(t8Var.getRuntime().M.b().ordinal()));
        return dVar.c(map);
    }
}
