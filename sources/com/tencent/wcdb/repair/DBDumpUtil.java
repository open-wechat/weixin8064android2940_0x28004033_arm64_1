package com.tencent.wcdb.repair;

import com.tencent.wcdb.database.SQLiteDatabase;
import com.tencent.wcdb.support.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public class DBDumpUtil {
    private static final String TAG = "WCDB.DBDumpUtil";

    public interface ExecuteSqlCallback {
        String preExecute(String str);
    }

    public static String buildColumnsString(ArrayList<String> arrayList) {
        if (arrayList == null || arrayList.size() == 0) {
            return "";
        }
        StringBuilder sb6 = new StringBuilder("(");
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            sb6.append(arrayList.get(i16));
            if (i16 != arrayList.size() - 1) {
                sb6.append(",");
            }
        }
        sb6.append(")");
        String string = sb6.toString();
        System.out.println(string);
        return string;
    }

    public static boolean doRecoveryDb(SQLiteDatabase sQLiteDatabase, String str, String str2, String str3) {
        return doRecoveryDb(sQLiteDatabase, str, str2, str3, null, null, null, true);
    }

    public static ArrayList<String> getColumnNamesFromSql(String str) {
        ArrayList<String> arrayList = new ArrayList<>();
        String[] strArrSplit = str.substring(str.indexOf("(") + 1, str.lastIndexOf(")")).trim().split(",");
        for (int i16 = 0; i16 < strArrSplit.length; i16++) {
            String strTrim = strArrSplit[i16].trim();
            strArrSplit[i16] = strTrim;
            arrayList.add(strArrSplit[i16].substring(0, strTrim.indexOf(" ")));
        }
        return arrayList;
    }

    public static String getTableNameFromSql(String str) {
        if (str.length() > 100) {
            str = str.substring(0, 100);
        }
        String[] strArrSplit = str.split("\\s");
        if (strArrSplit == null || strArrSplit.length <= 1) {
            return null;
        }
        return strArrSplit[2].replaceAll("\"", "");
    }

    private static native boolean nativeDumpDB(String str, String str2, String str3);

    private static native boolean nativeIsSqlComplete(String str);

    public static byte[] readFromFile(String str) throws Throwable {
        FileInputStream fileInputStream;
        int length;
        File file = new File(str);
        FileInputStream fileInputStream2 = null;
        if (!file.exists()) {
            Log.w(TAG, "readFromFile error, file is not exit, path = %s", str);
            return null;
        }
        try {
            length = (int) file.length();
            fileInputStream = new FileInputStream(file);
        } catch (Exception unused) {
            fileInputStream = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            byte[] bArr = new byte[length];
            int i16 = fileInputStream.read(bArr);
            if (i16 == length) {
                try {
                    fileInputStream.close();
                } catch (IOException unused2) {
                }
                return bArr;
            }
            Log.w(TAG, "readFromFile error, size is not equal, path = %s, file length is %d, count is %d", str, Integer.valueOf(length), Integer.valueOf(i16));
            try {
                fileInputStream.close();
            } catch (IOException unused3) {
            }
            return null;
        } catch (Exception unused4) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused5) {
                }
            }
            Log.e(TAG, "readFromFile failed!");
            return null;
        } catch (Throwable th7) {
            th = th7;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused6) {
                }
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00f2, code lost:
    
        if (r12.startsWith("CREATE TABLE") == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00f4, code lost:
    
        r7.put(r8, buildColumnsString(getColumnNamesFromSql(r12)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x0106, code lost:
    
        if (r12.startsWith("INSERT INTO") == false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0108, code lost:
    
        r5 = (java.lang.String) r7.get(r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0112, code lost:
    
        if (android.text.TextUtils.isEmpty(r5) != false) goto L70;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0114, code lost:
    
        r9 = new java.lang.StringBuilder("INSERT INTO ");
        r9.append("\"");
        r9.append(r8);
        r9.append("\"");
        r8 = r9.toString();
        r9.append(r5);
        r12 = r12.replace(r8, r9.toString());
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0133, code lost:
    
        if (r23 == null) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0135, code lost:
    
        r5 = r23.preExecute(r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x013a, code lost:
    
        r5 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x013f, code lost:
    
        if (android.text.TextUtils.isEmpty(r5) != false) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0141, code lost:
    
        r12 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0142, code lost:
    
        r11 = r11 + 1;
        r17.execSQL(r12);
        r13 = r13 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x014b, code lost:
    
        if (r13 < 100) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x014d, code lost:
    
        r17.setTransactionSuccessful();
        r17.endTransaction();
        r17.beginTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0156, code lost:
    
        r13 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:126:0x00ee A[EDGE_INSN: B:126:0x00ee->B:62:0x00ee BREAK  A[LOOP:1: B:14:0x0038->B:147:0x0038], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e1 A[Catch: all -> 0x01c9, IOException -> 0x01cb, TRY_LEAVE, TryCatch #6 {IOException -> 0x01cb, blocks: (B:12:0x002e, B:14:0x0038, B:19:0x0048, B:21:0x0060, B:37:0x008e, B:39:0x0094, B:40:0x009c, B:42:0x00a2, B:60:0x00e1, B:48:0x00b5, B:50:0x00bb, B:51:0x00c3, B:53:0x00c9, B:25:0x0069, B:27:0x0073, B:31:0x007e, B:33:0x0084, B:82:0x015e, B:85:0x0166), top: B:128:0x002e, outer: #3 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean doRecoveryDb(com.tencent.wcdb.database.SQLiteDatabase r17, java.lang.String r18, java.lang.String r19, java.lang.String r20, java.util.List<java.lang.String> r21, java.util.List<java.lang.String> r22, com.tencent.wcdb.repair.DBDumpUtil.ExecuteSqlCallback r23, boolean r24) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 491
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.wcdb.repair.DBDumpUtil.doRecoveryDb(com.tencent.wcdb.database.SQLiteDatabase, java.lang.String, java.lang.String, java.lang.String, java.util.List, java.util.List, com.tencent.wcdb.repair.DBDumpUtil$ExecuteSqlCallback, boolean):boolean");
    }
}
