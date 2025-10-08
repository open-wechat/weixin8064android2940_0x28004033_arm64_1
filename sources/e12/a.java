package e12;

import android.os.Build;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import eo.r0;
import tq4.lf;

/* loaded from: classes10.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f217687a = {"V1950A", "V1955A"};

    /* renamed from: b, reason: collision with root package name */
    public static final String[] f217688b = {"Hi3751V811", "IdeaHub"};

    public static boolean a() {
        r4 r4VarG = r4.G();
        if (r4VarG != null) {
            String strB = b();
            String string = r4VarG.getString("fcm_last_anr_fg", "");
            if (!TextUtils.isEmpty(string) && string.equals(strB)) {
                m2.j("MicroMsg.FCM.FcmServiceHelper", "fcm anr happened: ".concat(string), null);
                return true;
            }
            String string2 = r4VarG.getString("fcm_last_gms_dying", "");
            if (!TextUtils.isEmpty(string2) && string2.equals(strB)) {
                m2.j("MicroMsg.FCM.FcmServiceHelper", "gms dying happened: ".concat(string2), null);
                return true;
            }
        }
        m2.j("MicroMsg.FCM.FcmServiceHelper", "no yet bad case captured", null);
        return false;
    }

    public static String b() {
        String strB;
        try {
            strB = r0.b(Build.FINGERPRINT, ProtocolPackage.ServerEncoding);
        } catch (Throwable th6) {
            m2.s("MicroMsg.FCM.FcmServiceHelper", "getDeviceFingerPrint err: " + th6.getMessage(), null);
        }
        if (!TextUtils.isEmpty(strB)) {
            return strB;
        }
        m2.s("MicroMsg.FCM.FcmServiceHelper", "getDeviceFingerPrint err: empty", null);
        return String.valueOf(lf.f366626g);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean c(android.content.Context r10) {
        /*
            boolean r0 = com.tencent.mm.sdk.platformtools.a3.q()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            eo.e0.e()
            boolean r0 = eo.e0.h()
            r2 = 1
            java.lang.String r3 = "MicroMsg.FCM.FcmServiceHelper"
            r4 = 0
            java.lang.String r5 = "fcm service incompatible!"
            r6 = 2
            if (r0 == 0) goto L4b
            int r0 = android.os.Build.VERSION.SDK_INT
            r7 = 29
            if (r0 != r7) goto L4b
            java.lang.String[] r0 = e12.a.f217687a
            r7 = r1
        L21:
            if (r7 >= r6) goto L4b
            r8 = r0[r7]
            java.lang.String r9 = android.os.Build.DEVICE
            boolean r9 = r8.equalsIgnoreCase(r9)
            if (r9 != 0) goto L39
            java.lang.String r9 = android.os.Build.PRODUCT
            boolean r8 = r8.equalsIgnoreCase(r9)
            if (r8 == 0) goto L36
            goto L39
        L36:
            int r7 = r7 + 1
            goto L21
        L39:
            com.tencent.mm.sdk.platformtools.m2.s(r3, r5, r4)
            java.lang.String r0 = vn.w0.m()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r5 = "for vivo firebase problem, %s"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r5, r0)
        L49:
            r0 = r2
            goto L84
        L4b:
            boolean r0 = eo.e0.c()
            if (r0 == 0) goto L83
            int r0 = android.os.Build.VERSION.SDK_INT
            r7 = 28
            if (r0 < r7) goto L83
            java.lang.String[] r0 = e12.a.f217688b
            r7 = r1
        L5a:
            if (r7 >= r6) goto L83
            r8 = r0[r7]
            java.lang.String r9 = android.os.Build.DEVICE
            boolean r9 = r8.equalsIgnoreCase(r9)
            if (r9 != 0) goto L72
            java.lang.String r9 = android.os.Build.PRODUCT
            boolean r8 = r8.equalsIgnoreCase(r9)
            if (r8 == 0) goto L6f
            goto L72
        L6f:
            int r7 = r7 + 1
            goto L5a
        L72:
            com.tencent.mm.sdk.platformtools.m2.s(r3, r5, r4)
            java.lang.String r0 = vn.w0.m()
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r5 = "for huawei firebase problem, %s"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r5, r0)
            goto L49
        L83:
            r0 = r1
        L84:
            java.lang.String r5 = "fcm is available"
            if (r0 == 0) goto Lbb
            java.lang.String r0 = "fcm-incompatible device"
            com.tencent.mm.sdk.platformtools.m2.s(r3, r0, r4)
            int r10 = com.google.android.gms.common.GooglePlayServicesUtil.isGooglePlayServicesAvailable(r10)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r6 = "check google play service available, code = "
            r0.<init>(r6)
            r0.append(r10)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r4)
            if (r10 == 0) goto Laa
            java.lang.String r10 = "fcm is NOT available"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r4)
            return r1
        Laa:
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            boolean r10 = com.tencent.mm.sdk.platformtools.a0.c()
            if (r10 != 0) goto Lb9
            boolean r10 = a()
            if (r10 != 0) goto Lba
        Lb9:
            r1 = r2
        Lba:
            return r1
        Lbb:
            java.lang.String r10 = "normal device"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r10, r4)
            com.tencent.mm.sdk.platformtools.m2.j(r3, r5, r4)
            boolean r10 = com.tencent.mm.sdk.platformtools.a0.c()
            if (r10 != 0) goto Lcf
            boolean r10 = a()
            if (r10 != 0) goto Ld0
        Lcf:
            r1 = r2
        Ld0:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: e12.a.c(android.content.Context):boolean");
    }

    public static void d(String str) {
        m2.j("MicroMsg.FCM.FcmServiceHelper", "notifyGmsDying", null);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.contains("in dying proc com.google.android.gms (") || str.contains("in dying proc com.google.android.gms.persistent (")) {
            String strB = b();
            m2.j("MicroMsg.FCM.FcmServiceHelper", "note that gms provider dying happened: " + str + ", fp=" + strB, null);
            r4 r4VarG = r4.G();
            if (r4VarG != null) {
                r4VarG.A("fcm_last_gms_dying", strB);
            }
        }
    }
}
