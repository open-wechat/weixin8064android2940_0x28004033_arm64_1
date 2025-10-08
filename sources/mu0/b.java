package mu0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.TimeZone;
import rg0.j1;

/* loaded from: classes4.dex */
public abstract class b {
    public static boolean a(String str) {
        if (x8.K0(str)) {
            return false;
        }
        try {
            int iB = b();
            for (String str2 : str.split(";")) {
                String[] strArrSplit = str2.split("-");
                String[] strArrSplit2 = strArrSplit[0].split(":");
                int iD1 = (x8.D1(strArrSplit2[0], 0) * 60) + x8.D1(strArrSplit2[1], 0);
                String[] strArrSplit3 = strArrSplit[1].split(":");
                int iD12 = (x8.D1(strArrSplit3[0], 0) * 60) + x8.D1(strArrSplit3[1], 0);
                if (iD1 >= iD12 ? !((iB > 1440 || iB < iD1) && (iB >= iD12 || iB < 0)) : !(iB >= iD12 || iB < iD1)) {
                    return true;
                }
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.BusyTimeControlLogic", e16, "", new Object[0]);
            m2.e("MicroMsg.BusyTimeControlLogic", "checkNeedToControl error : " + e16.toString(), null);
        }
        return false;
    }

    public static int b() {
        String[] strArrSplit = new SimpleDateFormat("HH:mm").format(new Date()).split(":");
        int iD1 = ((x8.D1(strArrSplit[0], 0) * 60) + x8.D1(strArrSplit[1], 0)) - ((((int) (((int) (TimeZone.getDefault().getRawOffset() / 60000)) / 60)) - 8) * 60);
        return iD1 < 0 ? iD1 + 1440 : iD1 >= 1440 ? iD1 - 1440 : iD1;
    }

    public static boolean c() {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("C2CImgNotAutoDownloadTimeRange");
        m2.j("MicroMsg.BusyTimeControlLogic", "C2CImgNotAutoDownloadTimeRange value: " + strD, null);
        return a(strD);
    }
}
