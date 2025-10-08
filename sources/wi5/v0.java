package wi5;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes14.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x0 f392439d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(x0 x0Var) {
        super(0);
        this.f392439d = x0Var;
    }

    @Override // di5.a
    public Object invoke() {
        x0 x0Var = this.f392439d;
        t0 t0Var = x0Var.f392447m;
        if (t0Var == null) {
            StringBuilder sb6 = new StringBuilder("Dependencies of module ");
            String str = x0Var.getName().f356877d;
            kotlin.jvm.internal.o.f(str, "toString(...)");
            sb6.append(str);
            sb6.append(" were not set before querying module content");
            throw new AssertionError(sb6.toString());
        }
        x0Var.i0();
        List list = ((u0) t0Var).f392432a;
        list.contains(x0Var);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((x0) it.next()).getClass();
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            ti5.e1 e1Var = ((x0) it5.next()).f392448n;
            kotlin.jvm.internal.o.d(e1Var);
            arrayList.add(e1Var);
        }
        return new u(arrayList, "CompositeProvider@ModuleDescriptor for " + x0Var.getName());
    }
}
