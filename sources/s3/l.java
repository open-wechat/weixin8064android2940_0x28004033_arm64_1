package s3;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.view.View;

/* loaded from: classes9.dex */
public abstract class l {
    public static ActivityOptions a() {
        return ActivityOptions.makeBasic();
    }

    public static ActivityOptions b(View view, int i16, int i17, int i18, int i19) {
        return ActivityOptions.makeClipRevealAnimation(view, i16, i17, i18, i19);
    }

    public static void c(ActivityOptions activityOptions, PendingIntent pendingIntent) {
        activityOptions.requestUsageTimeReport(pendingIntent);
    }
}
