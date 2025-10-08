package ji1;

import com.tencent.mm.plugin.ball.ui.q0;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f280176d;

    public f(long j16) {
        this.f280176d = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m2.j("MicroMsg.FloatBallCollapseHelper", "checkAutoCollapseWhenAdded run autoCollapseTask taskId: " + this.f280176d, null);
        q0 q0VarE = q0.e();
        q0VarE.getClass();
        ah0.v.W(new com.tencent.mm.plugin.ball.ui.i0(q0VarE, 3));
        ((t0) t0.f344539d).h(new e(this.f280176d), "MicroMsg.FloatBallCollapseHelper");
    }
}
