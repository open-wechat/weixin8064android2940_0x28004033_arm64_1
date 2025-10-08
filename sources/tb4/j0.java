package tb4;

import com.tencent.mm.videocomposition.play.VideoCompositionPlayView;

/* loaded from: classes13.dex */
public final class j0 implements c0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k0 f363140d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ui3.z f363141e;

    public j0(k0 k0Var, ui3.z zVar) {
        this.f363140d = k0Var;
        this.f363141e = zVar;
    }

    @Override // tb4.c0
    public void i(long j16, Object obj) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.z(1468L, 0L);
        VideoCompositionPlayView videoCompositionPlayView = this.f363140d.f363152m;
        if (videoCompositionPlayView != null) {
            videoCompositionPlayView.j(j16);
        }
    }

    @Override // tb4.c0
    public void pause() {
        ui3.z.p(this.f363141e, ui3.y.f373233p1, null, 2, null);
    }

    @Override // tb4.c0
    public void resume() {
        ui3.z.p(this.f363141e, ui3.y.f373236q1, null, 2, null);
    }
}
