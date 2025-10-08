package qi5;

import java.util.EnumMap;
import java.util.HashMap;
import kk5.z0;

/* loaded from: classes14.dex */
public class l implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f337494d;

    public l(o oVar) {
        this.f337494d = oVar;
    }

    @Override // di5.a
    public Object invoke() {
        EnumMap enumMap = new EnumMap(r.class);
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        for (r rVar : r.values()) {
            String strH = rVar.f337515d.h();
            o oVar = this.f337494d;
            z0 z0VarB = o.b(oVar, strH);
            z0 z0VarB2 = o.b(oVar, rVar.f337516e.h());
            enumMap.put((EnumMap) rVar, (r) z0VarB2);
            map.put(z0VarB, z0VarB2);
            map2.put(z0VarB2, z0VarB);
        }
        return new n(enumMap, map, map2, null);
    }
}
