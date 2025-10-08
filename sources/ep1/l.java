package ep1;

import wq4.ot;
import wq4.pt;

/* loaded from: classes2.dex */
public class l extends com.tencent.mm.wallet_core.model.h1 {
    public l(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneF2fQrcodeMch", "NetSceneF2fQrcodeMch requeset ", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ot otVar = new ot();
        otVar.f406780d = i16;
        lVar.f66574a = otVar;
        lVar.f66575b = new pt();
        lVar.f66576c = "/cgi-bin/mmpay-bin/sjtgetonlineqr";
        lVar.f66577d = 4364;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }
}
