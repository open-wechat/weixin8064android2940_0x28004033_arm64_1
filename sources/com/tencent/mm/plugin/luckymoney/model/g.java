package com.tencent.mm.plugin.luckymoney.model;

import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.fd3;
import wq4.gd3;

/* loaded from: classes8.dex */
public class g extends com.tencent.mm.modelbase.i {
    public g(String str, String str2, int i16, int i17, int i18, String str3) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CgiGetRedpacketFission", "packetId: %s senderUsername\uff1a%s msgCreateTime:%s,packetSource\uff1a%s sceneType:%s", str, str2, Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
        fd3 fd3Var = new fd3();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = fd3Var;
        lVar.f66575b = new gd3();
        lVar.f66577d = 6957;
        lVar.f66576c = "/cgi-bin/micromsg-bin/getredpacketfission";
        fd3Var.f398980d = str;
        fd3Var.f398981e = str2;
        fd3Var.f398982f = i16;
        fd3Var.f398983g = i17;
        fd3Var.f398984h = i18;
        if (!x8.K0(str3)) {
            try {
                byte[] bArrDecode = Base64.decode(str3, 2);
                if (bArrDecode != null && bArrDecode.length > 0) {
                    fd3Var.f398985i = com.tencent.mm.protobuf.g.b(bArrDecode);
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CgiGetRedpacketFission", th6, "Fail to decode64.", new Object[0]);
            }
        }
        k(lVar.a());
    }
}
