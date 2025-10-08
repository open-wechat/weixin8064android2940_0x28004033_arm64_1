package com.tencent.mm.plugin.mmsight.segment;

import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;

/* loaded from: classes13.dex */
public class o implements r3 {

    /* renamed from: d */
    public final /* synthetic */ MMSightEditUI f140259d;

    public o(MMSightEditUI mMSightEditUI) {
        this.f140259d = mMSightEditUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        this.f140259d.f140056f.a(0.0d, true);
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        m2.e("MicroMsg.MMSightEditUI", "%d on error what %d extra %d", Integer.valueOf(this.f140259d.hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        MMSightEditUI mMSightEditUI = this.f140259d;
        VideoPlayerTextureView videoPlayerTextureView = mMSightEditUI.f140056f;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.start();
            mMSightEditUI.f140056f.setLoop(true);
            mMSightEditUI.f140056f.setAlpha(1.0f);
            x3.i(new n(this), 300L);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        return 0;
    }
}
