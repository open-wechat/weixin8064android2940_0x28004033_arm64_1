package wm4;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public final class r2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r2 f393914d = new r2();

    public r2() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Map.Entry it = (Map.Entry) obj;
        kotlin.jvm.internal.o.g(it, "it");
        StringBuilder sb6 = new StringBuilder("\n");
        sb6.append((String) it.getKey());
        sb6.append(": \n ");
        Set setEntrySet = ((HashMap) it.getValue()).entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        sb6.append(ph5.n0.e0(setEntrySet, null, null, null, 0, null, q2.f393904d, 31, null));
        return sb6.toString();
    }
}
