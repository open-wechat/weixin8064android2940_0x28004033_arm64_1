package p23;

import android.os.SystemClock;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.e4;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$TimeCostScene;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f323861d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MBBuildConfig f323862e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(r0 r0Var, MBBuildConfig mBBuildConfig) {
        super(0);
        this.f323861d = r0Var;
        this.f323862e = mBBuildConfig;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var = this.f323861d;
        boolean zA = b43.h0.a(r0Var.f323893n, 1);
        String str = r0Var.f323899t;
        if (zA) {
            m2.s(str, "setup in wrong status " + r0Var.f323893n + " , discard event", null);
        } else {
            y33.n nVar = r0Var.f323897r;
            if (nVar != null) {
                boolean z16 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                nVar.f429397d = jElapsedRealtime;
                y33.i.H9(y33.j.f429387e, nVar.f429395b, nVar.f429394a, IMagicBrushMonitor$TimeCostScene.BIND_SERVICE, jElapsedRealtime - nVar.f429396c, null, 0.0f, 48, null);
            }
            y33.n nVar2 = r0Var.f323897r;
            if (nVar2 != null) {
                boolean z17 = x8.f182599a;
                nVar2.f429398e = SystemClock.elapsedRealtime();
            }
            MBBuildConfig mBBuildConfig = this.f323862e;
            r0Var.f323885f = mBBuildConfig;
            r0Var.f323895p = true;
            StringBuilder sb6 = new StringBuilder("setup, has service?");
            sb6.append(r0Var.f323900u != null);
            m2.o(str, sb6.toString(), new Object[0]);
            e4 e4Var = r0Var.f323900u;
            if (e4Var != null) {
                e4Var.P3(r0Var.f323881b, mBBuildConfig);
            }
        }
        return oh5.f0.f319900a;
    }
}
