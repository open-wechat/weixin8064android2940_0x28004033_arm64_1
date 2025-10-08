package androidx.camera.core.internal.utils;

import android.content.ContentResolver;
import android.database.Cursor;
import android.net.Uri;
import androidx.camera.core.Logger;

/* loaded from: classes10.dex */
public final class VideoUtil {
    private static final String TAG = "VideoUtil";

    private VideoUtil() {
    }

    public static String getAbsolutePathFromUri(ContentResolver contentResolver, Uri uri) {
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = contentResolver.query(uri, new String[]{"_data"}, null, null, null);
                cursorQuery.getClass();
                int columnIndexOrThrow = cursorQuery.getColumnIndexOrThrow("_data");
                cursorQuery.moveToFirst();
                String string = cursorQuery.getString(columnIndexOrThrow);
                cursorQuery.close();
                return string;
            } catch (RuntimeException e16) {
                Logger.e(TAG, String.format("Failed in getting absolute path for Uri %s with Exception %s", uri.toString(), e16.toString()));
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return "";
            }
        } catch (Throwable th6) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th6;
        }
    }
}
