package ep1;

import wq4.ku;
import wq4.lu;

/* loaded from: classes10.dex */
public class o extends com.tencent.mm.wallet_core.model.h1 {
    public o(int i16, int i17, String str, String str2, com.tencent.mm.protobuf.g gVar, boolean z16, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiSaveQrcodeNotify", "CgiSaveQrcodeNotify request\uff1anotifyType\uff1a%s\uff0camount\uff1a%s\uff0cmemo\uff1a%s\uff0curl\uff1a%s , desc_required:%s descPlaceholder:%s ", Integer.valueOf(i16), Integer.valueOf(i17), str, str2, Boolean.valueOf(z16), str3);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        ku kuVar = new ku();
        kuVar.f403448d = i16;
        kuVar.f403449e = i17;
        kuVar.f403450f = str;
        kuVar.f403451g = str2;
        kuVar.f403452h = (int) (System.currentTimeMillis() / 1000);
        kuVar.f403453i = gVar;
        kuVar.f403454m = z16;
        kuVar.f403455n = str3;
        lVar.f66574a = kuVar;
        lVar.f66575b = new lu();
        lVar.f66576c = "/cgi-bin/mmpay-bin/qrcodesavenotify";
        lVar.f66577d = 3781;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }
}
