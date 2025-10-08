package s3;

import android.app.Notification;
import android.app.Service;
import android.os.Build;

/* loaded from: classes11.dex */
public abstract class w1 {
    public static void a(Service service, int i16, Notification notification, int i17) {
        int i18 = Build.VERSION.SDK_INT;
        if (i18 >= 34) {
            v1.a(service, i16, notification, i17);
        } else if (i18 >= 29) {
            u1.a(service, i16, notification, i17);
        } else {
            service.startForeground(i16, notification);
        }
    }
}
