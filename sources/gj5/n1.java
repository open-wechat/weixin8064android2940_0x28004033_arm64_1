package gj5;

import java.util.Collection;
import java.util.List;
import ti5.r1;

/* loaded from: classes14.dex */
public abstract class n1 extends f1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(fj5.l c16) {
        super(c16, null);
        kotlin.jvm.internal.o.g(c16, "c");
    }

    @Override // gj5.f1
    public void n(sj5.g name, Collection result) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(result, "result");
    }

    @Override // gj5.f1
    public r1 p() {
        return null;
    }

    @Override // gj5.f1
    public r0 s(jj5.q method, List methodTypeParameters, kk5.o0 returnType, List valueParameters) {
        kotlin.jvm.internal.o.g(method, "method");
        kotlin.jvm.internal.o.g(methodTypeParameters, "methodTypeParameters");
        kotlin.jvm.internal.o.g(returnType, "returnType");
        kotlin.jvm.internal.o.g(valueParameters, "valueParameters");
        return new r0(returnType, null, valueParameters, methodTypeParameters, false, ph5.p0.f327427d);
    }
}
