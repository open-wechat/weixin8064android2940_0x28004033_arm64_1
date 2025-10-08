package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class y1 implements d4 {

    /* renamed from: d */
    public final /* synthetic */ a2 f140652d;

    public y1(a2 a2Var) {
        this.f140652d = a2Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        a2 a2Var = this.f140652d;
        VideoPlayerTextureView videoPlayerTextureView = a2Var.f140475h;
        if (videoPlayerTextureView != null && videoPlayerTextureView.isPlaying()) {
            if (a2Var.f140472e <= 0 || a2Var.f140475h.getCurrentPosition() < a2Var.f140472e) {
                a2Var.f140468a.setCurrentCursorPosition(a2Var.f140475h.getCurrentPosition() / a2Var.f140470c);
            } else {
                a2Var.f140475h.a(a2Var.f140471d, true);
                a2Var.f140468a.setCurrentCursorPosition(a2Var.f140471d / a2Var.f140470c);
            }
        }
        return true;
    }
}
