package com.tencent.wcdb.support;

import com.tencent.wcdb.DatabaseErrorHandler;
import com.tencent.wcdb.FileUtils;
import com.tencent.wcdb.database.SQLiteCipherSpec;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.database.SQLiteGlobal;
import com.tencent.wxmm.v2helper;
import java.io.File;

/* loaded from: classes10.dex */
public final class Context {
    public static final int MODE_ENABLE_WRITE_AHEAD_LOGGING = 8;

    static {
        SQLiteGlobal.initialize();
    }

    private static File getDataDirFile(android.content.Context context) {
        if (context == null) {
            throw new RuntimeException("Not supported in system context");
        }
        String str = context.getApplicationInfo().dataDir;
        if (str != null) {
            return new File(str);
        }
        return null;
    }

    private static File getDatabasesDir(android.content.Context context) {
        File file = new File(getDataDirFile(context), "databases");
        return file.getPath().equals("databases") ? new File("/data/system") : file;
    }

    private static File makeFilename(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        throw new IllegalArgumentException("File " + str + " contains a path separator");
    }

    public static SQLiteDatabase openOrCreateDatabase(android.content.Context context, String str, int i16, SQLiteDatabase.CursorFactory cursorFactory) {
        return openOrCreateDatabase(context, str, null, null, i16, cursorFactory, null, 0);
    }

    private static void setFilePermissionsFromMode(String str, int i16, int i17) {
        int i18 = i17 | v2helper.EMethodSetSendToNetworkOn;
        if ((i16 & 1) != 0) {
            i18 |= 4;
        }
        if ((i16 & 2) != 0) {
            i18 |= 2;
        }
        FileUtils.setPermissions(str, i18, -1, -1);
    }

    private static File validateFilePath(android.content.Context context, String str, boolean z16) {
        File databasesDir;
        File fileMakeFilename;
        char cCharAt = str.charAt(0);
        char c16 = File.separatorChar;
        if (cCharAt == c16) {
            databasesDir = new File(str.substring(0, str.lastIndexOf(c16)));
            fileMakeFilename = new File(databasesDir, str.substring(str.lastIndexOf(File.separatorChar)));
        } else {
            databasesDir = getDatabasesDir(context);
            fileMakeFilename = makeFilename(databasesDir, str);
        }
        if (z16 && !databasesDir.isDirectory() && databasesDir.mkdir()) {
            FileUtils.setPermissions(databasesDir.getPath(), 505, -1, -1);
        }
        return fileMakeFilename;
    }

    public static SQLiteDatabase openOrCreateDatabase(android.content.Context context, String str, int i16, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return openOrCreateDatabase(context, str, null, null, i16, cursorFactory, databaseErrorHandler, 0);
    }

    public static SQLiteDatabase openOrCreateDatabase(android.content.Context context, String str, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec, int i16, SQLiteDatabase.CursorFactory cursorFactory) {
        return openOrCreateDatabase(context, str, bArr, sQLiteCipherSpec, i16, cursorFactory, null, 0);
    }

    public static SQLiteDatabase openOrCreateDatabase(android.content.Context context, String str, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec, int i16, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler) {
        return openOrCreateDatabase(context, str, bArr, sQLiteCipherSpec, i16, cursorFactory, databaseErrorHandler, 0);
    }

    public static SQLiteDatabase openOrCreateDatabase(android.content.Context context, String str, byte[] bArr, SQLiteCipherSpec sQLiteCipherSpec, int i16, SQLiteDatabase.CursorFactory cursorFactory, DatabaseErrorHandler databaseErrorHandler, int i17) {
        File fileValidateFilePath = validateFilePath(context, str, true);
        SQLiteDatabase sQLiteDatabaseOpenDatabase = SQLiteDatabase.openDatabase(fileValidateFilePath.getPath(), bArr, sQLiteCipherSpec, cursorFactory, (i16 & 8) != 0 ? 805306368 : 268435456, databaseErrorHandler, i17);
        setFilePermissionsFromMode(fileValidateFilePath.getPath(), i16, 0);
        return sQLiteDatabaseOpenDatabase;
    }
}
