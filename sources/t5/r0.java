package t5;

import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public abstract class r0 {
    public final j0 a(t0 t0Var) {
        List listSingletonList = Collections.singletonList(t0Var);
        u5.w wVar = (u5.w) this;
        if (listSingletonList.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new u5.h(wVar, null, n.KEEP, listSingletonList, null).a();
    }
}
