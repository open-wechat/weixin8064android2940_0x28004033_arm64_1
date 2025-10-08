package pt;

import bv4.w;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import mu0.o;
import rg0.j1;

@cv4.b
/* loaded from: classes4.dex */
public class a extends w implements qt.e {
    public boolean aa(PInt pInt, PInt pInt2) {
        o.da().getClass();
        pInt.value = 0;
        int iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SIGHTAutoLoadNetwork"), 1);
        pInt2.value = iO;
        if (iO == 3) {
            m2.j("MicroMsg.SubCoreAutoDownload", "user settings can not auto download SNS short video[AD]", null);
            return false;
        }
        boolean zY = w4.y(a3.f181960a);
        if (iO == 2 && !zY) {
            m2.j("MicroMsg.SubCoreAutoDownload", "it is not wifi now, and status_only_wifi, not auto download SNS short video[AD].", null);
            return false;
        }
        if (w4.o(a3.f181960a)) {
            m2.j("MicroMsg.SubCoreAutoDownload", "it is 2G now, can not auto download SNS short video[AD].", null);
            return false;
        }
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SnsAdSightNotAutoDownloadTimeRange");
        m2.j("MicroMsg.BusyTimeControlLogic", "isSnsAdSightNotAutoDownload value: " + strD, null);
        if (!mu0.b.a(strD)) {
            m2.j("MicroMsg.SubCoreAutoDownload", "skip all not auto download case, then auto download[AD].", null);
            return true;
        }
        m2.j("MicroMsg.SubCoreAutoDownload", "it is busy time now, can not auto(but need check again) download SNS short video[AD]", null);
        pInt.value = iO == 2 ? 2 : 1;
        return false;
    }

    public boolean da() {
        o.da().getClass();
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SnsImgPreLoadingAroundTimeLimit");
        m2.j("MicroMsg.BusyTimeControlLogic", "SnsImgPreLoadingAroundTimeLimit value: " + strD, null);
        if (mu0.b.a(strD)) {
            m2.j("MicroMsg.SubCoreAutoDownload", "it is busy time now, can not auto download SNS image.", null);
            return false;
        }
        m2.j("MicroMsg.SubCoreAutoDownload", "it is not busy time, can auto download SNS image.", null);
        return true;
    }
}
