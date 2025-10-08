package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class n2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f166715d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f166716e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f166717f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i2 f166718g;

    public n2(i2 i2Var, boolean z16, String str, long j16) {
        this.f166718g = i2Var;
        this.f166715d = z16;
        this.f166716e = str;
        this.f166717f = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        yc4.v.fa().I(true, this.f166715d, this.f166716e);
        this.f166718g.b(this.f166716e, this.f166715d, false, this.f166717f);
    }
}
