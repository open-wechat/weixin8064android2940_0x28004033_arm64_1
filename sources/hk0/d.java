package hk0;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import lf0.g;
import ue.f;

/* loaded from: classes6.dex */
public interface d {
    default String a() {
        HashMap map = new HashMap();
        map.put("event", getName());
        map.put("param", b());
        f.d(map);
        String string = new g(map).toString();
        o.f(string, "toString(...)");
        return string;
    }

    Map b();

    String getName();
}
