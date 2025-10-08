package ph5;

import java.util.Collections;
import java.util.List;

/* loaded from: classes14.dex */
public abstract class b0 {
    public static final List a(List builder) {
        kotlin.jvm.internal.o.g(builder, "builder");
        qh5.e eVar = (qh5.e) builder;
        eVar.k();
        eVar.f337157f = true;
        return eVar.f337156e > 0 ? eVar : qh5.e.f337154g;
    }

    public static final List b() {
        return new qh5.e(10);
    }

    public static final List c(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        kotlin.jvm.internal.o.f(listSingletonList, "singletonList(...)");
        return listSingletonList;
    }
}
