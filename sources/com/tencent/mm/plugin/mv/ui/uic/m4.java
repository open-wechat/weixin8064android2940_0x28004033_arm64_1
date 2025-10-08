package com.tencent.mm.plugin.mv.ui.uic;

import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class m4 extends qb3.a {
    @Override // qb3.a, qb3.f
    /* renamed from: c */
    public kotlinx.coroutines.flow.j a(us4.i scope, qb3.c request) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(request, "request");
        zk5.k0 k0Var = new zk5.k0();
        qb3.d dVar = new qb3.d(request);
        ArrayList arrayList = dVar.f335204c;
        ya3.c cVar = new ya3.c("", 0, System.currentTimeMillis() * 2, -1);
        cVar.f433462n = R.drawable.ard;
        arrayList.add(cVar);
        k0Var.g(dVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }
}
