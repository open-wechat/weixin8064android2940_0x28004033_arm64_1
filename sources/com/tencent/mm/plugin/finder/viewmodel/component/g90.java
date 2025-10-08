package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class g90 implements xm2.ja {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f126438a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ xm2.o9 f126439b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ long f126440c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f126441d;

    public g90(FinderVideoRecycler finderVideoRecycler, xm2.o9 o9Var, long j16, String str) {
        this.f126438a = finderVideoRecycler;
        this.f126439b = o9Var;
        this.f126440c = j16;
        this.f126441d = str;
    }

    @Override // xm2.ja
    public void a() {
        FinderVideoRecycler finderVideoRecycler = this.f126438a;
        finderVideoRecycler.f125666h.post(new f90(finderVideoRecycler, this.f126439b, this.f126440c, this.f126441d));
        ((FinderThumbPlayerProxy) this.f126439b).setOnPlayerStopListener(null);
    }
}
