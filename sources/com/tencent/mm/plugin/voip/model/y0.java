package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f166878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f166879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f166880f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z0 f166881g;

    public y0(z0 z0Var, int i16, int i17, int i18) {
        this.f166881g = z0Var;
        this.f166878d = i16;
        this.f166879e = i17;
        this.f166880f = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        nd4.d0.c("MicroMsg.Voip.VoipContext", "v2protocal StartConnectChannel relay");
        z0 z0Var = this.f166881g;
        v2protocal v2protocalVar = z0Var.f166886b.f166478x;
        int i16 = v2protocalVar.X0;
        int i17 = (((i16 >> 2) & 3) >> 1) & 1 & ((i16 & 3) >> 1) & 1;
        int i18 = v2protocalVar.f166829p;
        long j16 = v2protocalVar.f166832q;
        int i19 = v2protocalVar.f166838s;
        long j17 = v2protocalVar.f166841t;
        byte[] bArr = v2protocalVar.f166847v;
        int i26 = v2protocalVar.A;
        int i27 = v2protocalVar.B;
        int i28 = v2protocalVar.C;
        int i29 = v2protocalVar.f166856y;
        byte[] bArr2 = v2protocalVar.f166859z;
        int length = bArr2 == null ? 0 : bArr2.length;
        int i36 = v2protocalVar.D;
        int i37 = v2protocalVar.f166811j;
        int i38 = v2protocalVar.f166807h1;
        byte[] bArr3 = v2protocalVar.f166810i1;
        int i39 = v2protocalVar.f166813j1;
        int i46 = v2protocalVar.E;
        long j18 = v2protocalVar.F;
        byte[] bArr4 = v2protocalVar.H;
        int length2 = bArr4 == null ? 0 : bArr4.length;
        byte[] bArr5 = v2protocalVar.G;
        int configInfo = v2protocalVar.setConfigInfo(i18, j16, i19, 0, j17, bArr, i26, i27, i28, i29, length, bArr2, i36, i17, i37, i38, bArr3, i39, i46, j18, length2, bArr4, bArr5 == null ? 0 : bArr5.length, bArr5, v2protocalVar.f166816k1, this.f166878d, this.f166879e, this.f166880f, "", "", v2protocal.y());
        if (configInfo < 0) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "v2protocal setConfigInfo or connectToPeerRelay failed, ret:" + configInfo);
            g1 g1Var = z0Var.f166886b;
            g1Var.f166478x.Q1.f166663a = 14;
            g1Var.v(1, -9002, "", -1);
            z0Var.f166885a.a();
            return;
        }
        v2protocal v2protocalVar2 = z0Var.f166886b.f166478x;
        byte[] bArr6 = v2protocalVar2.f166861z1;
        if (bArr6 == null) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "relay conns buf null");
            z0Var.f166886b.v(1, -9002, "", -1);
            z0Var.f166885a.a();
            return;
        }
        int iAddNewRelayConns = v2protocalVar2.AddNewRelayConns(bArr6, bArr6.length, 0, false);
        if (iAddNewRelayConns < 0) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "add relayconns err:" + iAddNewRelayConns);
            z0Var.f166886b.v(1, -9002, "", -1);
            z0Var.f166885a.a();
            return;
        }
        g1 g1Var2 = z0Var.f166886b;
        g1Var2.f166457c = true;
        l1 l1Var = g1Var2.f166478x.Q1;
        l1Var.f166671h = (byte) 1;
        l1Var.f166679p = 1;
        z0Var.f166885a.a();
    }
}
