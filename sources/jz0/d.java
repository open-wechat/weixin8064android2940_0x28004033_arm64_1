package jz0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;

/* loaded from: classes2.dex */
public class d extends h1 {
    public d(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        wq4.d dVar = new wq4.d();
        dVar.f396911d = str;
        dVar.f396912e = str2;
        lVar.f66574a = dVar;
        lVar.f66575b = new wq4.e();
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaaclosenotify";
        lVar.f66577d = 1672;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiCloseAAUrgeNotify", "CgiCloseAAUrgeNotify, billNo: %s, chatroom: %s", str, str2);
    }
}
