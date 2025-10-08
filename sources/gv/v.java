package gv;

import com.tencent.mm.plugin.magicbrush.MBBuildConfig;

/* loaded from: classes8.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x f256340d;

    /* renamed from: e */
    public final /* synthetic */ MBBuildConfig f256341e;

    public v(x xVar, MBBuildConfig mBBuildConfig) {
        this.f256340d = xVar;
        this.f256341e = mBBuildConfig;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MBBuildConfig mBBuildConfig = this.f256341e;
        x xVar = this.f256340d;
        xVar.f0(mBBuildConfig);
        xVar.g0();
    }
}
