package qi5;

import java.util.Set;
import ph5.n0;

/* loaded from: classes14.dex */
public abstract class f {
    public static final boolean a(e eVar, ti5.g classDescriptor) {
        kotlin.jvm.internal.o.g(eVar, "<this>");
        kotlin.jvm.internal.o.g(classDescriptor, "classDescriptor");
        if (wj5.i.m(classDescriptor)) {
            Set set = e.f337490b;
            sj5.b bVarF = ak5.f.f(classDescriptor);
            if (n0.M(set, bVarF != null ? bVarF.g() : null)) {
                return true;
            }
        }
        return false;
    }
}
