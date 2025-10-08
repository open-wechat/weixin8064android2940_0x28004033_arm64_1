package com.tencent.mm.feature.finder.live;

/* loaded from: classes4.dex */
public final class m4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f62966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v4 f62967e;

    public m4(long j16, v4 v4Var) {
        this.f62966d = j16;
        this.f62967e = v4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("removeCacheLiveInfo liveID:");
        long j16 = this.f62966d;
        sb6.append(j16);
        sb6.append(",thread:");
        sb6.append(Thread.currentThread());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLiveFeatureService", sb6.toString(), null);
        this.f62967e.f63092g.remove(Long.valueOf(j16));
    }
}
