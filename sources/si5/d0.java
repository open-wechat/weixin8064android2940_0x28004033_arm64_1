package si5;

import gk5.g0;
import gk5.i0;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import lj5.k0;
import ti5.c1;
import ti5.v0;

/* loaded from: classes14.dex */
public final class d0 extends gk5.b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(jk5.c0 storageManager, k0 finder, v0 moduleDescriptor, c1 notFoundClasses, vi5.b additionalClassPartsProvider, vi5.f platformDependentDeclarationFilter, gk5.s deserializationConfiguration, lk5.u kotlinTypeChecker, ck5.a samConversionResolver) {
        super(storageManager, finder, moduleDescriptor);
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(finder, "finder");
        kotlin.jvm.internal.o.g(moduleDescriptor, "moduleDescriptor");
        kotlin.jvm.internal.o.g(notFoundClasses, "notFoundClasses");
        kotlin.jvm.internal.o.g(additionalClassPartsProvider, "additionalClassPartsProvider");
        kotlin.jvm.internal.o.g(platformDependentDeclarationFilter, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.o.g(deserializationConfiguration, "deserializationConfiguration");
        kotlin.jvm.internal.o.g(kotlinTypeChecker, "kotlinTypeChecker");
        kotlin.jvm.internal.o.g(samConversionResolver, "samConversionResolver");
        gk5.u uVar = new gk5.u(this);
        hk5.a aVar = hk5.a.f262450q;
        gk5.e eVar = new gk5.e(moduleDescriptor, notFoundClasses, aVar);
        i0 i0Var = i0.f247972a;
        gk5.c0 c0Var = gk5.c0.f247947a;
        bj5.b bVar = bj5.b.f16550a;
        gk5.d0 d0Var = gk5.d0.f247949a;
        List listI = ph5.c0.i(new ri5.a(storageManager, moduleDescriptor), new i(storageManager, moduleDescriptor, null, 4, null));
        int i16 = gk5.p.f248004a;
        this.f247940d = new gk5.q(storageManager, moduleDescriptor, deserializationConfiguration, uVar, eVar, this, i0Var, c0Var, bVar, d0Var, listI, notFoundClasses, gk5.o.f248000a, additionalClassPartsProvider, platformDependentDeclarationFilter, aVar.f230724a, kotlinTypeChecker, samConversionResolver, null, g0.f247965a, 262144, null);
    }

    @Override // gk5.b
    public gk5.v d(sj5.c fqName) throws IOException {
        InputStream inputStreamA;
        kotlin.jvm.internal.o.g(fqName, "fqName");
        yi5.h hVar = (yi5.h) this.f247938b;
        hVar.getClass();
        if (fqName.h(qi5.x.f337565j)) {
            inputStreamA = hVar.f437115b.a(hk5.a.f262450q.a(fqName));
        } else {
            inputStreamA = null;
        }
        if (inputStreamA != null) {
            return hk5.e.f262452s.a(fqName, this.f247937a, this.f247939c, inputStreamA, false);
        }
        return null;
    }
}
