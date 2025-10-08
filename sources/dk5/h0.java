package dk5;

import java.util.ArrayList;
import java.util.Collection;
import ph5.n0;

/* loaded from: classes14.dex */
public final class h0 extends a {

    /* renamed from: c */
    public static final d0 f212224c = new d0(null);

    /* renamed from: b */
    public final s f212225b;

    public h0(String str, s sVar, kotlin.jvm.internal.i iVar) {
        this.f212225b = sVar;
    }

    @Override // dk5.a, dk5.s
    public Collection d(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return wj5.b0.a(super.d(name, location), f0.f212220d);
    }

    @Override // dk5.a, dk5.s
    public Collection e(sj5.g name, bj5.a location) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(location, "location");
        return wj5.b0.a(super.e(name, location), g0.f212223d);
    }

    @Override // dk5.a, dk5.w
    public Collection f(i kindFilter, di5.l nameFilter) {
        kotlin.jvm.internal.o.g(kindFilter, "kindFilter");
        kotlin.jvm.internal.o.g(nameFilter, "nameFilter");
        Collection collectionF = super.f(kindFilter, nameFilter);
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : collectionF) {
            if (((ti5.m) obj) instanceof ti5.b) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return n0.r0(wj5.b0.a(arrayList, e0.f212219d), arrayList2);
    }

    @Override // dk5.a
    public s i() {
        return this.f212225b;
    }
}
