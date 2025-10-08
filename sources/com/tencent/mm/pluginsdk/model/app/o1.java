package com.tencent.mm.pluginsdk.model.app;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.net.Uri;
import android.os.Build;
import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;
import com.tencent.mm.pluginsdk.model.app.IPCInstallApp;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public abstract class o1 {
    public static String a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            PackageInfo packageArchiveInfo = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getPackageArchiveInfo(str, 0);
            if (packageArchiveInfo != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ApplicationUtil", "get package name from archive filepath  :%s, package name is : %s", str, packageArchiveInfo.packageName);
                return packageArchiveInfo.packageName;
            }
            throw new RuntimeException("info is null; " + str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ApplicationUtil", "get package name from archive file path, failed : %s", e16.getMessage());
            return null;
        }
    }

    public static int b(String str) {
        if (x8.K0(str)) {
            return 0;
        }
        try {
            PackageInfo packageArchiveInfo = com.tencent.mm.sdk.platformtools.a3.f181960a.getPackageManager().getPackageArchiveInfo(str, 0);
            if (packageArchiveInfo != null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ApplicationUtil", "get package version code from archive filepath  :%s, package version code is : %d", str, Integer.valueOf(packageArchiveInfo.versionCode));
                return packageArchiveInfo.versionCode;
            }
            throw new RuntimeException("info is null; " + str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ApplicationUtil", "get package version code from archive file path, failed : %s", e16.getMessage());
            return 0;
        }
    }

    public static void c(Context context, Intent intent, pp4.d dVar, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ApplicationUtil", "installApp", null);
        if (z16 && Build.BRAND.equals("vivo")) {
            intent.putExtra("installDir", true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ApplicationUtil", "is vivo, try to prevent the interception", null);
        }
        try {
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ApplicationUtil", e16, "install app failed! %s", intent);
            if (dVar != null) {
                dVar.a(false);
            }
        }
        if (Build.VERSION.SDK_INT >= 26 && !context.getPackageManager().canRequestPackageInstalls()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ApplicationUtil", "request install apk permission", null);
            pp4.u.n(new Intent("android.settings.MANAGE_UNKNOWN_APP_SOURCES", Uri.parse("package:" + context.getPackageName())), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hht), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.g1g), new l1(context, intent, dVar));
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ApplicationUtil", "install directly", null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/pluginsdk/model/app/ApplicationUtil", "installApp", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/pluginsdk/permission/InstallApkListener;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/pluginsdk/model/app/ApplicationUtil", "installApp", "(Landroid/content/Context;Landroid/content/Intent;Lcom/tencent/mm/pluginsdk/permission/InstallApkListener;Z)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (dVar != null) {
            dVar.a(true);
        }
    }

    public static void d(Context context, String str, pp4.d dVar, boolean z16) {
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            e(context, str, dVar, z16);
        } else {
            com.tencent.mm.ipcinvoker.d0.d(MainProcessIPCService.f64459e, new IPCInstallApp.IPCInstallAppParam(1, str, null, z16), IPCInstallApp.class, new m1(dVar));
        }
    }

    public static void e(Context context, String str, pp4.d dVar, boolean z16) {
        Intent intent = new Intent("android.intent.action.VIEW");
        com.tencent.mm.sdk.platformtools.i1.e(context, intent, new r6(z7.a(str)), "application/vnd.android.package-archive", false);
        intent.addFlags(268435456);
        c(context, intent, dVar, z16);
    }
}
