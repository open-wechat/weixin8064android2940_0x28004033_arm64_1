package s3;

import android.app.NotificationManager;

/* loaded from: classes9.dex */
public abstract class f1 {
    public static boolean a(NotificationManager notificationManager) {
        return notificationManager.areNotificationsEnabled();
    }

    public static int b(NotificationManager notificationManager) {
        return notificationManager.getImportance();
    }
}
