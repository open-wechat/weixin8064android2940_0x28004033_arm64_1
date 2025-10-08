package tc5;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

/* loaded from: classes6.dex */
public class j extends sc5.g {
    public final String b(Context context, String str) {
        Cursor cursorQuery;
        try {
            cursorQuery = context.getContentResolver().query(Uri.parse("content://com.meizu.flyme.openidsdk/"), null, null, new String[]{str}, null);
        } catch (Throwable unused) {
            cursorQuery = null;
        }
        String string = "";
        if (cursorQuery == null) {
            return "";
        }
        if (cursorQuery.moveToNext()) {
            try {
                string = cursorQuery.getString(cursorQuery.getColumnIndex("value"));
            } catch (Throwable unused2) {
            }
            try {
                cursorQuery.close();
            } catch (Throwable unused3) {
            }
        }
        return string;
    }
}
