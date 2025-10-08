package ci4;

import java.util.ArrayList;
import java.util.List;
import ph5.h0;
import ph5.n0;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final h f23921a;

    public k(h adapter) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        this.f23921a = adapter;
    }

    public final List a() {
        List<j> listA = this.f23921a.a();
        ArrayList arrayList = new ArrayList();
        for (j jVar : listA) {
            h0.u(arrayList, n0.I0(jVar.getItems(), jVar.a()));
        }
        return arrayList;
    }
}
