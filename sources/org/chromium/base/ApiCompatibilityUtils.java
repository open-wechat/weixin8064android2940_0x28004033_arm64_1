package org.chromium.base;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityOptions;
import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import android.hardware.display.DisplayManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.StrictMode;
import android.os.UserManager;
import android.provider.MediaStore;
import android.view.Display;
import android.view.View;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.lang.reflect.InvocationTargetException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class ApiCompatibilityUtils {
    private static final String TAG = "ApiCompatUtil";

    public static class ApisNMR1 {
        private ApisNMR1() {
        }

        public static boolean isDemoUser() {
            return ((UserManager) ContextUtils.getApplicationContext().getSystemService("user")).isDemoUser();
        }
    }

    public static class ApisO {
        private ApisO() {
        }

        public static Bundle createLaunchDisplayIdActivityOptions(int i16) {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            activityOptionsMakeBasic.setLaunchDisplayId(i16);
            return activityOptionsMakeBasic.toBundle();
        }

        public static void disableSmartSelectionTextClassifier(TextView textView) {
            textView.setTextClassifier(TextClassifier.NO_OP);
        }

        public static void initNotificationSettingsIntent(Intent intent, String str) {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", str);
        }
    }

    public static class ApisP {
        private ApisP() {
        }

        public static Bitmap getBitmapByUri(ContentResolver contentResolver, Uri uri) {
            return ImageDecoder.decodeBitmap(ImageDecoder.createSource(contentResolver, uri));
        }

        public static String getProcessName() {
            return Application.getProcessName();
        }
    }

    public static class ApisQ {
        private ApisQ() {
        }

        public static List<Integer> getTargetableDisplayIds(Activity activity) {
            DisplayManager displayManager;
            ArrayList arrayList = new ArrayList();
            if (activity == null || (displayManager = (DisplayManager) activity.getSystemService("display")) == null) {
                return arrayList;
            }
            Display[] displays = displayManager.getDisplays();
            ActivityManager activityManager = (ActivityManager) activity.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME);
            for (Display display : displays) {
                if (display.getState() == 2 && activityManager.isActivityStartAllowedOnDisplay(activity, display.getDisplayId(), new Intent(activity, activity.getClass()))) {
                    arrayList.add(Integer.valueOf(display.getDisplayId()));
                }
            }
            return arrayList;
        }

        public static boolean isRunningInUserTestHarness() {
            return ActivityManager.isRunningInUserTestHarness();
        }
    }

    private ApiCompatibilityUtils() {
    }

    public static int checkPermission(Context context, String str, int i16, int i17) {
        try {
            return context.checkPermission(str, i16, i17);
        } catch (RuntimeException unused) {
            return -1;
        }
    }

    public static void clearHandwritingBoundsOffsetBottom(View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (c4.b.c()) {
            try {
                float fFloatValue = ((Float) View.class.getMethod("getHandwritingBoundsOffsetTop", new Class[0]).invoke(view, new Object[0])).floatValue();
                float fFloatValue2 = ((Float) View.class.getMethod("getHandwritingBoundsOffsetLeft", new Class[0]).invoke(view, new Object[0])).floatValue();
                float fFloatValue3 = ((Float) View.class.getMethod("getHandwritingBoundsOffsetRight", new Class[0]).invoke(view, new Object[0])).floatValue();
                Class cls = Float.TYPE;
                View.class.getMethod("setHandwritingBoundsOffsets", cls, cls, cls, cls).invoke(view, Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue3), 0);
            } catch (IllegalAccessException | NoSuchMethodException | NullPointerException | InvocationTargetException unused) {
            }
        }
    }

    public static Bundle createLaunchDisplayIdActivityOptions(int i16) {
        if (Build.VERSION.SDK_INT >= 26) {
            return ApisO.createLaunchDisplayIdActivityOptions(i16);
        }
        return null;
    }

    public static void disableSmartSelectionTextClassifier(TextView textView) {
        if (Build.VERSION.SDK_INT >= 26) {
            ApisO.disableSmartSelectionTextClassifier(textView);
        }
    }

    public static Bitmap getBitmapByUri(ContentResolver contentResolver, Uri uri) {
        return Build.VERSION.SDK_INT >= 28 ? ApisP.getBitmapByUri(contentResolver, uri) : MediaStore.Images.Media.getBitmap(contentResolver, uri);
    }

    public static byte[] getBytesUtf8(String str) {
        return str.getBytes(StandardCharsets.UTF_8);
    }

    public static int getColor(Resources resources, int i16) {
        return resources.getColor(i16);
    }

    public static Drawable getDrawable(Resources resources, int i16) {
        return getDrawableForDensity(resources, i16, 0);
    }

    public static Drawable getDrawableForDensity(Resources resources, int i16, int i17) {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            return i17 == 0 ? resources.getDrawable(i16, null) : resources.getDrawableForDensity(i16, i17, null);
        } finally {
            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
        }
    }

    public static Intent getNotificationSettingsIntent() {
        Intent intent = new Intent();
        String packageName = ContextUtils.getApplicationContext().getPackageName();
        if (Build.VERSION.SDK_INT >= 26) {
            ApisO.initNotificationSettingsIntent(intent, packageName);
        } else {
            intent.setAction("android.settings.ACTION_APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", packageName);
            intent.putExtra("app_uid", ContextUtils.getApplicationContext().getApplicationInfo().uid);
        }
        return intent;
    }

    public static String getProcessName() {
        if (Build.VERSION.SDK_INT >= 28) {
            return ApisP.getProcessName();
        }
        try {
            return (String) Class.forName("android.app.ActivityThread").getMethod("currentProcessName", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception e16) {
            throw new RuntimeException(e16);
        }
    }

    public static List<Integer> getTargetableDisplayIds(Activity activity) {
        return Build.VERSION.SDK_INT >= 29 ? ApisQ.getTargetableDisplayIds(activity) : new ArrayList();
    }

    public static boolean isDemoUser() {
        return Build.VERSION.SDK_INT >= 25 && ApisNMR1.isDemoUser();
    }

    public static boolean isInMultiWindowMode(Activity activity) {
        return activity.isInMultiWindowMode();
    }

    public static boolean isRunningInUserTestHarness() {
        if (Build.VERSION.SDK_INT >= 29) {
            return ApisQ.isRunningInUserTestHarness();
        }
        return false;
    }

    public static <T> T requireNonNull(T t16) {
        t16.getClass();
        return t16;
    }

    public static void setActivityOptionsBackgroundActivityStartMode(ActivityOptions activityOptions) {
        if (c4.b.c()) {
            activityOptions.setPendingIntentBackgroundActivityStartMode(1);
        }
    }

    public static void setTextAppearance(TextView textView, int i16) {
        textView.setTextAppearance(textView.getContext(), i16);
    }

    public static <T> T requireNonNull(T t16, String str) {
        if (t16 != null) {
            return t16;
        }
        throw new NullPointerException(str);
    }
}
