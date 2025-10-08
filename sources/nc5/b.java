package nc5;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Proxy;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.qq.taf.RequestPacket;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import oc5.c;
import vc5.d;
import vc5.g;
import vc5.k;
import vn.w0;

/* loaded from: classes11.dex */
public class b {

    /* renamed from: a */
    public final Context f310011a;

    /* renamed from: b */
    public final int f310012b;

    /* renamed from: c */
    public final int f310013c;

    /* renamed from: d */
    public final String f310014d;

    /* renamed from: e */
    public final String f310015e;

    /* renamed from: f */
    public final String f310016f;

    /* renamed from: g */
    public c f310017g = null;

    /* renamed from: h */
    public oc5.a f310018h = null;

    /* JADX WARN: Removed duplicated region for block: B:49:0x004d A[Catch: all -> 0x0061, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0061, blocks: (B:42:0x002a, B:44:0x0043, B:49:0x004d, B:50:0x0051, B:51:0x005e, B:46:0x0047), top: B:61:0x002a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public b(android.content.Context r6) {
        /*
            r5 = this;
            r5.<init>()
            r0 = 0
            r5.f310011a = r0
            r1 = -1
            r5.f310012b = r1
            r5.f310013c = r1
            r5.f310014d = r0
            r5.f310015e = r0
            r5.f310016f = r0
            r5.f310017g = r0
            r5.f310018h = r0
            r5.f310011a = r6
            java.lang.String r1 = r6.getPackageName()
            r2 = 0
            android.content.pm.PackageManager r6 = r6.getPackageManager()     // Catch: java.lang.Throwable -> L65
            r3 = 64
            android.content.pm.PackageInfo r6 = r6.getPackageInfo(r1, r3)     // Catch: java.lang.Throwable -> L65
            java.lang.String r1 = r6.versionName     // Catch: java.lang.Throwable -> L65
            int r3 = r6.versionCode     // Catch: java.lang.Throwable -> L64
            java.lang.String r4 = "X.509"
            java.security.cert.CertificateFactory r4 = java.security.cert.CertificateFactory.getInstance(r4)     // Catch: java.lang.Throwable -> L61
            android.content.pm.Signature[] r6 = r6.signatures     // Catch: java.lang.Throwable -> L61
            r6 = r6[r2]     // Catch: java.lang.Throwable -> L61
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L61
            byte[] r6 = r6.toByteArray()     // Catch: java.lang.Throwable -> L61
            r2.<init>(r6)     // Catch: java.lang.Throwable -> L61
            java.security.cert.Certificate r6 = r4.generateCertificate(r2)     // Catch: java.lang.Throwable -> L47
            java.security.cert.X509Certificate r6 = (java.security.cert.X509Certificate) r6     // Catch: java.lang.Throwable -> L47
            r2.close()     // Catch: java.io.IOException -> L4b java.lang.Throwable -> L61
            goto L4b
        L47:
            r2.close()     // Catch: java.io.IOException -> L4a java.lang.Throwable -> L61
        L4a:
            r6 = r0
        L4b:
            if (r6 == 0) goto L61
            byte[] r6 = r6.getEncoded()     // Catch: java.lang.Throwable -> L61
            java.lang.String r2 = "MD5"
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r2)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L61
            r2.update(r6)     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L61
            byte[] r0 = r2.digest()     // Catch: java.lang.Throwable -> L5e java.lang.Throwable -> L61
        L5e:
            vc5.e.a(r0)     // Catch: java.lang.Throwable -> L61
        L61:
            r0 = r1
            r2 = r3
            goto L65
        L64:
            r0 = r1
        L65:
            r5.f310014d = r0
            r5.f310013c = r2
            r6 = 82
            r5.f310012b = r6
            java.lang.String r6 = "105901"
            r5.f310015e = r6
            java.lang.String r6 = "7AD75E27CD5842F6"
            r5.f310016f = r6
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: nc5.b.<init>(android.content.Context):void");
    }

    public byte[] a(pc5.a aVar) throws UnsupportedEncodingException {
        byte[] bytes;
        try {
            k kVar = new k(true);
            RequestPacket requestPacket = kVar.f380946b;
            requestPacket.iRequestId = 3;
            requestPacket.sServantName = "viruscheck";
            requestPacket.sFuncName = "RiskCheck";
            kVar.f380945a = rv.f32703b;
            if (this.f310018h == null) {
                oc5.a aVar2 = new oc5.a();
                this.f310018h = aVar2;
                aVar2.f317927d = 2;
                aVar2.f317928e = 201;
            }
            kVar.b("phonetype", this.f310018h);
            kVar.b("userinfo", b());
            kVar.b("req", aVar);
            byte[] bArrA = vc5.a.a(kVar.a());
            if (bArrA == null) {
                throw new RuntimeException("compress data fail");
            }
            try {
                StringBuffer stringBuffer = new StringBuffer();
                int[] iArr = {-36, -46, -45, -77, -22, -10, 47, -77, -72, -69, -32, 25, 21, -21, -6, -75, -71, 31, -39, -49, -49};
                for (int i16 = 0; i16 < 21; i16++) {
                    stringBuffer.append((char) ("http://pmir.3g.qq.com".charAt(i16) + iArr[i16]));
                }
                bytes = stringBuffer.toString().getBytes(rv.f32703b);
            } catch (UnsupportedEncodingException unused) {
                bytes = null;
            }
            return vc5.b.a(bArrA, bytes);
        } catch (Exception unused2) {
            return null;
        }
    }

    public final c b() throws NumberFormatException, IOException {
        int i16;
        String str;
        String str2;
        String strC;
        int i17;
        int i18;
        int i19;
        c cVar = this.f310017g;
        Context context = this.f310011a;
        if (cVar == null) {
            c cVar2 = new c();
            this.f310017g = cVar2;
            cVar2.f317940o = this.f310012b;
            cVar2.f317947v = this.f310013c;
            cVar2.f317937i = this.f310015e;
            cVar2.f317936h = this.f310016f;
            try {
                String[] strArrSplit = this.f310014d.trim().split("[\\.]");
                if (strArrSplit == null || strArrSplit.length < 3) {
                    i17 = 0;
                    i18 = 0;
                    i19 = 0;
                } else {
                    i18 = Integer.parseInt(strArrSplit[0]);
                    i19 = Integer.parseInt(strArrSplit[1]);
                    i17 = Integer.parseInt(strArrSplit[2]);
                }
                this.f310017g.f317941p = new oc5.b();
                oc5.b bVar = this.f310017g.f317941p;
                bVar.f317929d = i18;
                bVar.f317930e = i19;
                bVar.f317931f = i17;
            } catch (Exception unused) {
            }
            c cVar3 = this.f310017g;
            cVar3.f317944s = 0;
            try {
                i16 = Integer.parseInt(Build.VERSION.SDK);
            } catch (Throwable th6) {
                g.d("DeviceUtil", "getSDKVersion: " + th6);
                i16 = 0;
            }
            cVar3.f317946u = i16;
            c cVar4 = this.f310017g;
            try {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                boolean z16 = x8.f182599a;
                str = (String) ie0.a.j(telephonyManager, "com/tencent/riskscanner/utils/DeviceUtil", "getIMEI", "(Landroid/content/Context;)Ljava/lang/String;", "android/telephony/TelephonyManager", "getDeviceId", "()Ljava/lang/String;");
            } catch (Throwable th7) {
                g.d("DeviceUtil", "getIMEI: " + th7);
                str = "";
            }
            if (str == null) {
                str = "";
            }
            cVar4.f317932d = str;
            c cVar5 = this.f310017g;
            try {
                TelephonyManager telephonyManager2 = (TelephonyManager) context.getSystemService("phone");
                boolean z17 = x8.f182599a;
                str2 = (String) ie0.a.j(telephonyManager2, "com/tencent/riskscanner/utils/DeviceUtil", "getIMSI", "(Landroid/content/Context;)Ljava/lang/String;", "android/telephony/TelephonyManager", "getSubscriberId", "()Ljava/lang/String;");
            } catch (Throwable th8) {
                g.d("DeviceUtil", "getIMSI: " + th8);
                str2 = "";
            }
            if (str2 == null) {
                str2 = "";
            }
            cVar5.f317943r = str2;
            this.f310017g.f317938m = w0.m();
            c cVar6 = this.f310017g;
            try {
                strC = w0.c();
            } catch (Throwable th9) {
                g.d("DeviceUtil", "getAndroidId: " + th9);
                strC = "";
            }
            cVar6.E = strC;
            c cVar7 = this.f310017g;
            String strC2 = d.c(true);
            if (strC2 == null) {
                strC2 = "";
            }
            cVar7.F = strC2;
            c cVar8 = this.f310017g;
            String strC3 = d.c(false);
            cVar8.G = strC3 != null ? strC3 : "";
            c cVar9 = this.f310017g;
            cVar9.f317942q = null;
            cVar9.f317945t = 0;
        }
        c cVar10 = this.f310017g;
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) a3.f181960a.getSystemService("connectivity")).getActiveNetworkInfo();
        vc5.c cVar11 = vc5.c.CONN_NONE;
        vc5.c cVar12 = vc5.c.CONN_WIFI;
        if (activeNetworkInfo != null && (activeNetworkInfo.getState() == NetworkInfo.State.CONNECTING || activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED)) {
            if (activeNetworkInfo.getType() == 1) {
                cVar11 = cVar12;
            } else if (activeNetworkInfo.getType() == 0) {
                cVar11 = (Proxy.getDefaultHost() == null && Proxy.getHost(context) == null) ? vc5.c.CONN_CMNET : vc5.c.CONN_CMWAP;
            }
        }
        cVar10.f317939n = cVar11 != cVar12 ? 1 : 2;
        return this.f310017g;
    }
}
