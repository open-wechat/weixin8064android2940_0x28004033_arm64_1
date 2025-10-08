package m45;

import android.content.Intent;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f302604a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f302605b = new LinkedHashMap();

    public final void a(Intent intent) {
        o.g(intent, "intent");
        Map mapB = b(intent);
        if (mapB == null || !mapB.isEmpty()) {
            return;
        }
        f302605b.remove(Integer.valueOf(intent.getIntExtra("KEY_PUT_OBJECT_MAP_ID", 0)));
    }

    public final Map b(Intent intent) {
        if (!intent.hasExtra("KEY_PUT_OBJECT_MAP_ID")) {
            return null;
        }
        int intExtra = intent.getIntExtra("KEY_PUT_OBJECT_MAP_ID", 0);
        return (Map) ((LinkedHashMap) f302605b).get(Integer.valueOf(intExtra));
    }
}
