package g4;

import android.app.Activity;
import android.view.DragAndDropPermissions;
import android.view.DragEvent;

/* loaded from: classes7.dex */
public abstract class q {
    public static void a(DragAndDropPermissions dragAndDropPermissions) {
        dragAndDropPermissions.release();
    }

    public static DragAndDropPermissions b(Activity activity, DragEvent dragEvent) {
        return activity.requestDragAndDropPermissions(dragEvent);
    }
}
