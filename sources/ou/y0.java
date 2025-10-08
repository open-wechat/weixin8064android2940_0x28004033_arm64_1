package ou;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;

/* loaded from: classes8.dex */
public final class y0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ a1 f322458d;

    /* renamed from: e */
    public final /* synthetic */ MBBuildConfig f322459e;

    public y0(a1 a1Var, MBBuildConfig mBBuildConfig) {
        this.f322458d = a1Var;
        this.f322459e = mBBuildConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MBBuildConfig mBBuildConfig = this.f322459e;
        a1 a1Var = this.f322458d;
        a1Var.f0(mBBuildConfig);
        a1Var.g0();
    }
}
