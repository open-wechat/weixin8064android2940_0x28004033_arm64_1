package org.chromium.base.compat;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.PictureInPictureParams;
import android.app.Service;
import android.content.ClipData;
import android.content.ClipDescription;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.view.Display;
import android.view.textclassifier.TextClassification;
import android.view.textclassifier.TextLinks;
import android.view.textclassifier.TextSelection;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import org.chromium.base.ApiCompatibilityUtils;
import org.chromium.base.ContextUtils;
import org.chromium.base.Log;

/* loaded from: classes11.dex */
public final class ApiHelperForS {
    private static final String TAG = "ApiHelperForS";

    private ApiHelperForS() {
    }

    public static Context createWindowContext(Context context, Display display, int i16, Bundle bundle) {
        return context.createWindowContext(display, i16, bundle);
    }

    public static float getConfidenceScore(ClipDescription clipDescription, String str) {
        return clipDescription.getConfidenceScore(str);
    }

    public static int getPendingIntentMutableFlag() {
        return TPMediaCodecProfileLevel.HEVCHighTierLevel62;
    }

    public static TextClassification getTextClassification(TextSelection textSelection) {
        return textSelection.getTextClassification();
    }

    public static TextLinks getTextLinks(ClipData.Item item) {
        return item.getTextLinks();
    }

    public static boolean hasBluetoothConnectPermission() {
        return ApiCompatibilityUtils.checkPermission(ContextUtils.getApplicationContext(), "android.permission.BLUETOOTH_CONNECT", Process.myPid(), Process.myUid()) == 0;
    }

    public static boolean isGetClassificationStatusIsComplete(ClipDescription clipDescription) {
        return clipDescription.getClassificationStatus() == 3;
    }

    public static boolean isStyleText(ClipDescription clipDescription) {
        return clipDescription.isStyledText();
    }

    public static void setAutoEnterEnabled(PictureInPictureParams.Builder builder, boolean z16) {
        builder.setAutoEnterEnabled(z16);
    }

    public static TextSelection.Request.Builder setIncludeTextClassification(TextSelection.Request.Builder builder, boolean z16) {
        return builder.setIncludeTextClassification(z16);
    }

    public static void startForeground(Service service, int i16, Notification notification, int i17) {
        try {
            service.startForeground(i16, notification, i17);
        } catch (ForegroundServiceStartNotAllowedException e16) {
            Log.e(TAG, "Cannot run service as foreground: " + e16 + " for notification channel " + notification.getChannelId() + " notification id " + i16);
        }
    }
}
