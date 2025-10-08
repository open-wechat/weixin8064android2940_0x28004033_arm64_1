package oy0;

import kotlin.jvm.internal.o;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public abstract class f {

    /* renamed from: a */
    public static final e f323081a = new e(null);

    public static final boolean a(Object obj, Object obj2) {
        return f323081a.a(obj, obj2);
    }

    public static final void b(JSONObject obj, String key, Object obj2) {
        e eVar = f323081a;
        o.g(obj, "obj");
        o.g(key, "key");
        eVar.d(obj, key, obj2, false);
    }
}
