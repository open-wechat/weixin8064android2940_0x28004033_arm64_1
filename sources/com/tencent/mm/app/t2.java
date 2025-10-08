package com.tencent.mm.app;

/* loaded from: classes10.dex */
public class t2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x2 f51181d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f51182e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f51183f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f51184g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f51185h;

    public t2(x2 x2Var, String str, int i16, long j16, long j17) {
        this.f51181d = x2Var;
        this.f51182e = str;
        this.f51183f = i16;
        this.f51184g = j16;
        this.f51185h = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f51181d.c(this.f51182e, this.f51183f, this.f51184g, this.f51185h);
    }
}
