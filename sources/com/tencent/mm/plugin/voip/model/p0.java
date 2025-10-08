package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f166728d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f166729e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f166730f;

    public p0(g1 g1Var, int i16, int i17) {
        this.f166730f = g1Var;
        this.f166728d = i16;
        this.f166729e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        l3 l3Var = this.f166730f.f166480z;
        if (l3Var != null) {
            l3Var.P(this.f166728d, this.f166729e);
        }
    }
}
