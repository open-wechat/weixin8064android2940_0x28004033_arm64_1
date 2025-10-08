package n11;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.UUID;
import kotlinx.coroutines.p1;
import rg0.j1;
import wq4.d37;
import wq4.s27;

/* loaded from: classes4.dex */
public final class i extends a {
    @Override // n11.a
    public Object b(String str, String str2, Object obj) {
        d37 d37Var = (d37) obj;
        LinkedList linkedList = new LinkedList();
        if (!(!(str2 == null || str2.length() == 0))) {
            str2 = null;
        }
        if (str2 != null) {
            linkedList.add(str2);
        }
        LinkedList linkedList2 = d37Var != null ? d37Var.f397052f : null;
        if (!(true ^ (linkedList2 == null || linkedList2.isEmpty()))) {
            linkedList2 = null;
        }
        if (linkedList2 != null) {
            linkedList.addAll(linkedList2);
        }
        if (linkedList.isEmpty()) {
            return Boolean.FALSE;
        }
        kotlin.jvm.internal.o.d(d37Var);
        boolean z16 = d37Var.f397051e;
        UUID uuidRandomUUID = UUID.randomUUID();
        StringBuilder sb6 = new StringBuilder("doSyncJsApiControlBytes with appId:");
        String string = Arrays.toString(linkedList.toArray(new String[0]));
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        sb6.append(", forceUpdate:");
        sb6.append(z16);
        sb6.append(", requestId:");
        sb6.append(uuidRandomUUID);
        m2.j("MicroMsg.AppBrand.CmdGetJsApiControlBytes", sb6.toString(), null);
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            kotlinx.coroutines.l.d(lifecycleScope, p1.f293216c, null, new h(z16, linkedList, uuidRandomUUID, null), 2, null);
        }
        return Boolean.TRUE;
    }

    @Override // n11.a
    public s27 d(Object obj) {
        d37 d37Var = (d37) obj;
        if (d37Var != null) {
            return d37Var.f397050d;
        }
        return null;
    }

    @Override // n11.a
    public String e() {
        return "CmdGetJsApiControlBytes";
    }
}
