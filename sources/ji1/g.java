package ji1;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import rd5.t0;
import rd5.u0;

/* loaded from: classes13.dex */
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BallInfo f280178d;

    public g(BallInfo ballInfo) {
        this.f280178d = ballInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BallInfo ballInfo = this.f280178d;
        boolean z16 = ballInfo.f87644q.f87669d;
        i.a();
        BallInfo.BallCollapseInfo ballCollapseInfo = ballInfo.f87644q;
        if (!ballCollapseInfo.f87669d || ballCollapseInfo.f87670e <= 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        m2.j("MicroMsg.FloatBallCollapseHelper", "checkAutoCollapseWhenAdded taskId: " + jCurrentTimeMillis, null);
        u0 u0Var = t0.f344539d;
        f fVar = new f(jCurrentTimeMillis);
        long j16 = ballInfo.f87644q.f87670e;
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        de5.c cVarZ = t0Var.z(fVar, j16, false);
        kotlin.jvm.internal.o.d(cVarZ);
        i.f280182a = new d(jCurrentTimeMillis, cVarZ);
    }
}
