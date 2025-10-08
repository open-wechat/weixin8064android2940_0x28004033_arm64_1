package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes4.dex */
public class m7 implements com.tencent.mm.plugin.sight.decode.model.k {

    /* renamed from: a */
    public final /* synthetic */ VideoSightCenterView f181329a;

    public m7(VideoSightCenterView videoSightCenterView) {
        this.f181329a = videoSightCenterView;
    }

    @Override // com.tencent.mm.plugin.sight.decode.model.k
    public void a(com.tencent.mm.plugin.sight.decode.model.s sVar, int i16) {
        if (-1 == i16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoSightCenterView", "error stop, isCompletion: %s", Boolean.valueOf(this.f181329a.W));
            VideoSightCenterView videoSightCenterView = this.f181329a;
            if (videoSightCenterView.L == null || videoSightCenterView.W) {
                return;
            }
            this.f181329a.L.onError(0, 0);
            return;
        }
        if (i16 == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoSightCenterView", "normal stop", null);
            this.f181329a.W = true;
            r3 r3Var = this.f181329a.L;
            if (r3Var != null) {
                r3Var.onCompletion();
            }
        }
    }
}
