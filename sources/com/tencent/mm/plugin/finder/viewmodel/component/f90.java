package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes2.dex */
public final class f90 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderVideoRecycler f126336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xm2.o9 f126337e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f126338f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f126339g;

    public f90(FinderVideoRecycler finderVideoRecycler, xm2.o9 o9Var, long j16, String str) {
        this.f126336d = finderVideoRecycler;
        this.f126337e = o9Var;
        this.f126338f = j16;
        this.f126339g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FinderVideoRecycler finderVideoRecycler = this.f126336d;
        xm2.o9 o9Var = this.f126337e;
        FinderVideoRecycler.A3(finderVideoRecycler, o9Var);
        finderVideoRecycler.f125679x.remove(Integer.valueOf(o9Var.hashCode()));
        com.tencent.mm.sdk.platformtools.m2.j("Finder.VideoRecycler", "[releaseVideoView] completed! cost=" + (System.currentTimeMillis() - this.f126338f) + "ms, release view=" + o9Var.hashCode() + " source=" + this.f126339g, null);
    }
}
