package s3;

import android.app.Notification;
import android.content.LocusId;

/* loaded from: classes11.dex */
public abstract class b1 {
    public static Notification.Builder a(Notification.Builder builder, boolean z16) {
        return builder.setAllowSystemGeneratedContextualActions(z16);
    }

    public static Notification.Builder b(Notification.Builder builder, Notification.BubbleMetadata bubbleMetadata) {
        return builder.setBubbleMetadata(bubbleMetadata);
    }

    public static Notification.Action.Builder c(Notification.Action.Builder builder, boolean z16) {
        return builder.setContextual(z16);
    }

    public static Notification.Builder d(Notification.Builder builder, Object obj) {
        return builder.setLocusId((LocusId) obj);
    }
}
