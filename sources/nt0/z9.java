package nt0;

import android.os.SystemClock;

/* loaded from: classes7.dex */
public class z9 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final y9 f314574d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f314575e;

    public z9(y9 y9Var) {
        this(y9Var, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        prepareDispatcher(sVar);
        this.f314575e = u0Var;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        SystemClock.elapsedRealtime();
        rg0.j1.e().j(new x9(this));
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 0;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        y9 y9Var = this.f314574d;
        if (y9Var != null) {
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            SystemClock.elapsedRealtime();
            y9Var.a(super.dispatcher());
        }
        this.f314575e.onSceneEnd(0, 0, null, this);
    }

    public z9(y9 y9Var, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLocalProxy", "init LocalProxy task:%s", str);
        this.f314574d = y9Var;
    }
}
