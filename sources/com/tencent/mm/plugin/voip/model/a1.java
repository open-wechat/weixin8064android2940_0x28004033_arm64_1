package com.tencent.mm.plugin.voip.model;

/* loaded from: classes13.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g1 f166267d;

    public a1(g1 g1Var) {
        this.f166267d = g1Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        g1 g1Var = this.f166267d;
        int i16 = g1Var.f166454a;
        if (i16 != 4 && i16 != 5 && i16 != 6) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "startConnectDirect status fail, status:" + g1Var.f166454a);
            return;
        }
        if (g1Var.f166458d) {
            nd4.d0.c("MicroMsg.Voip.VoipContext", "can not startConnectDirect again");
            return;
        }
        g1Var.f166458d = true;
        nd4.d0.c("MicroMsg.Voip.VoipContext", "v2protocal StartConnectChannel direct");
        v2protocal v2protocalVar = g1Var.f166478x;
        byte[] bArr = v2protocalVar.A1;
        if (bArr == null) {
            nd4.d0.b("MicroMsg.Voip.VoipContext", "direct conns buf null");
            return;
        }
        int iAddNewDirectConns = v2protocalVar.AddNewDirectConns(bArr, bArr.length, 0);
        if (iAddNewDirectConns >= 0) {
            g1Var.o();
            return;
        }
        nd4.d0.b("MicroMsg.Voip.VoipContext", "v2protocal connectToPeerDirect failed, ret:" + iAddNewDirectConns);
    }
}
