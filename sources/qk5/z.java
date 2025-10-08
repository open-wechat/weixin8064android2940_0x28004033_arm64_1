package qk5;

import java.util.List;
import ti5.l2;
import wi5.s1;

/* loaded from: classes14.dex */
public final class z implements i {

    /* renamed from: a, reason: collision with root package name */
    public static final z f337850a = new z();

    @Override // qk5.i
    public boolean a(ti5.n0 functionDescriptor) {
        kotlin.jvm.internal.o.g(functionDescriptor, "functionDescriptor");
        List<l2> listV = functionDescriptor.V();
        kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
        if (listV.isEmpty()) {
            return true;
        }
        for (l2 l2Var : listV) {
            kotlin.jvm.internal.o.d(l2Var);
            if (!(!ak5.f.a(l2Var) && ((s1) l2Var).f392421p == null)) {
                return false;
            }
        }
        return true;
    }

    @Override // qk5.i
    public String b(ti5.n0 n0Var) {
        return h.a(this, n0Var);
    }

    @Override // qk5.i
    public String getDescription() {
        return "should not have varargs or parameters with default values";
    }
}
