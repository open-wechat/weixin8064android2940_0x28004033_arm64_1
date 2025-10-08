package ah1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes9.dex */
public final class f1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t1 f3356e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f3357f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(String str, t1 t1Var, long j16) {
        super(0);
        this.f3355d = str;
        this.f3356e = t1Var;
        this.f3357f = j16;
    }

    @Override // di5.a
    public final Object invoke() {
        String str = this.f3355d;
        if (str == null) {
            throw new IllegalArgumentException("getAdamTunnelCryptoInfoAsync, cryptoMaterial == null");
        }
        pm3.c cVar = new pm3.c();
        cVar.M(pm3.c.f328895f.b(str));
        try {
            return Integer.valueOf(cVar.doScene(rg0.j1.d().f66669d, new e1(this.f3356e, this.f3357f)));
        } catch (Exception e16) {
            m2.e("MicroMsg.RoamBackup.RoamProviderImpl", "NetSceneBuildDeviceSecureChannel do scene error", null);
            m2.n("MicroMsg.RoamBackup.RoamProviderImpl", e16, "", new Object[0]);
            return oh5.f0.f319900a;
        }
    }
}
