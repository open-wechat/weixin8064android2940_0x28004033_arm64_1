package m45;

import android.content.Intent;
import gp3.j;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Random;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public abstract class d {
    public static final Object a(Intent intent, String key) {
        o.g(intent, "<this>");
        o.g(key, "key");
        Map mapB = c.f302604a.b(intent);
        e eVar = mapB != null ? (e) mapB.get(key) : null;
        if (eVar != null) {
            eVar.f302609d.a(eVar);
        }
        if (eVar != null) {
            return eVar.f302608c;
        }
        return null;
    }

    public static final Intent b(Intent intent, String key, Object obj, g removeObjStrategy) {
        int intExtra;
        o.g(intent, "<this>");
        o.g(key, "key");
        o.g(obj, "obj");
        o.g(removeObjStrategy, "removeObjStrategy");
        c cVar = c.f302604a;
        e eVar = new e(intent, key, obj, removeObjStrategy);
        if (intent.hasExtra("KEY_PUT_OBJECT_MAP_ID")) {
            intExtra = intent.getIntExtra("KEY_PUT_OBJECT_MAP_ID", 0);
        } else {
            int iNextInt = new Random().nextInt();
            intent.putExtra("KEY_PUT_OBJECT_MAP_ID", iNextInt);
            intExtra = iNextInt;
        }
        Map map = c.f302605b;
        Map linkedHashMap = (Map) ((LinkedHashMap) map).get(Integer.valueOf(intExtra));
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap();
            map.put(Integer.valueOf(intExtra), linkedHashMap);
        }
        linkedHashMap.put(key, eVar);
        removeObjStrategy.b(eVar);
        return intent;
    }

    public static final void c(Intent intent, j params) {
        o.g(intent, "<this>");
        o.g(params, "params");
        intent.putExtra("intent_params_".concat(params.getClass().getSimpleName()), params.toXml());
    }
}
