package c70;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class o3 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f19869a = oh5.h.a(n3.f19863d);

    public final synchronized boolean a(o3 result) {
        List listB;
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(result, "result");
        listB = b();
        List listB2 = result.b();
        arrayList = new ArrayList();
        for (Object obj : listB2) {
            if (!b().contains((oh5.o) obj)) {
                arrayList.add(obj);
            }
        }
        return listB.addAll(arrayList);
    }

    public final List b() {
        return (List) ((oh5.n) this.f19869a).getValue();
    }
}
