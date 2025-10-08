package x61;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class j extends g {

    /* renamed from: a */
    public static final oh5.g f420944a = oh5.h.a(h.f420940d);

    /* renamed from: b */
    public static final oh5.g f420945b = oh5.h.a(i.f420942d);

    @Override // x61.g
    /* renamed from: b */
    public Map a(String type, com.tencent.mm.plugin.appbrand.y component) {
        HashMap map;
        Map mapA;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(component, "component");
        Iterator it = ((List) ((oh5.n) f420944a).getValue()).iterator();
        do {
            map = null;
            if (!it.hasNext()) {
                s1 s1Var = (s1) ((Map) ((oh5.n) f420945b).getValue()).get(type);
                if (s1Var == null || (mapA = s1Var.a(type, component)) == null) {
                    return null;
                }
                return mapA;
            }
            t1 t1Var = (t1) it.next();
            t1Var.getClass();
            m2.j("MicroMsg.AppBrand.GetSystemInfoNewLU", "get#PartOfGetSystemInfo_TypeSpecificInfo, type: ".concat(type), null);
            di5.p pVar = (di5.p) t1Var.b().get(type);
            if (pVar != null) {
                Context f139119d = component.getF139119d();
                HashMap map2 = new HashMap();
                pVar.invoke(f139119d, map2);
                map = map2;
            }
        } while (map == null);
        return map;
    }
}
