package qk5;

import java.util.List;
import ti5.l2;
import wi5.s1;

/* loaded from: classes14.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public static final d0 f337788d = new d0();

    public d0() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ti5.n0 $receiver = (ti5.n0) obj;
        kotlin.jvm.internal.o.g($receiver, "$this$$receiver");
        List listV = $receiver.V();
        kotlin.jvm.internal.o.f(listV, "getValueParameters(...)");
        l2 l2Var = (l2) ph5.n0.i0(listV);
        boolean z16 = false;
        if (l2Var != null) {
            if (!ak5.f.a(l2Var) && ((s1) l2Var).f392421p == null) {
                z16 = true;
            }
        }
        List list = g0.f337796a;
        if (z16) {
            return null;
        }
        return "last parameter should not have a default value or be a vararg";
    }
}
