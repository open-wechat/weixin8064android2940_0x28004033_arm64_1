package s01;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.unit_rc.Executor;
import rd5.t0;

/* loaded from: classes5.dex */
public final class o implements Executor {
    @Override // com.tencent.unit_rc.Executor
    public void execute(Runnable runnable) {
        kotlin.jvm.internal.o.g(runnable, "runnable");
        m2.j("MicroMsg.URInit", "execute", null);
        ((t0) t0.f344539d).g(runnable);
    }
}
