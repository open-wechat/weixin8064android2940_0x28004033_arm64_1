package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.video.FinderVideoLayout;

/* loaded from: classes2.dex */
public final class jv implements xm2.p9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f126808d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f126809e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ us4.n f126810f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderVideoLayout f126811g;

    public jv(long j16, int i16, us4.n nVar, FinderVideoLayout finderVideoLayout) {
        this.f126808d = j16;
        this.f126809e = i16;
        this.f126810f = nVar;
        this.f126811g = finderVideoLayout;
    }

    @Override // xm2.p9
    public void onVideoPause() {
    }

    @Override // xm2.p9
    public void onVideoPlay() {
    }

    @Override // xm2.p9
    public void x2(long j16, long j17) {
        long j18 = this.f126808d;
        long j19 = (j18 - j16) / 1000;
        int i16 = this.f126809e;
        if (j19 <= i16) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPopupUIC", "waitBeforeFinWatchInterval updateProgress suc, totalPlayMs=" + j18 + " currentMs=" + j16 + " beforeFinWatchInterval=" + i16 + '!', null);
            this.f126810f.a(Boolean.TRUE);
            this.f126811g.V(this);
        }
    }
}
