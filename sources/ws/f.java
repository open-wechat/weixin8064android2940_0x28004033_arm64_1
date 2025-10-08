package ws;

import kotlin.jvm.internal.o;
import xn4.r;

/* loaded from: classes7.dex */
public final class f extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String nickname;
        dn4.d dVar;
        dn4.d dVar2;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        cVar.fromXml(simpleMsgInfo.getString(simpleMsgInfo.f236587d + 13));
        bn4.b bVarM = cVar.m();
        if (bVarM == null || (dVar2 = (dn4.d) bVarM.getCustom(bVarM.f17155e + 56)) == null || (nickname = dVar2.getNickname()) == null) {
            nickname = "";
        }
        int i16 = recordDataItem.f329097d;
        recordDataItem.set(i16 + 0, nickname);
        recordDataItem.set(i16 + 2, 41);
        bn4.b bVarM2 = cVar.m();
        if (bVarM2 == null || (dVar = (dn4.d) bVarM2.getCustom(bVarM2.f17155e + 56)) == null) {
            return true;
        }
        r rVar = new r();
        String username = dVar.getUsername();
        if (username == null) {
            username = "";
        }
        rVar.x(username);
        String nickname2 = dVar.getNickname();
        if (nickname2 == null) {
            nickname2 = "";
        }
        rVar.w(nickname2);
        String strO = dVar.o();
        if (strO == null) {
            strO = "";
        }
        rVar.t(strO);
        String strM = dVar.m();
        if (strM == null) {
            strM = "";
        }
        rVar.s(strM);
        rVar.r(dVar.k());
        String strR = dVar.r();
        rVar.u(strR != null ? strR : "");
        recordDataItem.B0(rVar);
        return true;
    }
}
