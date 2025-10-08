package bz;

import android.app.Activity;
import java.util.WeakHashMap;
import kotlin.jvm.internal.o;
import oh5.n;

/* loaded from: classes12.dex */
public final class f {
    public f(kotlin.jvm.internal.i iVar) {
    }

    public final h a(Activity activity) {
        o.g(activity, "activity");
        oh5.g gVar = h.f18671c;
        if (!((WeakHashMap) ((n) gVar).getValue()).containsKey(activity)) {
            ((WeakHashMap) ((n) gVar).getValue()).put(activity, new h());
        }
        Object obj = ((WeakHashMap) ((n) gVar).getValue()).get(activity);
        o.d(obj);
        return (h) obj;
    }
}
