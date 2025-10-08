package com.google.android.gms.common.wrappers;

import android.app.Activity;
import android.app.AppOpsManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Process;
import com.google.android.gms.common.util.PlatformVersion;
import f4.d;
import u3.o;

/* loaded from: classes11.dex */
public class PackageManagerWrapper {
    private final Context zzjp;

    public PackageManagerWrapper(Context context) {
        this.zzjp = context;
    }

    public boolean allowApiAccess(String str, int i16) {
        return true;
    }

    public void checkCallerIsNotInstantApp() {
        if (isCallerInstantApp()) {
            throw new SecurityException("This operation is not supported for instant apps.");
        }
    }

    public int checkCallingOrSelfPermission(String str) {
        return this.zzjp.checkCallingOrSelfPermission(str);
    }

    public int checkCallingOrSelfPermissionAndAppOps(String str) {
        return o.a(this.zzjp, str);
    }

    public int checkCallingPermission(String str) {
        return this.zzjp.checkCallingPermission(str);
    }

    public int checkCallingPermissionAndAppOps(String str, String str2) {
        Context context = this.zzjp;
        if (Binder.getCallingPid() == Process.myPid()) {
            return -1;
        }
        return o.b(context, str, Binder.getCallingPid(), Binder.getCallingUid(), str2);
    }

    public void checkPackage(int i16, String str) {
        if (uidHasPackageName(i16, str)) {
            return;
        }
        StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 39);
        sb6.append("Package ");
        sb6.append(str);
        sb6.append(" does not belong to ");
        sb6.append(i16);
        throw new SecurityException(sb6.toString());
    }

    public int checkPermission(String str, int i16, int i17) {
        return this.zzjp.checkPermission(str, i16, i17);
    }

    public int checkPermissionAndAppOps(String str, int i16, int i17, String str2) {
        return o.b(this.zzjp, str, i16, i17, str2);
    }

    public ApplicationInfo getApplicationInfo(String str, int i16) {
        return this.zzjp.getPackageManager().getApplicationInfo(str, i16);
    }

    public CharSequence getApplicationLabel(String str) {
        return this.zzjp.getPackageManager().getApplicationLabel(this.zzjp.getPackageManager().getApplicationInfo(str, 0));
    }

    public d getApplicationLabelAndIcon(String str) throws PackageManager.NameNotFoundException {
        ApplicationInfo applicationInfo = this.zzjp.getPackageManager().getApplicationInfo(str, 0);
        return new d(this.zzjp.getPackageManager().getApplicationLabel(applicationInfo), this.zzjp.getPackageManager().getApplicationIcon(applicationInfo));
    }

    public ComponentName getCallingActivity(Activity activity) {
        return activity.getCallingActivity();
    }

    public String getCallingPackage(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity == null) {
            return null;
        }
        String packageName = callingActivity.getPackageName();
        if (packageName != null) {
            return packageName;
        }
        new StringBuilder(String.valueOf(callingActivity).length() + 54);
        return null;
    }

    public Context getContext() {
        return this.zzjp;
    }

    public PackageInfo getPackageInfo(String str, int i16) {
        return this.zzjp.getPackageManager().getPackageInfo(str, i16);
    }

    public String[] getPackagesForUid(int i16) {
        return this.zzjp.getPackageManager().getPackagesForUid(i16);
    }

    public boolean isCallerInstantApp() {
        String nameForUid;
        if (Binder.getCallingUid() == Process.myUid()) {
            return InstantApps.isInstantApp(this.zzjp);
        }
        if (!PlatformVersion.isAtLeastO() || (nameForUid = this.zzjp.getPackageManager().getNameForUid(Binder.getCallingUid())) == null) {
            return false;
        }
        return this.zzjp.getPackageManager().isInstantApp(nameForUid);
    }

    public boolean isInstantAppUid(int i16) {
        return false;
    }

    public boolean uidHasPackageName(int i16, String str) {
        if (PlatformVersion.isAtLeastKitKat()) {
            try {
                ((AppOpsManager) this.zzjp.getSystemService("appops")).checkPackage(i16, str);
                return true;
            } catch (SecurityException unused) {
                return false;
            }
        }
        String[] packagesForUid = this.zzjp.getPackageManager().getPackagesForUid(i16);
        if (str != null && packagesForUid != null) {
            for (String str2 : packagesForUid) {
                if (str.equals(str2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Deprecated
    public int checkCallingPermission(String str, String str2) {
        return checkPermission(str, str2);
    }

    @Deprecated
    public int checkPermission(String str, int i16, int i17, String str2) {
        return checkPermission(str, i16, i17);
    }

    public int checkPermission(String str, String str2) {
        return this.zzjp.getPackageManager().checkPermission(str, str2);
    }
}
