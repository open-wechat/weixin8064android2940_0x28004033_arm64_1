package com.tencent.mm.plugin.exdevice.model;

/* loaded from: classes10.dex */
public class c0 extends yv1.q {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f93312b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ d0 f93313c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(d0 d0Var, int i16, int i17) {
        super(i16);
        this.f93313c = d0Var;
        this.f93312b = i17;
    }

    @Override // yv1.q
    public void a() {
        yv1.n0 n0Var = yv1.h1.c().f93461a;
        if (((yv1.k1) n0Var).b(this.f93312b, this.f93313c.f93325f)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.exdevice.ExdeviceConnectManager", "scan failed!!!", null);
    }
}
