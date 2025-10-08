package com.tencent.mm.plugin.finder.ui.at;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.w1;
import rg0.j1;
import zk5.k0;

/* loaded from: classes.dex */
public final class x extends qb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final y2 f121248d;

    /* renamed from: e, reason: collision with root package name */
    public ArrayList f121249e;

    public x(y2 storageKey) {
        kotlin.jvm.internal.o.g(storageKey, "storageKey");
        this.f121248d = storageKey;
    }

    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        qb3.d dVar = new qb3.d(request);
        k0 k0Var = new k0();
        ArrayList arrayList = this.f121249e;
        if (arrayList != null) {
            int size = arrayList.size();
            int i16 = request.f335199b;
            if (i16 < size) {
                int size2 = arrayList.size();
                int i17 = request.f335200c;
                int size3 = size2 > i16 + i17 ? i17 + i16 : arrayList.size();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = this.f121249e;
                if (arrayList3 != null) {
                    while (i16 < size3) {
                        arrayList2.add(arrayList3.get(i16));
                        i16++;
                    }
                    for (d3 d3Var : zu4.e.f447591a.f(arrayList3)) {
                        if (((int) d3Var.f61774x2) != 0) {
                            ArrayList arrayList4 = dVar.f335204c;
                            s sVar = new s(-1, d3Var, 0);
                            String string = a3.f181960a.getString(R.string.clm);
                            kotlin.jvm.internal.o.f(string, "getString(...)");
                            sVar.f121240n = string;
                            arrayList4.add(sVar);
                        }
                    }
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
        ArrayList arrayList;
        this.f121249e = new ArrayList();
        z zVar = z.f121252a;
        y2 key = this.f121248d;
        kotlin.jvm.internal.o.g(key, "key");
        Object objM = j1.u().d().m(key, "");
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.String");
        boolean z16 = x8.f182599a;
        List listA = zVar.a((String) objM);
        String strS = w1.s();
        Iterator it = ((ArrayList) listA).iterator();
        while (it.hasNext()) {
            y yVar = (y) it.next();
            if (!kotlin.jvm.internal.o.b(yVar.f121250a, strS) && (arrayList = this.f121249e) != null) {
                arrayList.add(yVar.f121250a);
            }
        }
    }
}
