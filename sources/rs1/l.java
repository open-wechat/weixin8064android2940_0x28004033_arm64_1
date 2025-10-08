package rs1;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.modelmsg.WXAppExtendObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader.model.n0;
import com.tencent.mm.plugin.downloader.model.r0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.pluginsdk.model.app.t4;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.vfs.w6;
import ds.i0;
import q51.y1;

/* loaded from: classes9.dex */
public abstract class l {
    public static void a(long j16, boolean z16, pp4.d dVar) {
        os1.a aVarC = m0.c(j16);
        if (aVarC == null || aVarC.field_status != 3 || !w6.k(aVarC.field_filePath)) {
            if (dVar != null) {
                dVar.a(false);
                return;
            }
            return;
        }
        if (!n0.b(aVarC)) {
            m2.j("MicroMsg.DownloadAppUtil", "install, md5 check fail", null);
            w6.h(aVarC.field_filePath);
            m0.h(j16);
            g0.INSTANCE.y(y1.CTRL_INDEX, 35);
            return;
        }
        if (x8.K0(aVarC.field_packageName)) {
            String strJ = r0.j(aVarC.field_filePath);
            if (!x8.K0(strJ)) {
                aVarC.field_packageName = strJ;
                m2.j("MicroMsg.DownloadAppUtil", "get package name from file : %s, %s", aVarC.field_filePath, strJ);
                m0.k(aVarC);
            }
        }
        if (Build.VERSION.SDK_INT >= 26 && !a3.f181960a.getPackageManager().canRequestPackageInstalls()) {
            ns1.c cVar = new ns1.c();
            cVar.a(aVarC);
            ns1.b.c(21, cVar);
        }
        String strC = m70.a.f302915a.c(aVarC.field_downloadUrl);
        if (strC != null && !x8.K0(strC)) {
            m70.b.a(aVarC.field_filePath, aVarC.field_downloadUrl);
        }
        a aVar = new a(aVarC, z16, dVar);
        String str = aVarC.field_filePath;
        if (x8.K0(str)) {
            m2.e("MicroMsg.DownloadAppUtil", "installApk, path is null", null);
            ns1.c cVar2 = new ns1.c();
            cVar2.a(aVarC);
            cVar2.f314010g = 805;
            ns1.b.c(8, cVar2);
            aVar.a(false);
            return;
        }
        m2.j("MicroMsg.DownloadAppUtil", "installApk, path = " + str, null);
        if (w6.k(str)) {
            b(a3.f181960a, str, aVar);
            return;
        }
        ns1.c cVar3 = new ns1.c();
        cVar3.a(aVarC);
        cVar3.f314010g = 805;
        ns1.b.c(8, cVar3);
        m2.e("MicroMsg.DownloadAppUtil", "installApk, path not exists", null);
        aVar.a(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(android.content.Context r15, java.lang.String r16, rs1.j r17) {
        /*
            r0 = r15
            r9 = r17
            android.content.Intent r10 = new android.content.Intent
            java.lang.String r1 = "android.intent.action.VIEW"
            r10.<init>(r1)
            int r1 = android.os.Build.VERSION.SDK_INT
            com.tencent.mm.vfs.r6 r2 = new com.tencent.mm.vfs.r6
            com.tencent.mm.vfs.z7 r3 = com.tencent.mm.vfs.z7.a(r16)
            r2.<init>(r3)
            java.lang.String r3 = "application/vnd.android.package-archive"
            r11 = 0
            com.tencent.mm.sdk.platformtools.i1.e(r15, r10, r2, r3, r11)
            r2 = 268435456(0x10000000, float:2.524355E-29)
            r10.addFlags(r2)
            java.lang.String r2 = "package:"
            java.lang.String r12 = "MicroMsg.DownloadAppUtil"
            java.lang.String r3 = "installApp"
            r4 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r12, r3, r4)
            java.lang.String r3 = android.os.Build.BRAND
            java.lang.String r5 = "vivo"
            boolean r3 = r3.equals(r5)
            r13 = 1
            if (r3 == 0) goto L41
            java.lang.String r3 = "installDir"
            r10.putExtra(r3, r13)
            java.lang.String r3 = "is vivo, try to prevent the interception"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r3, r4)
        L41:
            r3 = 26
            if (r1 < r3) goto L8b
            android.content.pm.PackageManager r1 = r15.getPackageManager()     // Catch: java.lang.Exception -> Lcb
            boolean r1 = r1.canRequestPackageInstalls()     // Catch: java.lang.Exception -> Lcb
            if (r1 != 0) goto L8b
            java.lang.String r1 = "request install apk permission"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r1, r4)     // Catch: java.lang.Exception -> Lcb
            android.content.Intent r1 = new android.content.Intent     // Catch: java.lang.Exception -> Lcb
            java.lang.String r3 = "android.settings.MANAGE_UNKNOWN_APP_SOURCES"
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> Lcb
            r4.<init>(r2)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r2 = r15.getPackageName()     // Catch: java.lang.Exception -> Lcb
            r4.append(r2)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r2 = r4.toString()     // Catch: java.lang.Exception -> Lcb
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Exception -> Lcb
            r1.<init>(r3, r2)     // Catch: java.lang.Exception -> Lcb
            android.content.Context r2 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> Lcb
            r3 = 2131773094(0x7f1046a6, float:1.9177566E38)
            java.lang.String r2 = r2.getString(r3)     // Catch: java.lang.Exception -> Lcb
            android.content.Context r3 = com.tencent.mm.sdk.platformtools.a3.f181960a     // Catch: java.lang.Exception -> Lcb
            r4 = 2131769878(0x7f103a16, float:1.9171043E38)
            java.lang.String r3 = r3.getString(r4)     // Catch: java.lang.Exception -> Lcb
            rs1.b r4 = new rs1.b     // Catch: java.lang.Exception -> Lcb
            r4.<init>(r15, r10, r9)     // Catch: java.lang.Exception -> Lcb
            pp4.u.n(r1, r2, r3, r4)     // Catch: java.lang.Exception -> Lcb
            goto Ldf
        L8b:
            java.lang.String r1 = "install directly"
            com.tencent.mm.sdk.platformtools.m2.j(r12, r1, r4)     // Catch: java.lang.Exception -> Lcb
            java.util.ArrayList r14 = new java.util.ArrayList     // Catch: java.lang.Exception -> Lcb
            r14.<init>()     // Catch: java.lang.Exception -> Lcb
            r14.add(r10)     // Catch: java.lang.Exception -> Lcb
            java.util.Collections.reverse(r14)     // Catch: java.lang.Exception -> Lcb
            java.lang.Object[] r2 = r14.toArray()     // Catch: java.lang.Exception -> Lcb
            java.lang.String r3 = "com/tencent/mm/plugin/downloader/util/DownloadAppUtil"
            java.lang.String r4 = "installApp"
            java.lang.String r5 = "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/plugin/downloader/util/DownloadAppUtil$InstallApkPermissionListener;)V"
            java.lang.String r6 = "Undefined"
            java.lang.String r7 = "startActivity"
            java.lang.String r8 = "(Landroid/content/Intent;)V"
            r1 = r15
            ie0.a.d(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Exception -> Lcb
            java.lang.Object r1 = r14.get(r11)     // Catch: java.lang.Exception -> Lcb
            android.content.Intent r1 = (android.content.Intent) r1     // Catch: java.lang.Exception -> Lcb
            r15.startActivity(r1)     // Catch: java.lang.Exception -> Lcb
            java.lang.String r2 = "com/tencent/mm/plugin/downloader/util/DownloadAppUtil"
            java.lang.String r3 = "installApp"
            java.lang.String r4 = "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/plugin/downloader/util/DownloadAppUtil$InstallApkPermissionListener;)V"
            java.lang.String r5 = "Undefined"
            java.lang.String r6 = "startActivity"
            java.lang.String r7 = "(Landroid/content/Intent;)V"
            r1 = r15
            ie0.a.f(r1, r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> Lcb
            goto Lda
        Lcb:
            r0 = move-exception
            java.lang.String r1 = "install app failed! %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r10}
            com.tencent.mm.sdk.platformtools.m2.n(r12, r0, r1, r2)
            if (r9 == 0) goto Lda
            r9.a(r11)
        Lda:
            if (r9 == 0) goto Ldf
            r9.a(r13)
        Ldf:
            java.lang.String r0 = com.tencent.mm.sdk.platformtools.z.f182616a
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rs1.l.b(android.content.Context, java.lang.String, rs1.j):void");
    }

    public static void c(Context context, int i16, String str, String str2) {
        if (i16 != 4) {
            d(context, str, null);
            return;
        }
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str2);
        if (launchIntentForPackage != null) {
            Bundle bundle = new Bundle();
            k1.i(bundle, "");
            launchIntentForPackage.putExtras(bundle);
            launchIntentForPackage.addFlags(268435456);
            ((cs.c) ((i0) bv4.n0.c(i0.class))).getClass();
            m2.j("MicroMsg.DownloadAppUtil", "gamelog.launchGame, launchGameApp, success = " + w.u(context, launchIntentForPackage, null, null, null), null);
        }
    }

    public static void d(Context context, String str, t4 t4Var) {
        c cVar = new c(t4Var);
        if (x8.K0(str)) {
            m2.e("MicroMsg.DownloadAppUtil", "null or nil appid", null);
            cVar.a(false, false);
        }
        com.tencent.mm.pluginsdk.model.app.m mVarG = w.g(str);
        if (mVarG == null || x8.K0(mVarG.field_appId)) {
            m2.e("MicroMsg.DownloadAppUtil", "appinfo is null or appid is null", null);
            cVar.a(false, false);
            return;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage(new WXAppExtendObject());
        wXMediaMessage.sdkVer = com.tencent.mm.opensdk.constants.Build.SDK_INT;
        wXMediaMessage.messageAction = null;
        wXMediaMessage.messageExt = "WX_GameCenter";
        if (x8.K0(mVarG.field_openId)) {
            m2.j("MicroMsg.DownloadAppUtil", "open id is null or nil, try to get from server:[%s]", mVarG.field_appName);
            qd3.p.ya().b(mVarG.field_appId);
        }
        iv4.a.a(new d(context, mVarG, wXMediaMessage, cVar));
    }

    public static void e(Context context, int i16, os1.a aVar) {
        int iD = w4.d(context);
        if (iD == 0) {
            iD = 1;
        } else if (iD == 1) {
            iD = 0;
        }
        g0.INSTANCE.c(16099, Integer.valueOf(iD), 17, 1701, 1, Integer.valueOf(i16), aVar.field_appId, "", "", Long.valueOf(aVar.field_downloadId), Integer.valueOf(aVar.field_ssid));
    }

    public static void f(Context context, os1.a aVar, k kVar) {
        if (context == null || kVar == null) {
            m2.e("MicroMsg.DownloadAppUtil", "showPauseDialog error context is null or pauseDialogCallback is null", null);
            return;
        }
        if (!(context instanceof Activity)) {
            m2.s("MicroMsg.DownloadAppUtil", "showPauseDialog error context is not Activity", null);
            kVar.d();
            return;
        }
        if (((Activity) context).isFinishing()) {
            m2.s("MicroMsg.DownloadAppUtil", "showPauseDialog error curActivity.isFinishing()", null);
            kVar.d();
            return;
        }
        i1 i1Var = new i1(context, 1, true);
        i1Var.f198461i = new e(context);
        int[] iArr = {0};
        i1Var.f198469q = new f(context, aVar, kVar);
        long j16 = aVar.field_totalSize;
        int i16 = j16 != 0 ? (int) ((aVar.field_downloadedSize * 100) / j16) : 0;
        StringBuilder sb6 = new StringBuilder(context.getString(R.string.lp6));
        sb6.append(i16);
        sb6.append(context.getString(R.string.lp7));
        i1Var.q(sb6, 17, 0);
        i1Var.m(context.getString(R.string.lp4));
        i1Var.A = new g(iArr, context, aVar, kVar);
        i1Var.n(true);
        i1Var.f198453d = new h(iArr, kVar);
        i1Var.u();
        if (!i1Var.i()) {
            m2.s("MicroMsg.DownloadAppUtil", "showPauseDialog error BottomSheet tryShow failed", null);
            kVar.d();
        }
        e(context, 1, aVar);
    }
}
