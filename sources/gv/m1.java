package gv;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;

/* loaded from: classes8.dex */
public final class m1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ o1 f256311d;

    /* renamed from: e */
    public final /* synthetic */ MBBuildConfig f256312e;

    public m1(o1 o1Var, MBBuildConfig mBBuildConfig) {
        this.f256311d = o1Var;
        this.f256312e = mBBuildConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MBBuildConfig mBBuildConfig = this.f256312e;
        o1 o1Var = this.f256311d;
        o1Var.f0(mBBuildConfig);
        o1Var.g0();
    }
}
