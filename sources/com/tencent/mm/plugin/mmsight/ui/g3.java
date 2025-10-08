package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class g3 implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d */
    public final /* synthetic */ SightCaptureUI f140538d;

    public g3(SightCaptureUI sightCaptureUI) {
        this.f140538d = sightCaptureUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        this.f140538d.I.a(0.0d, true);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SightCaptureUI", "%d on error what %d extra %d", Integer.valueOf(this.f140538d.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        SightCaptureUI sightCaptureUI = this.f140538d;
        VideoPlayerTextureView videoPlayerTextureView = sightCaptureUI.I;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.start();
            sightCaptureUI.I.setLoop(true);
        }
        x3.l(sightCaptureUI.F1);
        sightCaptureUI.I.setOneTimeVideoTextureUpdateCallback(new f3(this));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
