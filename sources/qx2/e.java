package qx2;

import android.os.Bundle;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public abstract class e {
    public static final Bundle a(f... pairs) {
        o.g(pairs, "pairs");
        Bundle bundle = new Bundle();
        for (f fVar : pairs) {
            fVar.getClass();
            fVar.f340870a.invoke(bundle);
        }
        return bundle;
    }

    public static final f b(String str, String value) {
        o.g(str, "<this>");
        o.g(value, "value");
        return new f(new d(str, value));
    }

    public static final void c(Bundle bundle, String key, int i16) {
        o.g(bundle, "<this>");
        o.g(key, "key");
        bundle.putInt(key, i16);
    }

    public static final void d(Bundle bundle, String key, String value) {
        o.g(bundle, "<this>");
        o.g(key, "key");
        o.g(value, "value");
        bundle.putString(key, value);
    }
}
