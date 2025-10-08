package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes4.dex */
public class n7 implements com.tencent.mm.plugin.sight.decode.model.l {

    /* renamed from: a */
    public final /* synthetic */ VideoSightCenterView f181347a;

    public n7(VideoSightCenterView videoSightCenterView) {
        this.f181347a = videoSightCenterView;
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.l
    public void a(com.tencent.mm.plugin.sight.decode.model.s sVar, long j16) {
        VideoSightCenterView videoSightCenterView = this.f181347a;
        if (videoSightCenterView.T == 0) {
            videoSightCenterView.T = videoSightCenterView.getDuration();
        }
        if (videoSightCenterView.L != null) {
            int i16 = videoSightCenterView.T;
            videoSightCenterView.f181023x0 = (int) (1000 * j16);
            videoSightCenterView.L.p((int) j16, videoSightCenterView.T);
        }
    }
}
