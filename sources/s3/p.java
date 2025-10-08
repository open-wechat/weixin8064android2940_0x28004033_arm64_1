package s3;

import android.app.AppOpsManager;
import android.content.Context;

/* loaded from: classes11.dex */
public abstract class p {
    public static int a(AppOpsManager appOpsManager, String str, int i16, String str2) {
        if (appOpsManager == null) {
            return 1;
        }
        return appOpsManager.checkOpNoThrow(str, i16, str2);
    }

    public static String b(Context context) {
        return context.getOpPackageName();
    }

    public static AppOpsManager c(Context context) {
        return (AppOpsManager) context.getSystemService(AppOpsManager.class);
    }
}
