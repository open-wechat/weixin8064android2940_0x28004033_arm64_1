package com.tencent.mars.comm;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.InvalidKeyException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class PlatformComm {
    public static final int EMobile = 2;
    public static final int ENoNet = -1;
    public static final int EOtherNet = 3;
    public static final int EWifi = 1;
    private static final boolean IS_PROXY_ON = false;
    public static final int NETTYPE_2G = 3;
    public static final int NETTYPE_3G = 4;
    public static final int NETTYPE_4G = 5;
    public static final int NETTYPE_5G = 7;
    public static final int NETTYPE_NON = -1;
    public static final int NETTYPE_NOT_WIFI = 0;
    public static final int NETTYPE_UNKNOWN = 6;
    public static final int NETTYPE_WAP = 2;
    public static final int NETTYPE_WIFI = 1;
    private static final String TAG = "PlatformComm";
    private static Context context;
    private static q3 handler;
    public static IReportCrash reportCrashImp;
    public static IResetProcess resetprocessimp;

    public static class APNInfo {
        public String extraInfo;
        public int netType;
        public int subNetType;
    }

    public static class Assert {
        public static void assertTrue(String str, boolean z16) {
        }

        public static void assertTrue(boolean z16) {
        }
    }

    public static class CertVerifyResult {
        public boolean isIssuedByKnownRoot = false;
        public int status = 0;
        public byte[][] certificateChain = null;
    }

    public interface IReportCrash {
        void reportIdkey();
    }

    public interface IResetProcess {
        void restartProcess();
    }

    public static class SIMInfo {
        public String ispCode;
        public String ispName;
    }

    public static class WifiInfo {
        public String bssid;
        public String ssid;
    }

    public static void init(Context context2, q3 q3Var) {
        context = context2;
        handler = q3Var;
        NetworkSignalUtil.InitNetworkSignalUtil(context2);
    }

    public static class C2Java {

        /* renamed from: com.tencent.mars.comm.PlatformComm$C2Java$1 */
        public class AnonymousClass1 implements Runnable {
            @Override // java.lang.Runnable
            public void run() {
                PlatformComm.resetprocessimp.restartProcess();
            }
        }

        private static CertVerifyResult convertToCronetResult(AndroidCertVerifyResult androidCertVerifyResult) {
            CertVerifyResult certVerifyResult = new CertVerifyResult();
            certVerifyResult.status = androidCertVerifyResult.getStatus();
            certVerifyResult.isIssuedByKnownRoot = androidCertVerifyResult.isIssuedByKnownRoot();
            certVerifyResult.certificateChain = androidCertVerifyResult.getCertificateChainEncoded();
            return certVerifyResult;
        }

        public static int doCertificateVerify(String str, byte[][] bArr) {
            m2.j(PlatformComm.TAG, "verify certificate for %s", str);
            try {
                AndroidCertVerifyResult androidCertVerifyResultVerifyServerCertificates = X509Util.verifyServerCertificates(bArr, "RSA", str);
                m2.j(PlatformComm.TAG, "host %s verify result %d, is known roots %b", str, Integer.valueOf(androidCertVerifyResultVerifyServerCertificates.getStatus()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot()));
                return androidCertVerifyResultVerifyServerCertificates.getStatus();
            } catch (Exception e16) {
                m2.e(PlatformComm.TAG, e16.getLocalizedMessage(), null);
                return -1;
            }
        }

        public static CertVerifyResult doCertificateVerifyWithDetail(String str, byte[][] bArr) {
            m2.j(PlatformComm.TAG, "verify certificate for %s", str);
            try {
                AndroidCertVerifyResult androidCertVerifyResultVerifyServerCertificates = X509Util.verifyServerCertificates(bArr, "RSA", str);
                CertVerifyResult certVerifyResult = new CertVerifyResult();
                certVerifyResult.status = androidCertVerifyResultVerifyServerCertificates.getStatus();
                certVerifyResult.isIssuedByKnownRoot = androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot();
                certVerifyResult.certificateChain = androidCertVerifyResultVerifyServerCertificates.getCertificateChainEncoded();
                androidCertVerifyResultVerifyServerCertificates.getCertificateChainEncoded();
                m2.j(PlatformComm.TAG, "host %s verify result %d, is known roots %b", str, Integer.valueOf(androidCertVerifyResultVerifyServerCertificates.getStatus()), Boolean.valueOf(androidCertVerifyResultVerifyServerCertificates.isIssuedByKnownRoot()));
                return certVerifyResult;
            } catch (Exception e16) {
                m2.e(PlatformComm.TAG, e16.getLocalizedMessage(), null);
                CertVerifyResult certVerifyResult2 = new CertVerifyResult();
                certVerifyResult2.status = -1;
                return certVerifyResult2;
            }
        }

        private static String exception2String(Exception exc) {
            StringWriter stringWriter = new StringWriter();
            exc.printStackTrace(new PrintWriter(stringWriter));
            return stringWriter.toString();
        }

        public static APNInfo getAPNInfo() {
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) a3.f181960a.getSystemService("connectivity")).getActiveNetworkInfo();
                APNInfo aPNInfo = new APNInfo();
                if (activeNetworkInfo == null) {
                    return null;
                }
                aPNInfo.netType = activeNetworkInfo.getType();
                aPNInfo.subNetType = activeNetworkInfo.getSubtype();
                if (1 != activeNetworkInfo.getType()) {
                    aPNInfo.extraInfo = activeNetworkInfo.getExtraInfo() == null ? "" : activeNetworkInfo.getExtraInfo();
                } else {
                    aPNInfo.extraInfo = getCurWifiInfo().ssid;
                }
                return aPNInfo;
            } catch (Exception e16) {
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                return null;
            }
        }

        public static int getCurRadioAccessNetworkInfo() {
            if (PlatformComm.context == null) {
                Assert.assertTrue(false);
                return 0;
            }
            try {
                return ((TelephonyManager) PlatformComm.context.getSystemService("phone")).getNetworkType();
            } catch (Exception e16) {
                m2.e(PlatformComm.TAG, exception2String(e16), null);
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                Assert.assertTrue(e16.getClass().getSimpleName() + ":" + e16.getStackTrace()[0] + ", " + e16.getStackTrace()[1], false);
                return 0;
            }
        }

        public static SIMInfo getCurSIMInfo() {
            int iG;
            try {
                if (PlatformComm.context == null || (iG = w4.g(PlatformComm.context)) == 0) {
                    return null;
                }
                SIMInfo sIMInfo = new SIMInfo();
                sIMInfo.ispCode = "" + iG;
                sIMInfo.ispName = w4.h(PlatformComm.context);
                return sIMInfo;
            } catch (Exception e16) {
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                return null;
            }
        }

        @Deprecated
        public static WifiInfo getCurWifiInfo() {
            WifiInfo wifiInfo = new WifiInfo();
            wifiInfo.ssid = "";
            wifiInfo.bssid = "";
            return wifiInfo;
        }

        public static int getNetInfo() {
            NetworkInfo activeNetworkInfo;
            ConnectivityManager connectivityManager;
            try {
                connectivityManager = (ConnectivityManager) a3.f181960a.getSystemService("connectivity");
            } catch (Exception unused) {
                activeNetworkInfo = null;
            }
            if (connectivityManager == null) {
                return -1;
            }
            activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return -1;
            }
            try {
                int type = activeNetworkInfo.getType();
                if (type != 0) {
                    if (type == 1) {
                        return 1;
                    }
                    if (type != 2 && type != 3 && type != 4 && type != 5) {
                        return 3;
                    }
                }
                return 2;
            } catch (Exception e16) {
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                return 3;
            }
        }

        public static int getProxyInfo(StringBuffer stringBuffer) {
            return -1;
        }

        public static long getSignal(boolean z16) {
            try {
                if (PlatformComm.context != null) {
                    return z16 ? NetworkSignalUtil.getWifiSignalStrength() : NetworkSignalUtil.getGSMSignalStrength();
                }
                Assert.assertTrue(false);
                return 0L;
            } catch (Exception e16) {
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                return 0L;
            }
        }

        public static int getStatisticsNetType() {
            if (PlatformComm.context == null) {
                Assert.assertTrue(false);
                return 0;
            }
            try {
                int i16 = w4.i(PlatformComm.context);
                if (i16 == -1) {
                    return -1;
                }
                if (i16 == 0) {
                    return 1;
                }
                if (w4.o(PlatformComm.context)) {
                    return 3;
                }
                if (w4.p(PlatformComm.context)) {
                    return 4;
                }
                if (w4.q(PlatformComm.context)) {
                    return 5;
                }
                if (w4.r(PlatformComm.context)) {
                    return 7;
                }
                return w4.x(i16) ? 2 : 6;
            } catch (Exception e16) {
                m2.e(PlatformComm.TAG, exception2String(e16), null);
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                Assert.assertTrue(e16.getClass().getSimpleName() + ":" + e16.getStackTrace()[0] + ", " + e16.getStackTrace()[1], false);
                return -1;
            }
        }

        public static boolean isNetworkConnected() {
            if (PlatformComm.context == null) {
                Assert.assertTrue(false);
                return false;
            }
            try {
                return w4.s(PlatformComm.context);
            } catch (Exception e16) {
                m2.e(PlatformComm.TAG, exception2String(e16), null);
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                Assert.assertTrue(e16.getClass().getSimpleName() + ":" + e16.getStackTrace()[0] + ", " + e16.getStackTrace()[1], false);
                return false;
            }
        }

        public static void restartProcess() {
            if (PlatformComm.resetprocessimp == null) {
                return;
            }
            try {
                PlatformComm.handler.post(new Runnable() { // from class: com.tencent.mars.comm.PlatformComm.C2Java.1
                    @Override // java.lang.Runnable
                    public void run() {
                        PlatformComm.resetprocessimp.restartProcess();
                    }
                });
            } catch (Exception e16) {
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
            }
        }

        public static boolean startAlarm(int i16, int i17, int i18) {
            m2.j(PlatformComm.TAG, "start alarm type:%d id is %d", Integer.valueOf(i16), Integer.valueOf(i17));
            if (PlatformComm.context == null) {
                Assert.assertTrue(false);
                return false;
            }
            try {
                return Alarm.start(i16, i17, i18, PlatformComm.context);
            } catch (Exception e16) {
                IReportCrash iReportCrash = PlatformComm.reportCrashImp;
                if (iReportCrash != null) {
                    iReportCrash.reportIdkey();
                }
                m2.e(PlatformComm.TAG, exception2String(e16), null);
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                Assert.assertTrue(e16.getClass().getSimpleName() + ":" + e16.getStackTrace()[0] + ", " + e16.getStackTrace()[1], false);
                return false;
            }
        }

        public static boolean stopAlarm(int i16) {
            if (PlatformComm.context == null) {
                Assert.assertTrue(false);
                return false;
            }
            try {
                return Alarm.stop(i16, PlatformComm.context);
            } catch (Exception e16) {
                m2.e(PlatformComm.TAG, exception2String(e16), null);
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                Assert.assertTrue(e16.getClass().getSimpleName() + ":" + e16.getStackTrace()[0] + ", " + e16.getStackTrace()[1], false);
                return false;
            }
        }

        public static CertVerifyResult verifyCertWithUserCA(byte[][] bArr) throws NoSuchAlgorithmException, SignatureException, IOException, InvalidKeyException, KeyStoreException, CertificateException, NoSuchProviderException {
            try {
                try {
                    m2.j("cronet", "verifyCertWithUserCA", null);
                    KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
                    keyStore.load(null, null);
                    ArrayList arrayList = new ArrayList();
                    Enumeration<String> enumerationAliases = keyStore.aliases();
                    while (enumerationAliases.hasMoreElements()) {
                        String strNextElement = enumerationAliases.nextElement();
                        if (strNextElement != null && strNextElement.startsWith("user:")) {
                            arrayList.add(strNextElement);
                        }
                    }
                    m2.j("cronet", "alias list size %d", Integer.valueOf(arrayList.size()));
                    if (arrayList.isEmpty()) {
                        m2.e("cronet", "checkServerTrusted self check aliasList null", null);
                        return convertToCronetResult(new AndroidCertVerifyResult(-1));
                    }
                    ArrayList arrayList2 = new ArrayList();
                    for (byte[] bArr2 : bArr) {
                        try {
                            arrayList2.add(X509Util.createCertificateFromBytes(bArr2));
                        } catch (CertificateException e16) {
                            m2.e("cronet", e16.getLocalizedMessage(), null);
                            return convertToCronetResult(new AndroidCertVerifyResult(-5));
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        X509Certificate x509Certificate = (X509Certificate) keyStore.getCertificate((String) it.next());
                        Iterator it5 = arrayList2.iterator();
                        while (it5.hasNext()) {
                            try {
                                ((X509Certificate) it5.next()).verify(x509Certificate.getPublicKey());
                                m2.j("cronet", "do user verify success", null);
                                return convertToCronetResult(new AndroidCertVerifyResult(0));
                            } catch (Exception e17) {
                                m2.n("cronet", e17, "Exception: check user verify certificate", new Object[0]);
                            }
                        }
                    }
                    return convertToCronetResult(new AndroidCertVerifyResult(-1));
                } catch (IOException e18) {
                    e = e18;
                    m2.e("cronet", e.getLocalizedMessage(), null);
                    return convertToCronetResult(new AndroidCertVerifyResult(-1));
                } catch (KeyStoreException e19) {
                    e = e19;
                    m2.e("cronet", e.getLocalizedMessage(), null);
                    return convertToCronetResult(new AndroidCertVerifyResult(-1));
                } catch (NoSuchAlgorithmException e26) {
                    e = e26;
                    m2.e("cronet", e.getLocalizedMessage(), null);
                    return convertToCronetResult(new AndroidCertVerifyResult(-1));
                }
            } catch (CertificateException e27) {
                e = e27;
                m2.e("cronet", e.getLocalizedMessage(), null);
                return convertToCronetResult(new AndroidCertVerifyResult(-1));
            }
        }

        public static WakerLock wakeupLock_new() {
            if (PlatformComm.context == null) {
                Assert.assertTrue(false);
                return null;
            }
            try {
                return new WakerLock(PlatformComm.context, PlatformComm.TAG);
            } catch (Exception e16) {
                m2.e(PlatformComm.TAG, exception2String(e16), null);
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                Assert.assertTrue(e16.getClass().getSimpleName() + ":" + e16.getStackTrace()[0] + ", " + e16.getStackTrace()[1], false);
                return null;
            }
        }

        public static boolean startAlarm(int i16, int i17) {
            m2.j(PlatformComm.TAG, "start alarm no type id is %d", Integer.valueOf(i16));
            if (PlatformComm.context == null) {
                Assert.assertTrue(false);
                return false;
            }
            try {
                return Alarm.start(113, i16, i17, PlatformComm.context);
            } catch (Exception e16) {
                IReportCrash iReportCrash = PlatformComm.reportCrashImp;
                if (iReportCrash != null) {
                    iReportCrash.reportIdkey();
                }
                m2.e(PlatformComm.TAG, exception2String(e16), null);
                m2.n(PlatformComm.TAG, e16, "", new Object[0]);
                Assert.assertTrue(e16.getClass().getSimpleName() + ":" + e16.getStackTrace()[0] + ", " + e16.getStackTrace()[1], false);
                return false;
            }
        }
    }
}
