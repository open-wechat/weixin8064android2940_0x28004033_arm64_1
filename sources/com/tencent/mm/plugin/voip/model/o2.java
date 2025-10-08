package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class o2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f166724d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f166725e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f166726f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i2 f166727g;

    public o2(i2 i2Var, boolean z16, String str, long j16) {
        this.f166727g = i2Var;
        this.f166724d = z16;
        this.f166725e = str;
        this.f166726f = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        yc4.v.fa().I(true, this.f166724d, this.f166725e);
        this.f166727g.b(this.f166725e, this.f166724d, false, this.f166726f);
    }
}
