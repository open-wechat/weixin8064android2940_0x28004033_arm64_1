package com.tencent.mm.plugin.voip.ui;

import y45.t2;

/* loaded from: classes12.dex */
public class p0 implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ VideoActivity f166934a;

    public p0(VideoActivity videoActivity) {
        this.f166934a = videoActivity;
    }

    @Override // y45.t2
    public void a(int i16) {
        if (i16 == 1) {
            VideoActivity videoActivity = this.f166934a;
            tw4.f.c(videoActivity, null);
            videoActivity.getSwipeBackLayout().d(true);
        }
    }

    @Override // y45.t2
    public void b(int i16, int i17, int i18, int i19, float f16) {
    }

    @Override // y45.t2
    public void c() {
        VideoActivity videoActivity = this.f166934a;
        videoActivity.getSwipeBackLayout().setNeedRequestActivityTranslucent(true);
        videoActivity.getSwipeBackLayout().d(false);
        tw4.f.b(videoActivity);
    }
}
