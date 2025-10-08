package ws;

import bv4.n0;
import kotlin.jvm.internal.o;
import nx.l;
import ox.o1;
import xn4.s;

/* loaded from: classes7.dex */
public final class j extends us.a {
    @Override // qs.e
    public boolean a(g73.f simpleMsgInfo, xn4.h recordDataItem) {
        String strT;
        String nickname;
        dn4.f fVar;
        o.g(simpleMsgInfo, "simpleMsgInfo");
        o.g(recordDataItem, "recordDataItem");
        qn4.c cVar = new qn4.c();
        int i16 = simpleMsgInfo.f236587d;
        cVar.fromXml(simpleMsgInfo.getString(i16 + 13));
        l lVar = (l) ((o1) n0.c(o1.class));
        lVar.getClass();
        bn4.b bVarM = cVar.m();
        dn4.f fVar2 = bVarM != null ? (dn4.f) bVarM.getCustom(bVarM.f17155e + 55) : null;
        if (fVar2 == null || (strT = fVar2.t()) == null) {
            strT = "";
        }
        if (fVar2 == null || (nickname = fVar2.getNickname()) == null) {
            nickname = "";
        }
        String strIa = lVar.Ia(strT, nickname);
        int i17 = recordDataItem.f329097d;
        recordDataItem.set(i17 + 0, strIa);
        recordDataItem.set(i17 + 2, Integer.valueOf(simpleMsgInfo.getInteger(i16 + 5) == 111 ? 39 : 34));
        bn4.b bVarM2 = cVar.m();
        if (bVarM2 == null || (fVar = (dn4.f) bVarM2.getCustom(bVarM2.f17155e + 55)) == null) {
            return true;
        }
        s sVar = new s();
        String strM = fVar.m();
        if (strM == null) {
            strM = "";
        }
        sVar.x(strM);
        String nickname2 = fVar.getNickname();
        if (nickname2 == null) {
            nickname2 = "";
        }
        sVar.D(nickname2);
        String strO = fVar.o();
        if (strO == null) {
            strO = "";
        }
        sVar.y(strO);
        String appId = fVar.getAppId();
        if (appId == null) {
            appId = "";
        }
        sVar.u(appId);
        String path = fVar.getPath();
        if (path == null) {
            path = "";
        }
        sVar.E(path);
        String strK = fVar.k();
        if (strK == null) {
            strK = "";
        }
        sVar.w(strK);
        String strU = fVar.u();
        if (strU == null) {
            strU = "";
        }
        sVar.G(strU);
        String strP = fVar.p();
        if (strP == null) {
            strP = "";
        }
        sVar.A(strP);
        String strR = fVar.r();
        if (strR == null) {
            strR = "";
        }
        sVar.B(strR);
        String strS = fVar.s();
        if (strS == null) {
            strS = "";
        }
        sVar.C(strS);
        String finderUsername = fVar.getFinderUsername();
        sVar.z(finderUsername != null ? finderUsername : "");
        recordDataItem.C0(sVar);
        return true;
    }
}
