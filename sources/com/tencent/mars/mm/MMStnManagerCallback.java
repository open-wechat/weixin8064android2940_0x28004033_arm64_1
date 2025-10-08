package com.tencent.mars.mm;

import android.app.ActivityManager;
import android.os.Process;
import android.text.TextUtils;
import com.google.android.gms.measurement.AppMeasurement;
import com.hilive.mediasdk.SdkInfo;
import com.tencent.ilink.auth.FaceExtVerifyType;
import com.tencent.mapsdk.internal.km;
import com.tencent.mars.Mars2;
import com.tencent.mars.comm.AndroidCertVerifyResult;
import com.tencent.mars.comm.X509Util;
import com.tencent.mars.mm.MMLiveSpeedTestInterfaces;
import com.tencent.mars.mm.MMLogic;
import com.tencent.mars.mm.MMStnManager;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.compatible.util.Exif;
import com.tencent.mm.network.c1;
import com.tencent.mm.network.e2;
import com.tencent.mm.plugin.appbrand.jsapi.a6;
import com.tencent.mm.plugin.appbrand.jsapi.advertise.e;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.q;
import com.tencent.mm.plugin.appbrand.jsapi.appdownload.x;
import com.tencent.mm.plugin.appbrand.jsapi.audio.i0;
import com.tencent.mm.plugin.appbrand.jsapi.auth.f2;
import com.tencent.mm.plugin.appbrand.jsapi.bio.face.h;
import com.tencent.mm.plugin.appbrand.jsapi.ecs.jsapi.v;
import com.tencent.mm.plugin.appbrand.jsapi.fakenative.f;
import com.tencent.mm.plugin.appbrand.jsapi.finder.d0;
import com.tencent.mm.plugin.appbrand.jsapi.finder.e1;
import com.tencent.mm.plugin.appbrand.jsapi.ge;
import com.tencent.mm.plugin.appbrand.jsapi.lbs.t0;
import com.tencent.mm.plugin.appbrand.jsapi.nc;
import com.tencent.mm.plugin.appbrand.jsapi.pay.n;
import com.tencent.mm.plugin.appbrand.jsapi.sensor.u;
import com.tencent.mm.plugin.appbrand.jsapi.share.b0;
import com.tencent.mm.plugin.appbrand.jsapi.share.k1;
import com.tencent.mm.plugin.appbrand.jsapi.share.o1;
import com.tencent.mm.plugin.appbrand.jsapi.storage.e0;
import com.tencent.mm.plugin.appbrand.jsapi.storage.l;
import com.tencent.mm.plugin.appbrand.jsapi.storage.m;
import com.tencent.mm.plugin.appbrand.jsapi.w4;
import com.tencent.mm.plugin.appbrand.jsapi.wb;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q9;
import com.tencent.mm.sdk.platformtools.u2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.nativecrash.NativeCrash;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import com.tencent.tmassistantsdk.common.TMAssistantDownloadSDKErrorCode;
import com.tencent.trtc.hardwareearmonitor.honor.HonorResultCode;
import com.tencent.wxmm.v2helper;
import d41.a;
import dx0.k;
import gd.b;
import gd.d;
import j61.j2;
import j61.n1;
import j61.s0;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import je0.c;
import p41.n0;
import q51.x1;
import s51.p;
import v61.o;
import wq4.uz5;
import wq4.vl5;
import wq4.xz5;
import x61.x0;
import y71.i;
import z41.s;

/* loaded from: classes11.dex */
public class MMStnManagerCallback implements MMStnManager.CallBack {
    public static int ACTION_ACK_ASYNC = -100;
    public static int ACTION_ACK_FAILED = 3;
    public static int ACTION_ACK_MALFORMED = 1;
    public static int ACTION_ACK_OK = 0;
    public static int ACTION_ACK_UNSUPPORTED = 2;
    public static final int MM_STAT_CGI_INFO = 1;
    public static final int MM_STAT_CGI_NETWORK_COST = 7;
    public static final int MM_STAT_DNS = 8;
    public static final int MM_STAT_LONGLINK_BUILD = 3;
    public static final int MM_STAT_LONGLINK_CONNECT = 4;
    public static final int MM_STAT_LONGLINK_DISCONNECT = 5;
    public static final int MM_STAT_LONGLINK_FUNC_CONNECT = 6;
    public static final int MM_STAT_NETWORK_UNREACHABLE = 2;
    public static final int MM_Stat_Local_GetHostByName = 11;
    public static final int MM_Stat_Network_Changed = 10;
    public static final int MM_Stat_Noop_Send = 9;
    private static String TAG = "MMStnManagerCallback";
    static final List<Integer> payCgis = Arrays.asList(385, 386, 387, Integer.valueOf(s0.CTRL_INDEX), Integer.valueOf(n1.CTRL_INDEX), 390, 391, 392, 393, 394, Integer.valueOf(d.CTRL_INDEX), 396, 397, 398, 399, 400, 401, 402, 403, 404, 405, 406, 410, Integer.valueOf(v2helper.EMethodSetPlayerPreCorrectCofOff), 461, 462, 463, Integer.valueOf(o1.CTRL_INDEX), Integer.valueOf(k1.CTRL_INDEX), Integer.valueOf(a6.CTRL_INDEX), 467, Integer.valueOf(p.CTRL_INDEX), Integer.valueOf(i.CTRL_INDEX), 470, 471, Integer.valueOf(u.CTRL_INDEX), 473, Integer.valueOf(q.CTRL_INDEX), Integer.valueOf(x.CTRL_INDEX), Integer.valueOf(e.CTRL_INDEX), Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.bio.face.e.CTRL_INDEX), 478, Integer.valueOf(v2helper.EMethodSetCarplayOff), Integer.valueOf(h.CTRL_INDEX), Integer.valueOf(e0.CTRL_INDEX), Integer.valueOf(l.CTRL_INDEX), Integer.valueOf(m.CTRL_INDEX), 508, 509, 514, 524, 525, Integer.valueOf(x1.CTRL_INDEX), Integer.valueOf(x0.CTRL_INDEX), 565, 566, 567, 568, 569, 570, 571, 573, 580, 583, Integer.valueOf(j2.CTRL_INDEX), Integer.valueOf(b.CTRL_INDEX), 586, 587, 588, Integer.valueOf(b0.CTRL_INDEX), Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.o1.CTRL_INDEX), 591, Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.fakenative.h.CTRL_INDEX), Integer.valueOf(f.CTRL_INDEX), 600, 606, Integer.valueOf(SdkInfo.ErrCode.kErrCodeFormatUnSupport), Integer.valueOf(com.tencent.mm.plugin.appbrand.weishi.i.CTRL_INDEX), Integer.valueOf(TMAssistantDownloadSDKErrorCode.DownloadSDKErrorCode_CLIENT_PROTOCOL_EXCEPTION), 844, 859, 1002, Integer.valueOf(TXLiveConstants.PUSH_EVT_ROOM_OUT), 1109, 1120, 1211, 1230, 1241, 1256, 1257, 1259, Integer.valueOf(w4.CTRL_INDEX), Integer.valueOf(o.CTRL_INDEX), Integer.valueOf(e1.CTRL_INDEX), Integer.valueOf(s91.b.CTRL_INDEX), 1280, 1281, Integer.valueOf(s.CTRL_INDEX), Integer.valueOf(n.CTRL_INDEX), 1304, 1305, 1317, Integer.valueOf(i0.CTRL_INDEX), Integer.valueOf(v61.s.CTRL_INDEX), 1323, 1324, 1335, 1336, 1338, 1340, 1344, 1348, Integer.valueOf(nc.CTRL_INDEX), 1370, Integer.valueOf(a.CTRL_INDEX), 1376, 1378, 1380, Integer.valueOf(n0.CTRL_INDEX), 1385, 1386, Integer.valueOf(d0.CTRL_INDEX), Integer.valueOf(dx0.d.CTRL_INDEX), Integer.valueOf(k.CTRL_INDEX), 1477, 1488, 1495, Integer.valueOf(v.CTRL_INDEX), 1502, 1503, Integer.valueOf(t0.CTRL_INDEX), Integer.valueOf(d51.i.CTRL_INDEX), 1506, Integer.valueOf(f2.CTRL_INDEX), 1508, Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.bio.face.m.CTRL_INDEX), 1510, 1511, 1512, Integer.valueOf(com.tencent.mm.plugin.appbrand.jsapi.game.h.CTRL_INDEX), 1514, 1515, 1516, 1517, Integer.valueOf(com.tencent.mm.minigame.download.mmdownloader.b.CTRL_INDEX), Integer.valueOf(com.tencent.mm.minigame.download.mmdownloader.f.CTRL_INDEX), 1527, 1529, 1530, 1531, 1535, Integer.valueOf(wb.CTRL_INDEX), 1537, 1540, 1542, 1543, 1544, 1545, 1551, 1552, 1554, 1555, 1556, 1558, 1559, 1560, 1561, 1562, 1563, 1564, 1565, 1566, 1568, 1569, 1570, 1571, 1572, 1573, 1574, 1575, 1577, 1579, 1580, 1581, 1582, 1584, 1585, 1586, 1588, 1589, 1590, 1591, 1592, 1593, 1594, 1595, 1596, 1597, 1598, 1599, 1600, 1601, 1602, 1603, 1604, 1605, 1606, 1607, 1608, 1610, 1612, 1613, 1614, 1616, 1617, 1618, 1622, 1623, 1624, 1625, 1628, 1629, 1630, 1631, 1633, 1638, 1639, 1640, 1641, 1643, 1644, 1645, 1647, 1648, 1649, 1650, 1652, 1653, 1654, 1655, 1656, 1659, 1663, 1664, 1665, 1666, 1667, 1668, 1669, 1672, 1674, 1675, 1676, 1679, 1680, 1682, 1684, 1685, 1686, 1688, 1689, 1691, 1692, 1694, 1695, 1697, 1698, 1699, 1724, 1725, 1735, 1736, 1737, 1742, 1752, 1753, 1754, 1767, 1768, 1769, 1770, 1773, 1779, 1782, 1786, 1800, 1805, 1809, Integer.valueOf(HonorResultCode.PERMISSION_CHECK_REJECT), 1813, 1820, 1827, 1830, 1836, 1837, 1855, 1859, Integer.valueOf(NativeCrash.DEFAULT_SHORT_FLAGS), 1878, 1888, 1891, 1903, 1904, 1906, 1907, 1914, 1916, 1917, 1922, 1923, 1930, 1950, 1953, 1958, 1960, 1963, 1964, 1965, 1966, 1967, 1970, 1971, 1972, 1973, 1976, 1978, 1979, 1981, Integer.valueOf(Exif.PARSE_EXIF_ERROR_NO_EXIF), Integer.valueOf(Exif.PARSE_EXIF_ERROR_UNKNOWN_BYTEALIGN), Integer.valueOf(Exif.PARSE_EXIF_ERROR_CORRUPT), 1986, 1987, 1988, 1990, 1992, 1993, 1997, Integer.valueOf(FaceExtVerifyType.kFaceExtVerifyType_WxPay_End_VALUE), 2501, 2504, 2505, 2506, 2507, 2508, 2512, 2514, 2515, 2516, 2519, 2520, 2527, 2529, 2532, 2533, 2541, 2542, 2544, 2545, 2547, 2549, 2551, 2553, 2554, 2556, 2557, 2561, 2562, 2565, 2567, 2568, 2570, 2573, 2576, 2581, 2584, 2585, 2589, 2590, 2595, 2598, 2607, 2609, 2612, 2613, 2614, 2615, 2616, 2618, 2620, 2621, 2622, 2626, 2628, 2629, 2630, 2632, 2633, 2635, 2642, 2652, 2654, 2655, 2658, 2659, 2661, 2662, 2663, 2665, 2666, 2668, 2671, 2672, 2673, 2675, 2677, 2680, 2682, 2685, 2686, 2687, 2689, 2693, 2694, 2696, 2697, 2699, 2702, 2704, 2705, 2708, 2713, 2714, 2715, 2719, 2720, 2722, 2724, 2725, 2726, 2728, 2730, 2732, 2736, 2737, 2739, 2740, 2741, 2742, 2745, 2750, 2752, 2753, 2755, 2756, 2760, 2764, 2765, 2767, 2773, 2774, 2780, 2783, 2784, 2786, 2791, 2796, 2797, 2798, 2800, 2801, 2803, 2806, 2807, 2811, 2814, 2815, 2817, 2820, 2821, 2823, 2824, 2825, 2826, 2828, 2840, 2841, 2844, 2845, 2847, 2848, 2849, 2850, 2851, 2852, 2853, 2856, 2858, 2860, 2861, 2862, 2863, 2867, 2868, 2870, 2871, 2872, 2876, 2878, 2880, 2882, 2886, 2887, 2888, 2892, 2894, 2896, 2901, 2907, 2910, 2911, 2916, 2923, 2924, 2925, 2926, 2927, 2928, 2929, 2930, 2931, 2935, 2938, 2939, 2941, 2952, 2956, 2958, 2960, 2961, 2969, 2970, 2971, 2976, 2980, 2983, 2984, 2987, 2990, 2992, 2993, 2996, 2997, 3505, 3521, 3555, 3570, 3572, 3573, 3584, 3591, 3634, 3651, 3665, 3671, 3708, 3730, 3766, 3768, 3774, 3780, 3781, 3795, 3801, 3857, 3858, 3885, 3920, 3962, 3989);
    private byte _hellAccFlag_;
    public u2 UUID_CACHE = new u2(100);
    private int totalWifiRecv = 0;
    private int totalWifiSend = 0;
    private int totalMobileRecv = 0;
    private int totalMobileSend = 0;
    private long lastReportTime = 0;
    private final Set<com.tencent.mm.network.b0> netCallbacks = new HashSet();

    /* renamed from: l, reason: collision with root package name */
    private final Lock f33948l = new ReentrantLock();

    private String exception2String(Exception exc) {
        StringWriter stringWriter = new StringWriter();
        exc.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private int getPidByProcessName(String str) {
        if (x8.K0(str)) {
            m2.j(TAG, "getPicByProcessName() processName == null", null);
            return -1;
        }
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                m2.j(TAG, "getPicByProcessName() processes == null", null);
                return -1;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    return runningAppProcessInfo.pid;
                }
            }
            return -1;
        } catch (Exception e16) {
            m2.e(TAG, "getPidByProcessName() %s %s %s", str, e16.getClass().getSimpleName(), e16.getMessage());
            return -1;
        }
    }

    private void killMainProcess() {
        int pidByProcessName = getPidByProcessName(z9.f182649a);
        String str = TAG;
        Integer numValueOf = Integer.valueOf(pidByProcessName);
        boolean z16 = x8.f182599a;
        m2.e(str, "killPushProcess() pid = %s, stack[%s]", numValueOf, new c4());
        killProcess(pidByProcessName);
    }

    private void killProcess(int i16) {
        try {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mars/mm/MMStnManagerCallback", "killProcess", "(I)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mars/mm/MMStnManagerCallback", "killProcess", "(I)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        } catch (Exception e16) {
            m2.e(TAG, "killProcess %s, %s %s", Integer.valueOf(i16), e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$OnActionNotify$0(byte[] bArr) {
        com.tencent.mm.network.u2.f().a(326, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$OnActionNotify$1(byte[] bArr) {
        com.tencent.mm.network.u2.f().a(327, bArr);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$OnActionNotify$2(byte[] bArr) {
        com.tencent.mm.network.u2.f().a(328, bArr);
    }

    private boolean needNotifyDeveloper() {
        String str = z.f182616a;
        return false;
    }

    private void notifyPayCgiDeveloper(String str, String str2) {
        needNotifyDeveloper();
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int OnActionNotify(String str, long j16, final byte[] bArr, byte[] bArr2, final byte[] bArr3, final long j17) {
        m2.j(TAG, "[OnActionNotify] code: %d, uuid: %s, taskid:%d", Long.valueOf(j16), str, Long.valueOf(j17));
        try {
        } catch (Exception e16) {
            m2.e(TAG, "[OnActionNotify] e: " + e16.getMessage(), null);
        }
        if (this.UUID_CACHE.k(str) && j16 != 5) {
            m2.j(TAG, "[OnActionNotify] uuid = " + str + ", is Repeated", null);
            return ACTION_ACK_OK;
        }
        this.UUID_CACHE.put(str, str);
        if (j16 == 2) {
            if (bArr != null) {
                com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.5
                    @Override // java.lang.Runnable
                    public void run() {
                        com.tencent.mm.network.u2.f().a(km.f31538e, bArr);
                    }
                });
            }
            return ACTION_ACK_OK;
        }
        if (j16 == 4) {
            if (bArr != null) {
                com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.6
                    @Override // java.lang.Runnable
                    public void run() {
                        com.tencent.mm.network.u2.f().a(322, bArr);
                    }
                });
            }
            return ACTION_ACK_OK;
        }
        if (j16 == 7) {
            if (bArr != null) {
                com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.7
                    @Override // java.lang.Runnable
                    public void run() {
                        com.tencent.mm.network.u2.f().a(ge.CTRL_INDEX, bArr);
                    }
                });
            }
            return ACTION_ACK_OK;
        }
        if (j16 == 5) {
            if (bArr == null) {
                return ACTION_ACK_FAILED;
            }
            com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.8
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        vl5 vl5Var = new vl5();
                        vl5Var.f412619d = g.b(bArr);
                        vl5Var.f412620e = g.b(bArr3);
                        vl5Var.f412621f = j17;
                        com.tencent.mm.network.u2.f().a(321, vl5Var.toByteArray());
                    } catch (IOException e17) {
                        m2.n(MMStnManagerCallback.TAG, e17, null, new Object[0]);
                    }
                }
            });
            return ACTION_ACK_ASYNC;
        }
        if (j16 == 8) {
            if (bArr != null) {
                com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback$$a
                    @Override // java.lang.Runnable
                    public final void run() {
                        MMStnManagerCallback.lambda$OnActionNotify$0(bArr);
                    }
                });
            }
            return ACTION_ACK_OK;
        }
        if (j16 == 9) {
            if (bArr != null) {
                com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback$$b
                    @Override // java.lang.Runnable
                    public final void run() {
                        MMStnManagerCallback.lambda$OnActionNotify$1(bArr);
                    }
                });
            }
            return ACTION_ACK_OK;
        }
        if (j16 == 11) {
            if (bArr != null) {
                com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        MMStnManagerCallback.lambda$OnActionNotify$2(bArr);
                    }
                });
            }
            return ACTION_ACK_OK;
        }
        return ACTION_ACK_UNSUPPORTED;
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int ackActionNotify(String str, long j16, int i16) {
        m2.j(TAG, "action notify task=" + j16 + ",result=" + i16, null);
        return ((MMStnManager) Mars2.getContext().getManager(MMStnManager.class)).mmAckActionNotify(str, j16, i16);
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void addMMNetCommonCallback(com.tencent.mm.network.b0 b0Var) {
        if (b0Var == null) {
            m2.s(TAG, "add net callback is null", null);
            return;
        }
        this.f33948l.lock();
        this.netCallbacks.add(b0Var);
        this.f33948l.unlock();
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int buf2Resp(int i16, Object obj, String str, byte[] bArr, int[] iArr, int[] iArr2, int i17, int[] iArr3) {
        if (com.tencent.mm.network.u2.h() == null) {
            m2.e(TAG, "mars2 buf2Resp NetTaskAdapter is empty.", null);
            return -1;
        }
        int i18 = iArr[0];
        int i19 = iArr2[0];
        int i26 = iArr3[0];
        try {
            return com.tencent.mm.network.u2.h().a(i16, obj, bArr, iArr, iArr2, i17, iArr3);
        } catch (Exception e16) {
            m2.e(TAG, exception2String(e16), null);
            return -1;
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int doCertificateVerify(String str, byte[][] bArr) {
        m2.j(TAG, "certifivate verify for %s", str);
        try {
            AndroidCertVerifyResult androidCertVerifyResultVerifyServerCertificates = X509Util.verifyServerCertificates(bArr, "RSA", str);
            m2.j(TAG, "host %s verify result %d, isknownroots %b", str, Integer.valueOf(androidCertVerifyResultVerifyServerCertificates.getStatus()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot()));
            return androidCertVerifyResultVerifyServerCertificates.getStatus();
        } catch (IllegalArgumentException e16) {
            m2.e(TAG, e16.getLocalizedMessage(), null);
            return -1;
        } catch (KeyStoreException e17) {
            m2.e(TAG, e17.getLocalizedMessage(), null);
            return -1;
        } catch (NoSuchAlgorithmException e18) {
            m2.e(TAG, e18.getLocalizedMessage(), null);
            return -1;
        } catch (Exception e19) {
            m2.e(TAG, e19.getLocalizedMessage(), null);
            return -1;
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int doLiveSpeedTest(String str, int i16, int i17, int i18, int i19, byte[] bArr, byte[] bArr2, c1 c1Var) {
        return MMLiveSpeedTestInterfaces.getInstance().doLiveSpeedTest(str, i16, i17, i18, i19, bArr, bArr2, c1Var);
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void doNetIdRequest() {
        com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.10
            @Override // java.lang.Runnable
            public void run() {
                com.tencent.mm.network.u2.f().a(6238, null);
            }
        });
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public String getCurLanguage() {
        try {
            return k2.d();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int getHostByName(String str, List<String> list) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        GetDnsReturn getDnsReturn = new GetDnsReturn();
        ((MMStnManager) Mars2.getContext().getManager(MMStnManager.class)).getHostIps(str, getDnsReturn);
        for (int i16 = 0; i16 < getDnsReturn.length; i16++) {
            list.add(getDnsReturn.aryIps[i16]);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        MMLogic.ReportInfo reportInfo = new MMLogic.ReportInfo();
        reportInfo.actionId = 11L;
        reportInfo.beginTime = jCurrentTimeMillis;
        reportInfo.endTime = jCurrentTimeMillis2;
        reportInfo.clientIp = str;
        reportInfo.f33947ip = getDnsReturn.length > 0 ? getDnsReturn.aryIps[0] : "0.0.0.0";
        reportStat(reportInfo);
        return getDnsReturn.type;
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public String getIntegerExpt() {
        m2.e(TAG, "getIntegerExpt has not been implemented on android", null);
        return "";
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int getJavaActionId(long j16) {
        switch ((int) j16) {
            case 1:
                return 10955;
            case 2:
                return 10104;
            case 3:
                return 10103;
            case 4:
                return 10105;
            case 5:
                return 10102;
            case 6:
                return 10101;
            case 7:
                return 1105;
            case 8:
                return 10428;
            case 9:
                return -1;
            case 10:
                return -2;
            case 11:
                return -3;
            default:
                return 0;
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int getLogIdSubType(long j16, String str) throws NumberFormatException {
        if (j16 == 11108) {
            try {
                if (payCgis.contains(Integer.valueOf(Integer.parseInt(str)))) {
                    return 1;
                }
            } catch (Exception unused) {
            }
        }
        return 0;
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int getSnsIpsForScene(List<String> list, boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        GetDnsReturn getDnsReturn = new GetDnsReturn();
        ((MMStnManager) Mars2.getContext().getManager(MMStnManager.class)).getSnsIps(z16, getDnsReturn);
        for (int i16 = 0; i16 < getDnsReturn.length; i16++) {
            list.add(getDnsReturn.aryIps[i16]);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        MMLogic.ReportInfo reportInfo = new MMLogic.ReportInfo();
        reportInfo.actionId = 11L;
        reportInfo.beginTime = jCurrentTimeMillis;
        reportInfo.endTime = jCurrentTimeMillis2;
        reportInfo.clientIp = "mmsns.qpic.cn";
        reportInfo.f33947ip = getDnsReturn.length > 0 ? getDnsReturn.aryIps[0] : "0.0.0.0";
        reportStat(reportInfo);
        return getDnsReturn.type;
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int getSnsIpsForSceneWithHostName(List<String> list, String str, boolean z16) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        GetDnsReturn getDnsReturn = new GetDnsReturn();
        ((MMStnManager) Mars2.getContext().getManager(MMStnManager.class)).getSnsIpsWithHostName(str, z16, getDnsReturn);
        for (int i16 = 0; i16 < getDnsReturn.length; i16++) {
            list.add(getDnsReturn.aryIps[i16]);
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        MMLogic.ReportInfo reportInfo = new MMLogic.ReportInfo();
        reportInfo.actionId = 11L;
        reportInfo.beginTime = jCurrentTimeMillis;
        reportInfo.endTime = jCurrentTimeMillis2;
        reportInfo.clientIp = str;
        reportInfo.f33947ip = getDnsReturn.length > 0 ? getDnsReturn.aryIps[0] : "0.0.0.0";
        reportStat(reportInfo);
        return getDnsReturn.type;
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public String getUserIDCLocale() {
        try {
            return x8.P0(a3.f181960a) ? "HK" : "CN";
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int getXAgreementId() {
        int i16 = q9.f182457a;
        m2.j("C2Java", "MMLogic get xagreement id %s", Integer.valueOf(i16));
        return i16;
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public String ifUseNewNetId() {
        String strJ = qy1.d.g().j("clicfg_mars_use_new_netid", "1", false, true);
        m2.j("C2Java", "use new netid flag is " + strJ, null);
        return strJ == null ? "0" : strJ;
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public int isOverseasUser() {
        String strJ = qy1.d.g().j("clicfg_android_newdns_cn", "1", false, true);
        m2.j(TAG, "newdns use cn flag is " + strJ, null);
        if ("0".equals(strJ)) {
            return 1;
        }
        return x8.P0(a3.f181960a) ? 1 : 0;
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void networkAnalysisCallBack(int i16, int i17, boolean z16, String str) {
        m2.j(TAG, "networkAnalysisCallBack: status:%d, stage:%d, isDetectEnd:%b, kvInfo:%s", Integer.valueOf(i16), Integer.valueOf(i17), Boolean.valueOf(z16), str);
        try {
            com.tencent.mm.network.u2.c().f67872y.networkAnalysisCallBack(i16, i17, z16, str);
        } catch (Exception e16) {
            m2.n(TAG, e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void notifyNewSpeedTestReport(byte[] bArr, int i16, int i17, int i18, int i19, String str, int i26, String str2, int i27, int i28) {
        if (com.tencent.mm.network.u2.f() == null) {
            m2.e("C2Java", "notifyNewSpeedTestReport failed", null);
            return;
        }
        xz5 xz5Var = new xz5();
        xz5Var.f414771h = i16;
        xz5Var.f414772i = i17;
        xz5Var.f414773m = i18;
        xz5Var.f414774n = i19;
        xz5Var.f414767d = g.b(bArr);
        xz5Var.f414769f = "";
        xz5Var.f414768e = "";
        xz5Var.f414770g = "";
        if (i28 == 3) {
            xz5Var.f414768e = "dual";
        }
        uz5 uz5Var = new uz5();
        uz5 uz5Var2 = new uz5();
        uz5Var.f412118d = str;
        uz5Var.f412119e = i26;
        uz5Var2.f412118d = str2;
        uz5Var2.f412119e = i27;
        xz5Var.f414776p = uz5Var;
        xz5Var.f414775o = uz5Var2;
        new String(bArr);
        int length = bArr.length;
        int length2 = xz5Var.f414767d.f181696a.length;
        try {
            final byte[] byteArray = xz5Var.toByteArray();
            com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.4
                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.network.u2.f().a(v51.b.CTRL_INDEX, byteArray);
                }
            });
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("C2Java", "notifyNewSpeedTestReport :%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void notifyPayCgiNewDnsTagIncorrect(int i16, String str) {
        m2.e(TAG, "your pay cgi should not be marked with pay newdns tag, please verify and remove it, cgiId: %d, cgiUrl: %s", Integer.valueOf(i16), str);
        notifyPayCgiDeveloper("\u26a0\ufe0f\u652f\u4ed8cgi\u9519\u6253newdns\u4e1a\u52a1\u6807\u8bb0", String.format("\u652f\u4ed8cgi:[id: %d, url: %s] \u9519\u6253\u4e86newdns\u4e1a\u52a1\u6807\u8bb0\uff0c\u8bf7\u786e\u8ba4\u53bb\u6389\u6807\u8bb0\u540e\u518d\u884c\u6d4b\u8bd5\uff0c\u70b9\u51fb\u786e\u5b9a\u5c06\u9000\u51fa\u5fae\u4fe1", Integer.valueOf(i16), str));
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void notifyPayCgiNewDnsTagMiss(int i16, String str) {
        m2.e(TAG, "your pay cgi should be marked with pay newdns tag, please verify and add it, cgiId: %d, cgiUrl: %s", Integer.valueOf(i16), str);
        notifyPayCgiDeveloper("\u26a0\ufe0f\u652f\u4ed8cgi\u6f0f\u6253newdns\u4e1a\u52a1\u6807\u8bb0", String.format("\u652f\u4ed8cgi:[id: %d, url: %s] \u6f0f\u6253\u4e86newdns\u4e1a\u52a1\u6807\u8bb0\uff0c\u8bf7\u786e\u8ba4\u8865\u5145\u6807\u8bb0\u540e\u518d\u884c\u6d4b\u8bd5\uff0c\u70b9\u51fb\u786e\u5b9a\u5c06\u9000\u51fa\u5fae\u4fe1", Integer.valueOf(i16), str));
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void notifyStnWeaknet(final boolean z16) {
        com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.9
            @Override // java.lang.Runnable
            public void run() {
                byte[] bArr = new byte[1];
                if (z16) {
                    bArr[0] = 1;
                }
                com.tencent.mm.network.u2.f().a(10098, bArr);
            }
        });
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void onDisasterNodeNotify(String str) {
        e2.a(str);
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void onLiveSpeedTestCallback(MMLiveSpeedTestInterfaces.LiveSpeedTestResult liveSpeedTestResult, boolean z16) {
        MMLiveSpeedTestInterfaces.getInstance().onLiveSpeedTestCallback(liveSpeedTestResult, z16);
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void onOOBNotify(final String str) {
        m2.j("C2Java", "onOOBNotify:" + str, null);
        if (com.tencent.mm.network.u2.f() == null) {
            Assert.assertTrue(false);
            return;
        }
        try {
            com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.3
                @Override // java.lang.Runnable
                public void run() {
                    com.tencent.mm.network.u2.f().a(268369923, x8.K0(str) ? null : str.getBytes());
                }
            });
        } catch (Exception e16) {
            boolean z16 = x8.f182599a;
            m2.e("C2Java", "onOOBNotify :%s", c4.c(e16));
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void receiveWeakNetNotify(boolean z16, int i16) {
        this.f33948l.lock();
        try {
            try {
                for (com.tencent.mm.network.b0 b0Var : this.netCallbacks) {
                    if (b0Var != null) {
                        b0Var.Cd(z16, i16);
                    }
                }
            } catch (Exception e16) {
                String str = TAG;
                boolean z17 = x8.f182599a;
                m2.e(str, "receiveWeakNetNotify : %s", c4.c(e16));
            }
        } finally {
            this.f33948l.unlock();
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void removeMMNetCommonCallback(com.tencent.mm.network.b0 b0Var) {
        if (b0Var == null) {
            m2.s(TAG, "remove net callback is null", null);
            return;
        }
        this.f33948l.lock();
        this.netCallbacks.remove(b0Var);
        this.f33948l.unlock();
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void reportFlow(int i16, int i17, int i18, int i19) {
        int i26 = this.totalWifiRecv + i16;
        this.totalWifiRecv = i26;
        int i27 = this.totalWifiSend + i17;
        this.totalWifiSend = i27;
        int i28 = this.totalMobileRecv + i18;
        this.totalMobileRecv = i28;
        int i29 = this.totalMobileSend + i19;
        this.totalMobileSend = i29;
        int i36 = i28 + i29 + i26 + i27;
        final cx0.c cVar = com.tencent.mm.network.u2.g().f68028a;
        m2.j("C2Java", "reportNetFlow time[%d,%d] sum:%d wr[%d,%d] ws[%d,%d] mr[%d,%d] ms[%d,%d] fgbg:%b Moniter:%s", Long.valueOf(this.lastReportTime), Long.valueOf(x8.H1(this.lastReportTime)), Integer.valueOf(i36), Integer.valueOf(i16), Integer.valueOf(this.totalWifiRecv), Integer.valueOf(i17), Integer.valueOf(this.totalWifiSend), Integer.valueOf(i18), Integer.valueOf(this.totalMobileRecv), Integer.valueOf(i19), Integer.valueOf(this.totalMobileSend), Boolean.valueOf(vs4.c.f385905a), cVar);
        if (cVar == null) {
            return;
        }
        if (i36 >= 102400 || x8.H1(this.lastReportTime) >= 30) {
            this.lastReportTime = x8.i1();
            final int i37 = this.totalWifiRecv;
            this.totalWifiRecv = 0;
            final int i38 = this.totalWifiSend;
            this.totalWifiSend = 0;
            final int i39 = this.totalMobileRecv;
            this.totalMobileRecv = 0;
            final int i46 = this.totalMobileSend;
            this.totalMobileSend = 0;
            try {
                com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.2
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            cVar.Kg(i37, i38, i39, i46);
                        } catch (Throwable th6) {
                            boolean z16 = x8.f182599a;
                            m2.e("C2Java", "reportFlowData :%s", c4.c(th6));
                        }
                    }
                });
            } catch (Throwable th6) {
                m2.e("C2Java", "reportFlowData :%s", c4.c(th6));
            }
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void reportGroupIDKey(int[] iArr, int[] iArr2, int[] iArr3, int i16, boolean z16, boolean z17) {
        ArrayList arrayList = new ArrayList();
        for (int i17 = 0; i17 < i16; i17++) {
            arrayList.add(new IDKey(iArr[i17], iArr2[i17], iArr3[i17]));
        }
        ql3.f.INSTANCE.j(arrayList, z16, z17);
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void reportIDKey(long j16, long j17, long j18, boolean z16) {
        ql3.f.INSTANCE.idkeyStat(j16, j17, j18, z16);
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void reportKV(long j16, String str, boolean z16, boolean z17, long j17, boolean z18) {
        ql3.f.INSTANCE.d((int) j16, (int) j17, str, z17, z16, z18);
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void reportStat(final MMLogic.ReportInfo reportInfo) {
        try {
            com.tencent.mm.network.u2.e().post(new Runnable() { // from class: com.tencent.mars.mm.MMStnManagerCallback.1
                @Override // java.lang.Runnable
                public void run() {
                    int javaActionId = MMStnManagerCallback.this.getJavaActionId(reportInfo.actionId);
                    if (javaActionId == 0) {
                        m2.e("C2Java", "ActionId Can not convert", null);
                    } else {
                        reportInfo.actionId = javaActionId;
                    }
                }
            });
        } catch (Exception unused) {
        }
    }

    @Override // com.tencent.mars.mm.MMStnManager.CallBack
    public void simpleTestCommand(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("testReportFlush")) {
            ((MMStnManager) Mars2.getContext().getManager(MMStnManager.class)).testReportFlush();
            return;
        }
        if (str.contains("speedtest")) {
            return;
        }
        if (str.contains("oversea")) {
            x8.P0(a3.f181960a);
        } else if (str.contains(AppMeasurement.Param.TIMESTAMP)) {
            ((MMStnManager) Mars2.getContext().getManager(MMStnManager.class)).getMarsTimestamp();
        }
    }
}
