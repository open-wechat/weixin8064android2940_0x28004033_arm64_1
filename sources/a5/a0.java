package a5;

import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* loaded from: classes11.dex */
public final class a0 implements a {
    @Override // a5.a
    public void a(n item) {
        kotlin.jvm.internal.o.g(item, "item");
    }

    @Override // a5.a
    public Collection getItems() {
        List listEmptyList = Collections.emptyList();
        kotlin.jvm.internal.o.f(listEmptyList, "Collections.emptyList()");
        return listEmptyList;
    }

    @Override // a5.a
    public boolean isEmpty() {
        return getItems().isEmpty();
    }
}
