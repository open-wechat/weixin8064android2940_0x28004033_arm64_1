package u2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final g0 f369019d = new g0();

    public g0() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        List list = (List) obj;
        List childValue = (List) obj2;
        kotlin.jvm.internal.o.g(childValue, "childValue");
        if (list == null) {
            return childValue;
        }
        List listT0 = ph5.n0.T0(list);
        ((ArrayList) listT0).addAll(childValue);
        return listT0;
    }
}
