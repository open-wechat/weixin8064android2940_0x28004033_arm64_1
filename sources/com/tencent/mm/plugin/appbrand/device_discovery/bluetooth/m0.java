package com.tencent.mm.plugin.appbrand.device_discovery.bluetooth;

/* loaded from: classes8.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n0 f73490d;

    /* renamed from: e */
    public final /* synthetic */ String f73491e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var, String str) {
        super(0);
        this.f73490d = n0Var;
        this.f73491e = str;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        int i17;
        int i18;
        rd5.u0 u0Var = rd5.t0.f344539d;
        String str = this.f73491e;
        n0 n0Var = this.f73490d;
        l0 l0Var = new l0(str, n0Var);
        k1 k1Var = n0Var.f73503b;
        synchronized (k1Var) {
            i16 = k1Var.f73487a;
        }
        long jPow = ((int) Math.pow(2.0f, i16 - 1)) * 5000;
        p21.a aVar = p21.a.f323746a;
        aVar.a("MicroMsg.AppBrand.AutoConnectGattRetryStrategy", "resolve#RetryDelayMillsResolver, curBackoffFactor: " + i16 + ", retryDelayMills: " + jPow);
        synchronized (k1Var) {
            i17 = k1Var.f73487a;
            int i19 = i17 + 1;
            k1Var.f73487a = i19;
            if (10 < i19) {
                k1Var.f73487a = 1;
            }
            i18 = k1Var.f73487a;
        }
        aVar.a("MicroMsg.AppBrand.AutoConnectGattRetryStrategy", "updateBackoffFactor#RetryDelayMillsResolver, oldBackoffFactor: " + i17 + ", newBackoffFactor: " + i18);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(l0Var, jPow, false);
        return oh5.f0.f319900a;
    }
}
