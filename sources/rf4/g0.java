package rf4;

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
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import pb0.a3;
import wq4.gu4;

/* loaded from: classes10.dex */
public class g0 {

    /* renamed from: a */
    public static g0 f345028a;

    /* renamed from: b */
    public static wq4.r1 f345029b;

    /* renamed from: c */
    public static long f345030c;

    public g0() {
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(y2.USERINFO_WALLET_LBS_REPORT_CONFIG_STRING_SYNC, "");
        m2.j("MicroMsg.GpsReportHelper", "GpsReportHelper " + str, null);
        if (x8.K0(str)) {
            return;
        }
        try {
            new JSONArray(str);
        } catch (JSONException e16) {
            m2.n("MicroMsg.GpsReportHelper", e16, "", new Object[0]);
            m2.e("MicroMsg.GpsReportHelper", "parse lbs config error", e16);
        }
    }

    public static synchronized List a(Context context) {
        LinkedList linkedList;
        int mnc;
        linkedList = new LinkedList();
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        try {
            List<CellInfo> list = (List) ie0.a.j(telephonyManager, "com/tencent/mm/plugin/wallet_core/model/GpsReportHelper", "getExtraCellInfoList", "(Landroid/content/Context;)Ljava/util/List;", "android/telephony/TelephonyManager", "getAllCellInfo", "()Ljava/util/List;");
            if (list != null) {
                for (CellInfo cellInfo : list) {
                    f0 f0Var = new f0();
                    telephonyManager.getNetworkType();
                    if (cellInfo instanceof CellInfoGsm) {
                        CellSignalStrengthGsm cellSignalStrength = ((CellInfoGsm) cellInfo).getCellSignalStrength();
                        CellIdentityGsm cellIdentity = ((CellInfoGsm) cellInfo).getCellIdentity();
                        mnc = cellIdentity.getMnc();
                        f0Var.f345016c = "" + cellIdentity.getCid();
                        f0Var.f345014a = "" + cellIdentity.getMcc();
                        f0Var.f345015b = "" + cellIdentity.getMnc();
                        f0Var.f345017d = "" + cellIdentity.getLac();
                        f0Var.f345019f = "" + cellSignalStrength.getDbm();
                        cellInfo.isRegistered();
                        f0Var.f345022i = "" + cellIdentity.getArfcn();
                    } else if (cellInfo instanceof CellInfoCdma) {
                        CellSignalStrengthCdma cellSignalStrength2 = ((CellInfoCdma) cellInfo).getCellSignalStrength();
                        CellIdentityCdma cellIdentity2 = ((CellInfoCdma) cellInfo).getCellIdentity();
                        mnc = cellIdentity2.getSystemId();
                        f0Var.f345016c = "" + cellIdentity2.getBasestationId();
                        f0Var.f345015b = "" + cellIdentity2.getSystemId();
                        f0Var.f345017d = "" + cellIdentity2.getNetworkId();
                        f0Var.f345019f = "" + cellSignalStrength2.getDbm();
                        cellInfo.isRegistered();
                    } else if (cellInfo instanceof CellInfoLte) {
                        CellSignalStrengthLte cellSignalStrength3 = ((CellInfoLte) cellInfo).getCellSignalStrength();
                        CellIdentityLte cellIdentity3 = ((CellInfoLte) cellInfo).getCellIdentity();
                        mnc = cellIdentity3.getMnc();
                        f0Var.f345016c = "" + cellIdentity3.getCi();
                        f0Var.f345014a = "" + cellIdentity3.getMcc();
                        f0Var.f345015b = "" + cellIdentity3.getMnc();
                        f0Var.f345018e = "" + cellIdentity3.getTac();
                        f0Var.f345019f = "" + cellSignalStrength3.getDbm();
                        cellInfo.isRegistered();
                        f0Var.f345020g = "" + cellIdentity3.getEarfcn();
                    } else if (cellInfo instanceof CellInfoWcdma) {
                        CellSignalStrengthWcdma cellSignalStrength4 = ((CellInfoWcdma) cellInfo).getCellSignalStrength();
                        CellIdentityWcdma cellIdentity4 = ((CellInfoWcdma) cellInfo).getCellIdentity();
                        mnc = cellIdentity4.getMnc();
                        f0Var.f345016c = "" + cellIdentity4.getCid();
                        f0Var.f345014a = "" + cellIdentity4.getMcc();
                        f0Var.f345015b = "" + cellIdentity4.getMnc();
                        f0Var.f345017d = "" + cellIdentity4.getLac();
                        f0Var.f345019f = "" + cellSignalStrength4.getDbm();
                        cellInfo.isRegistered();
                        f0Var.f345021h = "" + cellIdentity4.getUarfcn();
                    } else {
                        m2.j("MicroMsg.GpsReportHelper", "Unknown type of cell signal!\n ClassName: " + cellInfo.getClass().getSimpleName() + "\n ToString: " + cellInfo.toString(), null);
                        mnc = 0;
                    }
                    if (mnc != Integer.MAX_VALUE) {
                        linkedList.add(f0Var);
                    }
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.GpsReportHelper", "loadCellInfo: Unable to obtain cell signal information: ", e16);
        }
        return linkedList;
    }

    public static wq4.r1 b() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jCurrentTimeMillis - f345030c > 300) {
            e();
            f345030c = jCurrentTimeMillis;
        }
        return f345029b;
    }

    public static gu4 c() {
        if (f345029b == null) {
            return null;
        }
        gu4 gu4Var = new gu4();
        wq4.r1 r1Var = f345029b;
        gu4Var.f400302e = r1Var.f408628e;
        gu4Var.f400301d = r1Var.f408627d;
        gu4Var.f400303f = r1Var.f408629f;
        gu4Var.f400304g = r1Var.f408630g;
        gu4Var.f400305h = r1Var.f408631h;
        gu4Var.f400309o = r1Var.f408635o;
        gu4Var.f400306i = r1Var.f408632i;
        gu4Var.f400307m = r1Var.f408633m;
        gu4Var.f400308n = r1Var.f408634n;
        return gu4Var;
    }

    public static void d(int i16) {
        m2.j("MicroMsg.GpsReportHelper", "reflashLocationInfo " + i16, null);
        f345030c = System.currentTimeMillis() / 1000;
        if (g()) {
            return;
        }
        e();
        f345030c = System.currentTimeMillis() / 1000;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0389  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03c7 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e() {
        /*
            Method dump skipped, instructions count: 1086
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rf4.g0.e():void");
    }

    public static boolean f() {
        u1 u1VarP = ((a3) bv4.n0.c(a3.class)).Ma().p();
        boolean z16 = (u1VarP.f345152a & 8388608) > 0;
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_wxpay_cellinfo_report_switch, false);
        m2.j("MicroMsg.WalletSwitchConfig", "isReportCellInfo, ret = %s switchBit %s isSvrOpen:%s", Boolean.valueOf(z16), Integer.valueOf(u1VarP.f345152a), Boolean.valueOf(zNa));
        if (zNa) {
            return z16;
        }
        return false;
    }

    public static boolean g() {
        u1 u1VarP = ((a3) bv4.n0.c(a3.class)).Ma().p();
        boolean z16 = (u1VarP.f345152a & 8192) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isReportLocation, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(u1VarP.f345152a));
        return z16;
    }

    public static boolean h() {
        u1 u1VarP = ((a3) bv4.n0.c(a3.class)).Ma().p();
        boolean z16 = (u1VarP.f345152a & 262144) > 0;
        m2.j("MicroMsg.WalletSwitchConfig", "isReportWifiSSid, ret = %s switchBit %s", Boolean.valueOf(z16), Integer.valueOf(u1VarP.f345152a));
        return z16;
    }

    public static String i(String str) {
        try {
            return eo.r0.b(str, rv.f32703b);
        } catch (Exception e16) {
            m2.n("MicroMsg.GpsReportHelper", e16, "", new Object[0]);
            return str;
        }
    }
}
