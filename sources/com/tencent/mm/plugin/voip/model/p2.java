package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class p2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f166731d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f166732e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f166733f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i2 f166734g;

    public p2(i2 i2Var, boolean z16, String str, long j16) {
        this.f166734g = i2Var;
        this.f166731d = z16;
        this.f166732e = str;
        this.f166733f = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        yc4.v.fa().I(true, this.f166731d, this.f166732e);
        this.f166734g.b(this.f166732e, this.f166731d, false, this.f166733f);
    }
}
