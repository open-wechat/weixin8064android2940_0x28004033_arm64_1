package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes13.dex */
public class j7 implements h63.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoPlayerTextureView f181282a;

    public j7(VideoPlayerTextureView videoPlayerTextureView) {
        this.f181282a = videoPlayerTextureView;
    }

    @Override // h63.c
    public void a(int i16, int i17, int i18) {
        VideoPlayerTextureView videoPlayerTextureView = this.f181282a;
        com.tencent.mm.sdk.platformtools.m2.j(videoPlayerTextureView.f181006h, "video size changed size[%d, %d] degrees[%d]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        videoPlayerTextureView.f181005J.c();
        videoPlayerTextureView.f181011p = i18;
        videoPlayerTextureView.f181010o = i16;
        videoPlayerTextureView.f181009n = i17;
        videoPlayerTextureView.J();
        r3 r3Var = videoPlayerTextureView.f181018w;
        if (r3Var != null) {
            r3Var.R4(videoPlayerTextureView.f181010o, videoPlayerTextureView.f181009n);
        }
    }

    @Override // h63.c
    public void onCompletion() {
        r3 r3Var = this.f181282a.f181018w;
        if (r3Var != null) {
            r3Var.onCompletion();
        }
    }

    @Override // h63.c
    public void onError(int i16, int i17) {
        r3 r3Var = this.f181282a.f181018w;
        if (r3Var != null) {
            r3Var.onError(i16, i17);
        }
    }

    @Override // h63.c
    public void onPrepared() {
        VideoPlayerTextureView videoPlayerTextureView = this.f181282a;
        com.tencent.mm.sdk.platformtools.m2.j(videoPlayerTextureView.f181006h, "%s onPrepared, path:%s", Integer.valueOf(hashCode()), videoPlayerTextureView.getF164603m());
        videoPlayerTextureView.f181012q = true;
        videoPlayerTextureView.setMute(videoPlayerTextureView.f181013r);
        r3 r3Var = videoPlayerTextureView.f181018w;
        if (r3Var != null) {
            r3Var.onPrepared();
        }
        videoPlayerTextureView.requestLayout();
    }

    @Override // h63.c
    public void onSeekComplete() {
        VideoPlayerTextureView videoPlayerTextureView = this.f181282a;
        t3 t3Var = videoPlayerTextureView.f181020y;
        if (t3Var != null) {
            t3Var.r(videoPlayerTextureView.f181014s);
        }
        if (!videoPlayerTextureView.f181014s) {
            com.tencent.mm.sdk.platformtools.m2.j(videoPlayerTextureView.f181006h, "player seek done, but don't play now.", null);
            videoPlayerTextureView.f181014s = true;
            return;
        }
        h63.j jVar = videoPlayerTextureView.f181008m;
        if (jVar != null) {
            String str = videoPlayerTextureView.f181006h;
            jVar.d();
            videoPlayerTextureView.f181008m.n();
        }
    }
}
