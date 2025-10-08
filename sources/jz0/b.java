package jz0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.y;
import wq4.z;

/* loaded from: classes4.dex */
public class b extends h1 {
    public b(String str, String str2, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        y yVar = new y();
        yVar.f414779d = str;
        yVar.f414780e = str2;
        yVar.f414781f = i16;
        lVar.f66574a = yVar;
        lVar.f66575b = new z();
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaapayurge";
        lVar.f66577d = 1644;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiAAPayUrge", "CgiAAPayUrge, billNo: %s, chatroom: %s, scene: %s", str, str2, Integer.valueOf(i16));
    }
}
