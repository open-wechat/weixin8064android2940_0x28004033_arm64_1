package com.tencent.mm.booter;

import wq4.ml4;

/* loaded from: classes11.dex */
public final class m1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f60533d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f60534e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ byte[] f60535f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f60536g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ml4 f60537h;

    public m1(long j16, int i16, byte[] bArr, byte[] bArr2, ml4 ml4Var) {
        this.f60533d = j16;
        this.f60534e = i16;
        this.f60535f = bArr;
        this.f60536g = bArr2;
        this.f60537h = ml4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PushToMain.NotifyReceiver", "dispatch Downstream: syncNum=" + this.f60533d + ", func=" + this.f60534e, null);
        com.tencent.mm.plugin.zero.l1 l1Var = ((com.tencent.mm.plugin.zero.n1) ((co4.v) bv4.n0.c(co4.v.class))).f178450e;
        w1 w1Var = w1.f60676a;
        l1Var.q((y0) w1.f60678c.getValue(), this.f60534e, this.f60535f, this.f60536g, this.f60537h);
    }
}
