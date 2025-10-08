package dv0;

import com.tencent.mm.modelmulti.BizScreenshotMsgInfo;
import com.tencent.mm.storage.i8;

/* loaded from: classes3.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final BizScreenshotMsgInfo a(un4.e eVar) {
        if (eVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizScreenshotMsgInfo", "from, msgSrcWxaInfo is null", null);
            return null;
        }
        String strP = eVar.p();
        if (strP == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizScreenshotMsgInfo", "from, imageID is null", null);
            return null;
        }
        String strK = eVar.k();
        if (strK == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizScreenshotMsgInfo", "from, articleUrl is null", null);
            return null;
        }
        Long lR = eVar.r();
        int iLongValue = lR != null ? (int) lR.longValue() : -1;
        Long lM = eVar.m();
        long jLongValue = lM != null ? lM.longValue() : -1L;
        Long lS = eVar.s();
        long jLongValue2 = lS != null ? lS.longValue() : -1L;
        Long lO = eVar.o();
        return new BizScreenshotMsgInfo(strP, strK, iLongValue, jLongValue, jLongValue2, lO != null ? lO.longValue() : -1L);
    }

    public final BizScreenshotMsgInfo b(i8 msgInfo) {
        kotlin.jvm.internal.o.g(msgInfo, "msgInfo");
        BizScreenshotMsgInfo bizScreenshotMsgInfoC = c(msgInfo.j());
        if (bizScreenshotMsgInfoC != null) {
            return bizScreenshotMsgInfoC;
        }
        return null;
    }

    public final BizScreenshotMsgInfo c(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        un4.e eVar = new un4.e();
        eVar.fromXml(str);
        return a(eVar);
    }
}
