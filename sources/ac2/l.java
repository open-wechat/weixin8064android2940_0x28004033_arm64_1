package ac2;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.o;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f2427a = new l();

    /* renamed from: b, reason: collision with root package name */
    public static Set f2428b = new LinkedHashSet();

    public final JSONArray a() {
        JSONArray jSONArray = new JSONArray();
        Iterator it = f2428b.iterator();
        while (it.hasNext()) {
            jSONArray.put(((a) it.next()).ordinal());
        }
        return jSONArray;
    }

    public final void b(a action) {
        o.g(action, "action");
        f2428b.add(action);
    }
}
