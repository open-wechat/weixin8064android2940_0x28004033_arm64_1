package com.tencent.mm.plugin.finder.live.ui.at;

import com.tencent.mm.storage.d3;
import java.util.ArrayList;
import zk5.k0;

/* loaded from: classes.dex */
public final class a extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f109347d;

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        ArrayList arrayList = this.f109347d;
        if (arrayList != null) {
            int size = arrayList.size();
            int i16 = request.f335199b;
            if (i16 < size) {
                int size2 = arrayList.size();
                int i17 = request.f335200c;
                int size3 = size2 > i16 + i17 ? i17 + i16 : arrayList.size();
                while (i16 < size3) {
                    Object obj = arrayList.get(i16);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    if (kotlin.jvm.internal.o.b((String) obj, "notify@all")) {
                        ArrayList arrayList2 = dVar.f335204c;
                        d3 d3Var = new d3();
                        d3Var.c2("notify@all");
                        arrayList2.add(new com.tencent.mm.plugin.finder.ui.at.s(-1, d3Var, 1));
                    }
                    i16++;
                }
            }
        }
        k0Var.g(dVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    @Override // qb3.f
    public int getPriority() {
        return 0;
    }

    @Override // qb3.f
    public void onCreate() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("notify@all");
        this.f109347d = arrayList;
    }
}
