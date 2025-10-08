package q23;

import android.os.SystemClock;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$TimeCostScene;
import com.tencent.mm.sdk.platformtools.x8;
import fk.j1;
import fk.k1;

/* loaded from: classes8.dex */
public final class x0 implements j1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b1 f332655a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f332656b;

    public x0(b1 b1Var, long j16) {
        this.f332655a = b1Var;
        this.f332656b = j16;
    }

    @Override // fk.j1
    public final void a(String str, k1 k1Var) {
        b1 b1Var = this.f332655a;
        MBBuildConfig mBBuildConfig = b1Var.f332561i;
        if (mBBuildConfig == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        if (mBBuildConfig.f139129f.length() > 0) {
            y33.j jVar = y33.j.f429387e;
            MBBuildConfig mBBuildConfig2 = b1Var.f332561i;
            if (mBBuildConfig2 == null) {
                kotlin.jvm.internal.o.o("config");
                throw null;
            }
            String str2 = mBBuildConfig2.f139129f;
            String str3 = b1Var.A;
            IMagicBrushMonitor$TimeCostScene iMagicBrushMonitor$TimeCostScene = IMagicBrushMonitor$TimeCostScene.MAIN;
            boolean z16 = x8.f182599a;
            y33.i.H9(jVar, str2, str3, iMagicBrushMonitor$TimeCostScene, SystemClock.elapsedRealtime() - this.f332656b, null, 0.0f, 48, null);
        }
        b1Var.K();
    }
}
