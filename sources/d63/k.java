package d63;

import android.content.Context;
import android.telephony.CellIdentityCdma;
import android.telephony.CellIdentityGsm;
import android.telephony.CellIdentityLte;
import android.telephony.CellIdentityWcdma;
import android.telephony.CellInfo;
import android.telephony.CellInfoCdma;
import android.telephony.CellInfoGsm;
import android.telephony.CellInfoLte;
import android.telephony.CellInfoWcdma;
import android.telephony.CellSignalStrengthCdma;
import android.telephony.CellSignalStrengthGsm;
import android.telephony.CellSignalStrengthLte;
import android.telephony.CellSignalStrengthWcdma;
import android.telephony.TelephonyManager;
import bv4.w;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import java.util.List;

@cv4.b
/* loaded from: classes10.dex */
public class k extends w {

    /* renamed from: d */
    public static final List f208405d = new LinkedList();

    /* renamed from: e */
    public static long f208406e = 0;

    public static synchronized List aa(Context context) {
        List<CellInfo> list;
        int mnc;
        List list2 = f208405d;
        if (((LinkedList) list2).size() > 0 && System.currentTimeMillis() - f208406e < 60000) {
            return list2;
        }
        f208406e = System.currentTimeMillis();
        ((LinkedList) list2).clear();
        try {
            list = (List) ie0.a.j((TelephonyManager) context.getSystemService("phone"), "com/tencent/mm/plugin/misc/impl/NetworkOptReport", "getExtraCellInfoList", "(Landroid/content/Context;)Ljava/util/List;", "android/telephony/TelephonyManager", "getAllCellInfo", "()Ljava/util/List;");
        } catch (Exception e16) {
            m2.e("MicroMsg.NetworkOptReport", "loadCellInfo: Unable to obtain cell signal information: ", e16);
        }
        if (list == null) {
            return f208405d;
        }
        for (CellInfo cellInfo : list) {
            j jVar = new j();
            if (cellInfo instanceof CellInfoGsm) {
                CellSignalStrengthGsm cellSignalStrength = ((CellInfoGsm) cellInfo).getCellSignalStrength();
                CellIdentityGsm cellIdentity = ((CellInfoGsm) cellInfo).getCellIdentity();
                mnc = cellIdentity.getMnc();
                jVar.f208400c = "" + cellIdentity.getCid();
                jVar.f208398a = "" + cellIdentity.getMcc();
                jVar.f208399b = "" + cellIdentity.getMnc();
                jVar.f208401d = "" + cellIdentity.getLac();
                jVar.f208403f = cellSignalStrength.getDbm();
                jVar.f208404g = cellInfo.isRegistered();
                jVar.f208402e = "gsm";
            } else if (cellInfo instanceof CellInfoCdma) {
                CellSignalStrengthCdma cellSignalStrength2 = ((CellInfoCdma) cellInfo).getCellSignalStrength();
                CellIdentityCdma cellIdentity2 = ((CellInfoCdma) cellInfo).getCellIdentity();
                mnc = cellIdentity2.getSystemId();
                jVar.f208400c = "" + cellIdentity2.getBasestationId();
                jVar.f208399b = "" + cellIdentity2.getSystemId();
                jVar.f208401d = "" + cellIdentity2.getNetworkId();
                jVar.f208403f = cellSignalStrength2.getDbm();
                jVar.f208404g = cellInfo.isRegistered();
                jVar.f208402e = "cdma";
            } else if (cellInfo instanceof CellInfoLte) {
                CellSignalStrengthLte cellSignalStrength3 = ((CellInfoLte) cellInfo).getCellSignalStrength();
                CellIdentityLte cellIdentity3 = ((CellInfoLte) cellInfo).getCellIdentity();
                mnc = cellIdentity3.getMnc();
                jVar.f208400c = "" + cellIdentity3.getCi();
                jVar.f208398a = "" + cellIdentity3.getMcc();
                jVar.f208399b = "" + cellIdentity3.getMnc();
                jVar.f208401d = "" + cellIdentity3.getTac();
                jVar.f208403f = cellSignalStrength3.getDbm();
                jVar.f208404g = cellInfo.isRegistered();
                jVar.f208402e = "lte";
            } else if (cellInfo instanceof CellInfoWcdma) {
                CellSignalStrengthWcdma cellSignalStrength4 = ((CellInfoWcdma) cellInfo).getCellSignalStrength();
                CellIdentityWcdma cellIdentity4 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                mnc = cellIdentity4.getMnc();
                jVar.f208400c = "" + cellIdentity4.getCid();
                jVar.f208398a = "" + cellIdentity4.getMcc();
                jVar.f208399b = "" + cellIdentity4.getMnc();
                jVar.f208401d = "" + cellIdentity4.getLac();
                jVar.f208403f = cellSignalStrength4.getDbm();
                jVar.f208404g = cellInfo.isRegistered();
                jVar.f208402e = "wcdma";
            } else {
                m2.j("MicroMsg.NetworkOptReport", "Unknown type of cell signal!\n ClassName: " + cellInfo.getClass().getSimpleName() + "\n ToString: " + cellInfo.toString(), null);
                mnc = 0;
            }
            if (jVar.f208399b.length() == 1) {
                jVar.f208399b = "0" + jVar.f208399b;
            }
            if (mnc != Integer.MAX_VALUE) {
                ((LinkedList) f208405d).add(jVar);
            }
        }
        return f208405d;
    }
}
