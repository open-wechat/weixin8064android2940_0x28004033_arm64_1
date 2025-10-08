package sa;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.List;

/* loaded from: classes11.dex */
public final class f {

    /* renamed from: a */
    public final Context f354135a;

    /* renamed from: b */
    public String f354136b;

    /* renamed from: c */
    public String f354137c;

    /* renamed from: d */
    public int f354138d;

    /* renamed from: e */
    public int f354139e = 0;

    public f(Context context) {
        this.f354135a = context;
    }

    public static String a(na.b bVar) {
        bVar.d();
        String str = bVar.f309476c.f309485e;
        if (str != null) {
            return str;
        }
        bVar.d();
        String str2 = bVar.f309476c.f309482b;
        if (!str2.startsWith("1:")) {
            return str2;
        }
        String[] strArrSplit = str2.split(":");
        if (strArrSplit.length < 2) {
            return null;
        }
        String str3 = strArrSplit[1];
        if (str3.isEmpty()) {
            return null;
        }
        return str3;
    }

    public final synchronized void b() {
        PackageInfo packageInfoC = c(this.f354135a.getPackageName());
        if (packageInfoC != null) {
            this.f354136b = Integer.toString(packageInfoC.versionCode);
            this.f354137c = packageInfoC.versionName;
        }
    }

    public final PackageInfo c(String str) {
        try {
            return this.f354135a.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException e16) {
            new StringBuilder(String.valueOf(e16).length() + 23);
            return null;
        }
    }

    public final synchronized int d() {
        int i16 = this.f354139e;
        if (i16 != 0) {
            return i16;
        }
        PackageManager packageManager = this.f354135a.getPackageManager();
        if (packageManager.checkPermission("com.google.android.c2dm.permission.SEND", "com.google.android.gms") == -1) {
            return 0;
        }
        if (!PlatformVersion.isAtLeastO()) {
            Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
            intent.setPackage("com.google.android.gms");
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
            if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                this.f354139e = 1;
                return 1;
            }
        }
        Intent intent2 = new Intent("com.google.iid.TOKEN_REQUEST");
        intent2.setPackage("com.google.android.gms");
        List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 0);
        if (listQueryBroadcastReceivers != null && listQueryBroadcastReceivers.size() > 0) {
            this.f354139e = 2;
            return 2;
        }
        if (PlatformVersion.isAtLeastO()) {
            this.f354139e = 2;
        } else {
            this.f354139e = 1;
        }
        return this.f354139e;
    }

    public final synchronized String e() {
        if (this.f354136b == null) {
            b();
        }
        return this.f354136b;
    }
}
