package ou;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;

/* loaded from: classes8.dex */
public final class q0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s0 f322431d;

    /* renamed from: e */
    public final /* synthetic */ MBBuildConfig f322432e;

    public q0(s0 s0Var, MBBuildConfig mBBuildConfig) {
        this.f322431d = s0Var;
        this.f322432e = mBBuildConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MBBuildConfig mBBuildConfig = this.f322432e;
        s0 s0Var = this.f322431d;
        s0Var.f0(mBBuildConfig);
        s0Var.g0();
    }
}
