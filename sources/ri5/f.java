package ri5;

import java.util.List;
import jk5.c0;
import ph5.b0;
import ph5.p0;

/* loaded from: classes14.dex */
public final class f extends dk5.l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(c0 storageManager, c containingClass) {
        super(storageManager, containingClass);
        kotlin.jvm.internal.o.g(storageManager, "storageManager");
        kotlin.jvm.internal.o.g(containingClass, "containingClass");
    }

    @Override // dk5.l
    public List h() {
        ti5.g gVar = this.f212249b;
        kotlin.jvm.internal.o.e(gVar, "null cannot be cast to non-null type org.jetbrains.kotlin.builtins.functions.FunctionClassDescriptor");
        i iVar = i.f346427c;
        m mVar = ((c) gVar).f346420m;
        boolean zB = kotlin.jvm.internal.o.b(mVar, iVar);
        g gVar2 = h.K;
        return zB ? b0.c(gVar2.a((c) gVar, false)) : kotlin.jvm.internal.o.b(mVar, l.f346430c) ? b0.c(gVar2.a((c) gVar, true)) : p0.f327427d;
    }
}
