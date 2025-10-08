package ho1;

import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class g2 implements s53.a0 {
    @Override // s53.a0
    public void T0(s53.e0 e0Var, s53.d0 notify) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(notify, "notify");
        if (vs4.c.f385908d || (arrayList = notify.f351946c) == null || arrayList.isEmpty()) {
            return;
        }
        Iterator it = arrayList.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            i8 i8Var = (i8) it.next();
            if (i8Var != null && i8Var.getMsgId() != 0) {
                vl1.x xVar = vl1.x.f384279a;
                if (vl1.a0.f384209a.get(Integer.valueOf(i8Var.getType())) != null) {
                    z16 = true;
                }
                xVar.p(i8Var.getMsgId());
            }
        }
        if (z16) {
            j0 j0Var = k0.f263672p;
        }
    }
}
