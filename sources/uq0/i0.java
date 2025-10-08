package uq0;

import com.tencent.mm.mj_publisher.finder.movie_composing.widgets.PlaybackTimelineToolbar;

/* loaded from: classes12.dex */
public final class i0 implements g0 {

    /* renamed from: a */
    public final /* synthetic */ PlaybackTimelineToolbar f374760a;

    public i0(PlaybackTimelineToolbar playbackTimelineToolbar) {
        this.f374760a = playbackTimelineToolbar;
    }

    @Override // uq0.g0
    public void a(float f16) {
        PlaybackTimelineToolbar playbackTimelineToolbar = this.f374760a;
        playbackTimelineToolbar.F = false;
        g0 g0Var = playbackTimelineToolbar.f65360w;
        if (g0Var != null) {
            g0Var.a(f16);
        }
    }

    @Override // uq0.g0
    public int b() {
        g0 g0Var = this.f374760a.f65360w;
        if (g0Var != null) {
            return g0Var.b();
        }
        return 1;
    }

    @Override // uq0.g0
    public void c(float f16) {
        g0 g0Var = this.f374760a.f65360w;
        if (g0Var != null) {
            g0Var.c(f16);
        }
    }

    @Override // uq0.g0
    public void d() {
        g0 g0Var = this.f374760a.f65360w;
        if (g0Var != null) {
            g0Var.d();
        }
    }

    @Override // uq0.g0
    public void e(float f16) {
        PlaybackTimelineToolbar playbackTimelineToolbar = this.f374760a;
        playbackTimelineToolbar.F = true;
        g0 g0Var = playbackTimelineToolbar.f65360w;
        if (g0Var != null) {
            g0Var.e(f16);
        }
    }
}
