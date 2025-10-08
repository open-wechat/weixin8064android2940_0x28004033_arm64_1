package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes4.dex */
public class s7 implements com.tencent.mm.plugin.sight.decode.model.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoSightView f181426a;

    public s7(VideoSightView videoSightView) {
        this.f181426a = videoSightView;
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.l
    public void a(com.tencent.mm.plugin.sight.decode.model.s sVar, long j16) {
        VideoSightView videoSightView = this.f181426a;
        if (videoSightView.T == 0) {
            videoSightView.T = videoSightView.getDuration();
        }
        if (videoSightView.L != null) {
            int i16 = videoSightView.T;
            videoSightView.L.p((int) j16, videoSightView.T);
        }
    }
}
