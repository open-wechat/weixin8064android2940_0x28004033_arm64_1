package com.tencent.mm.plugin.mmsight.ui;

import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;

/* loaded from: classes13.dex */
public class w1 implements com.tencent.mm.plugin.mmsight.segment.h {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a2 f140643d;

    public w1(a2 a2Var) {
        this.f140643d = a2Var;
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void e(boolean z16, float f16, float f17) {
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void k(boolean z16, float f16, float f17) {
        VideoPlayerTextureView videoPlayerTextureView = this.f140643d.f140475h;
        if (videoPlayerTextureView == null) {
            return;
        }
        videoPlayerTextureView.pause();
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void n(boolean z16, float f16, float f17) {
        a2 a2Var = this.f140643d;
        if (a2Var.f140475h == null) {
            return;
        }
        float f18 = a2Var.f140470c;
        a2Var.f140471d = Math.round(f18 * f16);
        a2Var.f140472e = Math.round(f18 * f17);
        if (a2Var.f140472e <= 0) {
            a2Var.f140472e = 1000;
        }
        a2Var.f140475h.a(a2Var.f140471d, true);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "onUp, start: %s, end: %s %s %s", Integer.valueOf(a2Var.f140471d), Integer.valueOf(a2Var.f140472e), Float.valueOf(f16), Float.valueOf(f17));
    }

    @Override // com.tencent.mm.plugin.mmsight.segment.h
    public void t(float f16, float f17) {
        a2 a2Var = this.f140643d;
        if (a2Var.f140475h == null) {
            return;
        }
        float f18 = a2Var.f140470c;
        a2Var.f140471d = Math.round(f18 * f16);
        a2Var.f140472e = Math.round(f18 * f17);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightVideoEditor", "onRecyclerChanged, start: %s, end: %s %s %s", Integer.valueOf(a2Var.f140471d), Integer.valueOf(a2Var.f140472e), Float.valueOf(f16), Float.valueOf(f17));
        a2Var.f140475h.a(a2Var.f140471d, true);
    }
}
