package ep1;

import wq4.qt;
import wq4.rt;

/* loaded from: classes2.dex */
public class k extends com.tencent.mm.wallet_core.model.h1 {
    public k() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiGetQrcode", "CgiF2fQrcode requeset ", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        qt qtVar = new qt();
        qtVar.f408483d = 1;
        lVar.f66574a = qtVar;
        lVar.f66575b = new rt();
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fgetqrcodev2";
        lVar.f66577d = 5174;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }
}
