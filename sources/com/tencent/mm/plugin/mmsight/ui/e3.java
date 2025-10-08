package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;

/* loaded from: classes13.dex */
public class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f3 f140524d;

    public e3(f3 f3Var) {
        this.f140524d = f3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SightCaptureUI", "onTextureUpdate", null);
        f3 f3Var = this.f140524d;
        VideoPlayerTextureView videoPlayerTextureView = f3Var.f140534d.f140538d.I;
        if (videoPlayerTextureView == null) {
            return;
        }
        videoPlayerTextureView.setAlpha(1.0f);
        f3Var.f140534d.f140538d.Z6(4);
        SightCaptureUI.M6(f3Var.f140534d.f140538d);
    }
}
