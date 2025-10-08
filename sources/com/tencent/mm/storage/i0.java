package com.tencent.mm.storage;

/* loaded from: classes7.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f183466d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f183467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f183468f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f183469g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ y f183470h;

    public i0(String str, int i16, int i17, long j16, y yVar) {
        this.f183466d = str;
        this.f183467e = i16;
        this.f183468f = i17;
        this.f183469g = j16;
        this.f183470h = yVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).sa()) {
            j0.f183492a.k(this.f183466d, this.f183467e, this.f183468f, this.f183469g, this.f183470h);
        }
    }
}
