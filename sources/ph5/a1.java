package ph5;

import java.util.Map;

/* loaded from: classes7.dex */
public abstract class a1 {
    public static final Map a(Map map, di5.l defaultValue) {
        kotlin.jvm.internal.o.g(map, "<this>");
        kotlin.jvm.internal.o.g(defaultValue, "defaultValue");
        return map instanceof g1 ? a(((h1) ((g1) map)).f327405d, defaultValue) : new h1(map, defaultValue);
    }
}
