package com.tencent.mm.plugin.finder.live.widget;

import android.os.Message;

/* loaded from: classes9.dex */
public final class rx implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveTaskBannerView f113087d;

    /* renamed from: e */
    public final /* synthetic */ Message f113088e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.g0 f113089f;

    public rx(FinderLiveTaskBannerView finderLiveTaskBannerView, Message message, kotlin.jvm.internal.g0 g0Var) {
        this.f113087d = finderLiveTaskBannerView;
        this.f113088e = message;
        this.f113089f = g0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f113087d.f111175r.sendMessageDelayed(this.f113088e, this.f113089f.f292780d);
    }
}
