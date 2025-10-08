package hk5;

import gk5.i0;
import gk5.p;
import gk5.q;
import gk5.r;
import gk5.u;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import jk5.c0;
import kotlin.jvm.internal.o;
import ph5.d0;
import ph5.p0;
import qi5.x;
import ti5.c1;
import ti5.e1;
import ti5.h1;
import ti5.v0;

/* loaded from: classes14.dex */
public final class c implements qi5.c {

    /* renamed from: b, reason: collision with root package name */
    public final f f262451b = new f();

    public e1 a(c0 storageManager, v0 builtInsModule, Iterable classDescriptorFactories, vi5.f platformDependentDeclarationFilter, vi5.b additionalClassPartsProvider, boolean z16) {
        o.g(storageManager, "storageManager");
        o.g(builtInsModule, "builtInsModule");
        o.g(classDescriptorFactories, "classDescriptorFactories");
        o.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        o.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        Set<sj5.c> packageFqNames = x.f337571p;
        b bVar = new b(this.f262451b);
        o.g(packageFqNames, "packageFqNames");
        ArrayList arrayList = new ArrayList(d0.q(packageFqNames, 10));
        for (sj5.c cVar : packageFqNames) {
            String strA = a.f262450q.a(cVar);
            InputStream inputStream = (InputStream) bVar.invoke(strA);
            if (inputStream == null) {
                throw new IllegalStateException("Resource not found in classpath: " + strA);
            }
            arrayList.add(e.f262452s.a(cVar, storageManager, builtInsModule, inputStream, z16));
        }
        h1 h1Var = new h1(arrayList);
        c1 c1Var = new c1(storageManager, builtInsModule);
        r rVar = r.f248031a;
        u uVar = new u(h1Var);
        a aVar = a.f262450q;
        gk5.e eVar = new gk5.e(builtInsModule, c1Var, aVar);
        i0 i0Var = i0.f247972a;
        gk5.c0 c0Var = gk5.c0.f247947a;
        bj5.b bVar2 = bj5.b.f16550a;
        gk5.d0 d0Var = gk5.d0.f247949a;
        int i16 = p.f248004a;
        q qVar = new q(storageManager, builtInsModule, rVar, uVar, eVar, h1Var, i0Var, c0Var, bVar2, d0Var, classDescriptorFactories, c1Var, gk5.o.f248000a, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.f230724a, null, new ck5.b(storageManager, p0.f327427d), null, null, 851968, null);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((e) it.next()).u0(qVar);
        }
        return h1Var;
    }
}
