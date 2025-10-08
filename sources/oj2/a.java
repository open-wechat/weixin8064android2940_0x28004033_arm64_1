package oj2;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Map f320222a = new LinkedHashMap();

    public final void a(Object obj, Set handlers) {
        o.g(handlers, "handlers");
        Iterator it = handlers.iterator();
        while (it.hasNext()) {
            b handler = (b) it.next();
            o.g(handler, "handler");
            m2.j("Finder.ProfileUiStyleConfig", "groupName:" + obj + " handler:" + handler, null);
            Map map = this.f320222a;
            if (map.containsKey(obj)) {
                Set set = (Set) ((LinkedHashMap) map).get(obj);
                if (set != null) {
                    set.add(handler);
                }
            } else {
                HashSet hashSet = new HashSet();
                hashSet.add(handler);
                map.put(obj, hashSet);
            }
        }
    }
}
