package ep1;

import wq4.iu;
import wq4.ju;

/* loaded from: classes8.dex */
public class p extends com.tencent.mm.wallet_core.model.h1 {
    public p(int i16, int i17, String str, String str2, com.tencent.mm.protobuf.g gVar, boolean z16, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiSaveQrcodeNotifyMch", "CgiSaveQrcodeNotifyMch request\uff1anotifyType\uff1a%s\uff0camount\uff1a%s\uff0cmemo\uff1a%s\uff0curl\uff1a%s , desc_required:%s descPlaceholder:%s ", Integer.valueOf(i16), Integer.valueOf(i17), str, str2, Boolean.valueOf(z16), str3);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        iu iuVar = new iu();
        iuVar.f401869d = i16;
        iuVar.f401870e = i17;
        iuVar.f401871f = str;
        iuVar.f401872g = str2;
        iuVar.f401873h = (int) (System.currentTimeMillis() / 1000);
        iuVar.f401874i = gVar;
        iuVar.f401875m = z16;
        iuVar.f401876n = str3;
        lVar.f66574a = iuVar;
        lVar.f66575b = new ju();
        lVar.f66576c = "/cgi-bin/mmpay-bin/sjtsaveqrnotify";
        lVar.f66577d = 4590;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
    }
}
