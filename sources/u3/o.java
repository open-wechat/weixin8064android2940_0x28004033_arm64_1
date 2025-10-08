package u3;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import android.os.Build;
import android.os.Process;

/* loaded from: classes11.dex */
public abstract class o {
    public static int a(Context context, String str) {
        return b(context, str, Binder.getCallingPid(), Binder.getCallingUid(), Binder.getCallingPid() == Process.myPid() ? context.getPackageName() : null);
    }

    public static int b(Context context, String str, int i16, int i17, String str2) {
        int iC;
        if (context.checkPermission(str, i16, i17) == -1) {
            return -1;
        }
        String strD = s3.o.d(str);
        if (strD == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i17);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        if (!(Process.myUid() == i17 && f4.c.a(context.getPackageName(), str2)) || Build.VERSION.SDK_INT < 29) {
            iC = s3.o.c((AppOpsManager) s3.o.a(context, AppOpsManager.class), strD, str2);
        } else {
            AppOpsManager appOpsManagerC = s3.p.c(context);
            iC = s3.p.a(appOpsManagerC, strD, Binder.getCallingUid(), str2);
            if (iC == 0) {
                iC = s3.p.a(appOpsManagerC, strD, i17, s3.p.b(context));
            }
        }
        return iC == 0 ? 0 : -2;
    }

    public static int c(Context context, String str) {
        return b(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
