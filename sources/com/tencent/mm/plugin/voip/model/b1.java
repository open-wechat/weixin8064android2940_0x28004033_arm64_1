package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f166270d;

    public b1(g1 g1Var) {
        this.f166270d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        v2protocal v2protocalVar;
        byte[] bArr;
        nd4.d0.c("MicroMsg.Voip.VoipContext", "v2protocal QueryNicWanIp");
        g1 g1Var = this.f166270d;
        if (g1Var.P != null && (bArr = (v2protocalVar = g1Var.f166478x).B1) != null) {
            int iQueryNicWanIp = v2protocalVar.QueryNicWanIp(bArr, bArr.length);
            if (iQueryNicWanIp == 0) {
                return;
            }
            nd4.d0.b("MicroMsg.Voip.VoipContext", "query nic wan ip fail ret:" + iQueryNicWanIp);
        }
        v2protocal v2protocalVar2 = g1Var.f166478x;
        if (!(v2protocalVar2.f166827o0 == 0 && v2protocalVar2.f166830p0 == 1) && nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a) == 4) {
            g1Var.i();
        }
    }
}
