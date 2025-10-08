package mw0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.h0;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class l {

    /* renamed from: a */
    public static final l f307374a = new l();

    /* renamed from: b */
    public static final Map f307375b = new LinkedHashMap();

    public final i a(String name) {
        o.g(name, "name");
        h0 h0Var = new h0();
        Object obj = ((LinkedHashMap) f307375b).get(name);
        h0Var.f292782d = obj;
        if (obj == null) {
            zq.g.c(e.class, name, new k(h0Var));
        }
        return (i) h0Var.f292782d;
    }
}
