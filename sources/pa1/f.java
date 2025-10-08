package pa1;

import ia1.j0;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class f extends na1.e {
    @Override // na1.a
    public int a() {
        return 6;
    }

    @Override // na1.e
    public String b(lf0.g gVar, na1.d dVar) {
        String str = (String) j0.B(gVar.optString("url")).get("host");
        HashMap map = new HashMap();
        map.put("isLANIp", Boolean.valueOf(j0.t(str) == 2));
        return dVar.c(map);
    }
}
