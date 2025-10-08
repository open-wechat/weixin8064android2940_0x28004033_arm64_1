package vi;

import android.app.ActivityManager;
import android.os.Build;

/* loaded from: classes8.dex */
public abstract class z {
    public static final String a(ActivityManager.RecentTaskInfo contentToString) {
        kotlin.jvm.internal.o.g(contentToString, "$this$contentToString");
        if (Build.VERSION.SDK_INT >= 29) {
            String string = contentToString.toString();
            kotlin.jvm.internal.o.f(string, "this.toString()");
            return string;
        }
        try {
            return "RecentTaskInfo{id=" + contentToString.id + " persistentId=" + contentToString.persistentId + " baseIntent=" + contentToString.baseIntent + " baseActivity=" + contentToString.baseActivity + " topActivity=" + contentToString.topActivity + " origActivity=" + contentToString.origActivity + " numActivities=" + contentToString.numActivities + "}";
        } catch (Throwable unused) {
            String string2 = contentToString.toString();
            kotlin.jvm.internal.o.f(string2, "this.toString()");
            return string2;
        }
    }
}
