package r83;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import ds.i0;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public static final String f343351a = "https://" + w9.a(R.string.fy7) + "/mobile/wx-entry.html#/?scene=";

    /* renamed from: b, reason: collision with root package name */
    public static final String f343352b = "https://" + w9.a(R.string.fyv) + "/nl/meeting_intro_wxwork?scene=";

    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(java.lang.String r7, java.lang.String r8) throws android.content.pm.PackageManager.NameNotFoundException, java.security.NoSuchAlgorithmException {
        /*
            java.lang.String r0 = "MicroMsg.MeetingLinkHelper"
            r1 = 0
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> L6a
            android.content.pm.PackageManager r2 = r2.getPackageManager()     // Catch: java.lang.Exception -> L6a
            r3 = 64
            android.content.pm.PackageInfo r7 = r2.getPackageInfo(r7, r3)     // Catch: java.lang.Exception -> L6a
            if (r7 == 0) goto L78
            android.content.pm.Signature[] r7 = r7.signatures     // Catch: java.lang.Exception -> L6a
            r7 = r7[r1]     // Catch: java.lang.Exception -> L6a
            byte[] r7 = r7.toByteArray()     // Catch: java.lang.Exception -> L6a
            java.lang.String r2 = "MD5"
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r2)     // Catch: java.lang.Exception -> L6a
            r2.update(r7)     // Catch: java.lang.Exception -> L6a
            byte[] r7 = r2.digest()     // Catch: java.lang.Exception -> L6a
            if (r7 != 0) goto L2a
            r7 = 0
            goto L54
        L2a:
            java.lang.StringBuffer r2 = new java.lang.StringBuffer     // Catch: java.lang.Exception -> L6a
            int r3 = r7.length     // Catch: java.lang.Exception -> L6a
            r2.<init>(r3)     // Catch: java.lang.Exception -> L6a
            r3 = r1
        L31:
            int r4 = r7.length     // Catch: java.lang.Exception -> L6a
            if (r3 >= r4) goto L50
            r4 = r7[r3]     // Catch: java.lang.Exception -> L6a
            r4 = r4 & 255(0xff, float:3.57E-43)
            java.lang.String r4 = java.lang.Integer.toHexString(r4)     // Catch: java.lang.Exception -> L6a
            int r5 = r4.length()     // Catch: java.lang.Exception -> L6a
            r6 = 2
            if (r5 >= r6) goto L46
            r2.append(r1)     // Catch: java.lang.Exception -> L6a
        L46:
            java.lang.String r4 = r4.toLowerCase()     // Catch: java.lang.Exception -> L6a
            r2.append(r4)     // Catch: java.lang.Exception -> L6a
            int r3 = r3 + 1
            goto L31
        L50:
            java.lang.String r7 = r2.toString()     // Catch: java.lang.Exception -> L6a
        L54:
            java.lang.String r2 = r8.toUpperCase()     // Catch: java.lang.Exception -> L6a
            boolean r2 = com.tencent.mm.sdk.platformtools.x8.D0(r7, r2)     // Catch: java.lang.Exception -> L6a
            if (r2 != 0) goto L68
            java.lang.String r8 = r8.toLowerCase()     // Catch: java.lang.Exception -> L6a
            boolean r7 = com.tencent.mm.sdk.platformtools.x8.D0(r7, r8)     // Catch: java.lang.Exception -> L6a
            if (r7 == 0) goto L78
        L68:
            r1 = 1
            goto L78
        L6a:
            r7 = move-exception
            java.lang.String r8 = r7.getMessage()
            java.lang.Object[] r8 = new java.lang.Object[]{r8}
            java.lang.String r2 = "checkPackageInstalled Exception: %s"
            com.tencent.mm.sdk.platformtools.m2.n(r0, r7, r2, r8)
        L78:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r1)
            java.lang.Object[] r7 = new java.lang.Object[]{r7}
            java.lang.String r8 = "checkPackageInstalled result:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r7)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: r83.c.a(java.lang.String, java.lang.String):boolean");
    }

    public static String b() {
        String strG = g();
        if (x8.K0(strG)) {
            return null;
        }
        try {
            return new lf0.g(strG).optString("banner_content");
        } catch (Exception e16) {
            m2.n("MicroMsg.MeetingLinkHelper", e16, "getConfigBannerContentWording error", new Object[0]);
            return null;
        }
    }

    public static String c() {
        String strG = g();
        if (x8.K0(strG)) {
            return null;
        }
        try {
            return new lf0.g(strG).optString("banner_title");
        } catch (Exception e16) {
            m2.n("MicroMsg.MeetingLinkHelper", e16, "getConfigBannerTitleWording error", new Object[0]);
            return null;
        }
    }

    public static String d() {
        String strG = g();
        if (x8.K0(strG)) {
            return null;
        }
        try {
            return new lf0.g(strG).optString("dialog");
        } catch (Exception e16) {
            m2.n("MicroMsg.MeetingLinkHelper", e16, "getConfigDialogContentWording error", new Object[0]);
            return null;
        }
    }

    public static String e() {
        String strG = g();
        if (x8.K0(strG)) {
            return null;
        }
        try {
            return new lf0.g(strG).optString("dialog_goto");
        } catch (Exception e16) {
            m2.n("MicroMsg.MeetingLinkHelper", e16, "getConfigDialogGotoWording error", new Object[0]);
            return null;
        }
    }

    public static lf0.g f() {
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_multitalk_ad_extraconfig1, "", true);
        if (x8.K0(strFa)) {
            return null;
        }
        try {
            return new lf0.g(strFa);
        } catch (Exception e16) {
            m2.n("MicroMsg.MeetingLinkHelper", e16, "getConfigExtraInfoJsonObject error", new Object[0]);
            return null;
        }
    }

    public static String g() {
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_multitalk_ad_wording1, "", true);
        if (x8.K0(strFa)) {
            return null;
        }
        try {
            lf0.g gVar = new lf0.g(strFa);
            String strD = k2.d();
            m2.j("MicroMsg.MeetingLinkHelper", "getLocalConfigWording, langCode:%s", strD);
            return gVar.optString(strD);
        } catch (Exception e16) {
            m2.n("MicroMsg.MeetingLinkHelper", e16, "getLocalConfigWording error", new Object[0]);
            return null;
        }
    }

    public static String h() {
        String strFa = ((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_multitalk_ad_url1, "", true);
        return x8.K0(strFa) ? l() ? f343351a : n() ? f343352b : strFa : strFa;
    }

    public static int i() {
        if (l()) {
            return 1;
        }
        if (n()) {
            return 2;
        }
        return m() ? 3 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void j(android.content.Context r20, java.lang.String r21) throws android.content.pm.PackageManager.NameNotFoundException, java.security.NoSuchAlgorithmException {
        /*
            Method dump skipped, instructions count: 512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r83.c.j(android.content.Context, java.lang.String):void");
    }

    public static boolean k() {
        return l() || n() || m();
    }

    public static boolean l() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multitalk_ad_type1, 0) == 1;
    }

    public static boolean m() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multitalk_ad_type1, 0) == 3;
    }

    public static boolean n() {
        return ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_multitalk_ad_type1, 0) == 2;
    }

    public static boolean o(Context context, String str, String str2, boolean z16) {
        String string;
        m2.j("MicroMsg.MeetingLinkHelper", "jumpApp, packageName:%s, schema:%s", str, str2);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str2));
        intent.setPackage(str);
        intent.setFlags(268435456);
        if (!(context instanceof Activity)) {
            return true;
        }
        try {
            if (z16) {
                i0 i0Var = (i0) n0.c(i0.class);
                PackageManager packageManager = context.getPackageManager();
                try {
                    string = packageManager.getApplicationInfo(str, 0).loadLabel(packageManager).toString();
                } catch (PackageManager.NameNotFoundException unused) {
                    string = null;
                }
                ((cs.c) i0Var).getClass();
                return w.u(context, intent, string, null, null);
            }
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/utils/MeetingLinkHelper", "jumpApp", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/multitalk/utils/MeetingLinkHelper", "jumpApp", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            ((Activity) context).overridePendingTransition(R.anim.f34723e0, -1);
            return true;
        } catch (Exception unused2) {
            return false;
        }
    }
}
