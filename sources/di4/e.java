package di4;

import java.util.ArrayList;
import java.util.List;
import ph5.n0;

/* loaded from: classes9.dex */
public final class e implements ci4.j {

    /* renamed from: a, reason: collision with root package name */
    public final fi4.a f211747a;

    public e(fi4.a data) {
        kotlin.jvm.internal.o.g(data, "data");
        this.f211747a = data;
    }

    @Override // ci4.j
    public int a() {
        return Math.min(((ArrayList) getItems()).size(), 1);
    }

    @Override // ci4.j
    public List getItems() {
        ArrayList arrayList = new ArrayList();
        fi4.a aVar = this.f211747a;
        if (((fi4.b) n0.X(((ki4.a) aVar).f290345a)) != null) {
            arrayList.add(new i(aVar));
        }
        return arrayList;
    }
}
