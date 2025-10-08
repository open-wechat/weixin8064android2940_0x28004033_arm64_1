package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.live.core.view.LiveVideoView;

/* loaded from: classes3.dex */
public final class cy implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveVideoView f106282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zd2.x6 f106283e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f106284f;

    public cy(LiveVideoView liveVideoView, zd2.x6 x6Var, int i16) {
        this.f106282d = liveVideoView;
        this.f106283e = x6Var;
        this.f106284f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        LiveVideoView liveVideoView = this.f106282d;
        liveVideoView.getLocationOnScreen(iArr);
        this.f106283e.f444333g.postValue(new zd2.w6(this.f106284f, iArr[0], iArr[1], liveVideoView.getHeight()));
    }
}
