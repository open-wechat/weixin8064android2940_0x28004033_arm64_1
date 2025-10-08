package com.google.android.gms.common.util;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.google.android.gms.common.internal.Preconditions;
import com.tencent.mapsdk.internal.rv;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Set;

/* loaded from: classes11.dex */
public final class DbUtils {
    private DbUtils() {
    }

    public static void clearDatabase(SQLiteDatabase sQLiteDatabase) {
        zza(sQLiteDatabase, "table", "sqlite_sequence", "android_metadata");
        zza(sQLiteDatabase, "trigger", new String[0]);
        zza(sQLiteDatabase, "view", new String[0]);
    }

    public static long countCurrentRowBytes(Cursor cursor) {
        return countCurrentRowBytes(cursor, Charset.forName(rv.f32703b));
    }

    public static long getDatabaseSize(Context context, String str) {
        try {
            File databasePath = context.getDatabasePath(str);
            if (databasePath != null) {
                return databasePath.length();
            }
            return 0L;
        } catch (SecurityException unused) {
            String strValueOf = String.valueOf(str);
            if (strValueOf.length() == 0) {
                return 0L;
            }
            "Failed to get db size for ".concat(strValueOf);
            return 0L;
        }
    }

    public static Integer getIntegerFromCursor(Cursor cursor, int i16) {
        return getIntegerFromCursor(cursor, i16, null);
    }

    public static Long getLongFromCursor(Cursor cursor, int i16) {
        return getLongFromCursor(cursor, i16, null);
    }

    public static String getStringFromCursor(Cursor cursor, int i16) {
        return getStringFromCursor(cursor, i16, null);
    }

    public static void putIntegerIntoContentValues(ContentValues contentValues, String str, Integer num) {
        if (num != null) {
            contentValues.put(str, num);
        } else {
            contentValues.putNull(str);
        }
    }

    public static void putLongIntoContentValues(ContentValues contentValues, String str, Long l16) {
        if (l16 != null) {
            contentValues.put(str, l16);
        } else {
            contentValues.putNull(str);
        }
    }

    public static void putStringIntoContentValues(ContentValues contentValues, String str, String str2) {
        if (str2 != null) {
            contentValues.put(str, str2);
        } else {
            contentValues.putNull(str);
        }
    }

    private static void zza(SQLiteDatabase sQLiteDatabase, String str, String... strArr) {
        Preconditions.checkArgument("table".equals(str) || "view".equals(str) || "trigger".equals(str));
        Cursor cursorQuery = sQLiteDatabase.query("SQLITE_MASTER", new String[]{TPReportKeys.PlayerStep.PLAYER_TRACK_NAME}, "type == ?", new String[]{str}, null, null, null);
        try {
            Set of6 = CollectionUtils.setOf((Object[]) strArr);
            while (cursorQuery.moveToNext()) {
                String string = cursorQuery.getString(0);
                if (!of6.contains(string)) {
                    StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 8 + String.valueOf(string).length());
                    sb6.append("DROP ");
                    sb6.append(str);
                    sb6.append(" '");
                    sb6.append(string);
                    sb6.append("'");
                    sQLiteDatabase.execSQL(sb6.toString());
                }
            }
            cursorQuery.close();
        } finally {
        }
    }

    public static long countCurrentRowBytes(Cursor cursor, Charset charset) {
        long j16;
        int length;
        long j17 = 0;
        for (int i16 = 0; i16 < cursor.getColumnCount(); i16++) {
            int type = cursor.getType(i16);
            if (type == 0 || type == 1 || type == 2) {
                j16 = 4;
            } else {
                if (type == 3) {
                    length = cursor.getString(i16).getBytes(charset).length;
                } else if (type == 4) {
                    length = cursor.getBlob(i16).length;
                }
                j16 = length;
            }
            j17 += j16;
        }
        return j17;
    }

    public static Integer getIntegerFromCursor(Cursor cursor, int i16, Integer num) {
        return (i16 < 0 || cursor.isNull(i16)) ? num : Integer.valueOf(cursor.getInt(i16));
    }

    public static Long getLongFromCursor(Cursor cursor, int i16, Long l16) {
        return (i16 < 0 || cursor.isNull(i16)) ? l16 : Long.valueOf(cursor.getLong(i16));
    }

    public static String getStringFromCursor(Cursor cursor, int i16, String str) {
        return (i16 < 0 || cursor.isNull(i16)) ? str : cursor.getString(i16);
    }
}
