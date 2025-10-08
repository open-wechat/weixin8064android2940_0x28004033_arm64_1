package qb4;

import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;

/* loaded from: classes13.dex */
public final class y0 implements tb4.c0 {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoPluginLayout f335409d;

    public y0(MultiVideoPluginLayout multiVideoPluginLayout) {
        this.f335409d = multiVideoPluginLayout;
    }

    @Override // tb4.c0
    public void i(long j16, Object obj) {
        this.f335409d.f165819v.H(j16);
    }

    @Override // tb4.c0
    public void pause() {
        this.f335409d.f165819v.onPause();
    }

    @Override // tb4.c0
    public void resume() {
        k kVar = this.f335409d.f165819v;
        if (kVar.f335321r != null) {
            kVar.G();
        }
    }
}
