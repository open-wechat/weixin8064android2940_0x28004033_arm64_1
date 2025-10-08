package ep1;

import wq4.vn6;
import wq4.wn6;

/* loaded from: classes2.dex */
public class q extends com.tencent.mm.wallet_core.model.h1 {
    public q(int i16, long j16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiVoiceOperateSwitchMch", "CgiSaveQrcodeNotifyMch request\uff1aop_type\uff1a%s", Integer.valueOf(i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        vn6 vn6Var = new vn6();
        vn6Var.f412684d = i16;
        vn6Var.f412685e = j16;
        lVar.f66574a = vn6Var;
        lVar.f66575b = new wn6();
        lVar.f66576c = "/cgi-bin/mmpay-bin/sjtoprecvvoice";
        lVar.f66577d = 4997;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }
}
