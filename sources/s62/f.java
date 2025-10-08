package s62;

import java.util.LinkedList;
import kotlinx.coroutines.p1;
import md2.k4;
import md2.t2;
import qb2.nc;

/* loaded from: classes3.dex */
public final class f extends r62.s {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
    }

    @Override // r62.s
    public void d(LinkedList msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            aj0.c.e(k0Var, aj0.b.f3786n3, null, 2, null);
        }
        if (k4.f304092a.A1()) {
            return;
        }
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), p1.f293216c, null, new t2(null), 2, null);
    }

    @Override // r62.s
    public int[] g() {
        return new int[]{20041};
    }
}
