package n11;

import android.util.Log;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentSkipListSet;
import rd5.t0;

/* loaded from: classes8.dex */
public final class e0 extends com.tencent.mm.plugin.appbrand.utils.c implements z {

    /* renamed from: g, reason: collision with root package name */
    public static final e0 f308165g = new e0();

    /* renamed from: h, reason: collision with root package name */
    public static final ConcurrentSkipListSet f308166h = new ConcurrentSkipListSet();

    public e0() {
        super(1);
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c
    public void d() {
        m2.j("MicroMsg.AppBrand.GetCodeRetryQueueNewImpl", "onQueueDrained", null);
        f308166h.clear();
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.c
    public void e(com.tencent.mm.plugin.appbrand.utils.a task, di5.a onEnd) {
        kotlin.jvm.internal.o.g(task, "task");
        kotlin.jvm.internal.o.g(onEnd, "onEnd");
        if (task instanceof a0) {
            m2.j("MicroMsg.AppBrand.GetCodeRetryQueueNewImpl", "runTask CheckCmdAndSubmitTask", null);
            ((a0) task).f308152d = onEnd;
            ((t0) t0.f344539d).p((Runnable) task);
            return;
        }
        if (task instanceof d0) {
            StringBuilder sb6 = new StringBuilder("runTask RunCmdTask(");
            d0 d0Var = (d0) task;
            sb6.append(d0Var.f308162d);
            sb6.append(')');
            m2.j("MicroMsg.AppBrand.GetCodeRetryQueueNewImpl", sb6.toString(), null);
            d0Var.f308164f = onEnd;
            ((t0) t0.f344539d).p((Runnable) task);
        }
    }

    @Override // n11.z
    public void h() {
        this.f85158e.clear();
        f308166h.clear();
        x._INSTANCE.h();
    }

    @Override // n11.z
    public void j() {
        m2.j("MicroMsg.AppBrand.GetCodeRetryQueueNewImpl", "triggerRetry stack:" + Log.getStackTraceString(new Throwable()), null);
        a(new a0());
    }

    @Override // n11.z
    public boolean k(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return f308166h.contains(str);
    }
}
