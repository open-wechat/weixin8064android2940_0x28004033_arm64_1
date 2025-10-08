package jz0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.w;
import wq4.x;

/* loaded from: classes4.dex */
public class a extends h1 {
    public a(String str, long j16, int i16, String str2, String str3, String str4) {
        w wVar = new w();
        wVar.f413019d = str;
        wVar.f413020e = j16;
        wVar.f413021f = i16;
        wVar.f413022g = str2;
        wVar.f413023h = str3;
        wVar.f413024i = str4;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = wVar;
        lVar.f66575b = new x();
        lVar.f66577d = 1344;
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaapaysucc";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiAAPaySucc", "CgiAAPaySucc, bill_no: %s, pay_amount: %s, scene: %s, groupid: %s, out_trade_no: %s, trans_id: %s", wVar.f413019d, Long.valueOf(wVar.f413020e), Integer.valueOf(wVar.f413021f), wVar.f413022g, wVar.f413023h, wVar.f413024i);
    }
}
