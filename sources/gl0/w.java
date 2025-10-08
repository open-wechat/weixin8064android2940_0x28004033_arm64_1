package gl0;

import com.tencent.mm.app.f6;
import com.tencent.mm.app.g6;

/* loaded from: classes11.dex */
public final class w extends sg0.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t0 f254239d;

    public w(t0 t0Var) {
        this.f254239d = t0Var;
    }

    @Override // sg0.t
    public void b() {
        long jD = g6.INSTANCE.d(f6.UNTIL_INVOKE_KERNEL_EXTENSION_END);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "load kernelStartUpCostMs: " + jD, null);
        this.f254239d.i().collectStartUpCost(jD);
    }
}
