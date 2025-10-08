package qg;

import android.content.Context;
import android.os.CancellationSignal;
import java.io.File;
import java.io.FileFilter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes11.dex */
public abstract class a0 {
    public static File a(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + "/wechat-backtrace/clean-up.timestamp");
        file.getParentFile().mkdirs();
        return file;
    }

    public static String b(c0 c0Var) {
        return c0Var.f336603a.getFilesDir().getAbsolutePath() + "/wechat-backtrace/saving-cache/";
    }

    public static File c(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + "/wechat-backtrace/disk-usage.timestamp");
        file.getParentFile().mkdirs();
        return file;
    }

    public static void d(Context context, Map map) throws Throwable {
        File fileJ = j(context);
        StringBuffer stringBuffer = new StringBuffer();
        for (Map.Entry entry : map.entrySet()) {
            stringBuffer.append(((String) entry.getKey()) + "|" + entry.getValue() + "\n");
        }
        m(fileJ, stringBuffer.toString());
    }

    public static void e(File file, CancellationSignal cancellationSignal, FileFilter fileFilter) {
        if (!file.isDirectory()) {
            fileFilter.accept(file);
            cancellationSignal.throwIfCanceled();
            return;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                e(file2, cancellationSignal, fileFilter);
                cancellationSignal.throwIfCanceled();
            }
        }
    }

    public static void f(Context context) throws IOException {
        File fileC = c(context);
        try {
            fileC.createNewFile();
            fileC.setLastModified(System.currentTimeMillis());
        } catch (IOException e16) {
            vi.j.d("Matrix.Backtrace.WarmUp", e16, "", new Object[0]);
        }
    }

    public static boolean g(Context context) throws IOException {
        File fileA = a(context);
        if (fileA.exists()) {
            return System.currentTimeMillis() - fileA.lastModified() >= 172800000;
        }
        try {
            fileA.createNewFile();
        } catch (IOException e16) {
            vi.j.d("Matrix.Backtrace.WarmUp", e16, "", new Object[0]);
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
    
        r8 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x002e, code lost:
    
        vi.j.d("Matrix.Backtrace.WarmUp", r8, "", new java.lang.Object[0]);
     */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x005c: MOVE (r3 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:37:0x005c */
    /* JADX WARN: Removed duplicated region for block: B:45:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String h(java.io.File r8, int r9) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = "Matrix.Backtrace.WarmUp"
            boolean r2 = r8.isFile()
            r3 = 0
            if (r2 == 0) goto L6a
            r2 = 0
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            r5 = 4096(0x1000, float:5.74E-42)
            r4.<init>(r5)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            java.io.FileReader r5 = new java.io.FileReader     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            r5.<init>(r8)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L47
            r8 = 1024(0x400, float:1.435E-42)
            char[] r8 = new char[r8]     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L5b
            r6 = r2
        L1d:
            int r7 = r5.read(r8)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L5b
            if (r7 <= 0) goto L34
            r4.append(r8, r2, r7)     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L5b
            int r6 = r6 + r7
            if (r6 <= r9) goto L1d
            r5.close()     // Catch: java.io.IOException -> L2d
            goto L33
        L2d:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r2]
            vi.j.d(r1, r8, r0, r9)
        L33:
            return r3
        L34:
            java.lang.String r8 = r4.toString()     // Catch: java.lang.Exception -> L43 java.lang.Throwable -> L5b
            r5.close()     // Catch: java.io.IOException -> L3c
            goto L42
        L3c:
            r9 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r2]
            vi.j.d(r1, r9, r0, r2)
        L42:
            return r8
        L43:
            r8 = move-exception
            goto L49
        L45:
            r8 = move-exception
            goto L5d
        L47:
            r8 = move-exception
            r5 = r3
        L49:
            java.lang.Object[] r9 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L5b
            vi.j.d(r1, r8, r0, r9)     // Catch: java.lang.Throwable -> L5b
            if (r5 == 0) goto L6a
            r5.close()     // Catch: java.io.IOException -> L54
            goto L6a
        L54:
            r8 = move-exception
            java.lang.Object[] r9 = new java.lang.Object[r2]
            vi.j.d(r1, r8, r0, r9)
            goto L6a
        L5b:
            r8 = move-exception
            r3 = r5
        L5d:
            if (r3 == 0) goto L69
            r3.close()     // Catch: java.io.IOException -> L63
            goto L69
        L63:
            r9 = move-exception
            java.lang.Object[] r2 = new java.lang.Object[r2]
            vi.j.d(r1, r9, r0, r2)
        L69:
            throw r8
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: qg.a0.h(java.io.File, int):java.lang.String");
    }

    public static boolean i(Context context) throws IOException {
        File fileC = c(context);
        if (fileC.exists()) {
            return System.currentTimeMillis() - fileC.lastModified() >= 259200000;
        }
        try {
            fileC.createNewFile();
        } catch (IOException e16) {
            vi.j.d("Matrix.Backtrace.WarmUp", e16, "", new Object[0]);
        }
        return false;
    }

    public static File j(Context context) throws IOException {
        File file = new File(context.getFilesDir().getAbsolutePath() + "/wechat-backtrace/unfinished");
        file.getParentFile().mkdirs();
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (IOException e16) {
                vi.j.d("Matrix.Backtrace.WarmUp", e16, "", new Object[0]);
            }
        }
        return file;
    }

    public static String k(String str, int i16) {
        return str + ":" + i16;
    }

    public static File l(Context context) {
        File file = new File(context.getFilesDir().getAbsolutePath() + "/wechat-backtrace/warmed-up");
        file.getParentFile().mkdirs();
        return file;
    }

    public static boolean m(File file, String str) throws Throwable {
        if (file.isFile()) {
            FileWriter fileWriter = null;
            try {
                try {
                    FileWriter fileWriter2 = new FileWriter(file);
                    try {
                        fileWriter2.write(str);
                        try {
                            fileWriter2.close();
                            return true;
                        } catch (IOException e16) {
                            vi.j.d("Matrix.Backtrace.WarmUp", e16, "", new Object[0]);
                            return true;
                        }
                    } catch (Exception e17) {
                        e = e17;
                        fileWriter = fileWriter2;
                        vi.j.d("Matrix.Backtrace.WarmUp", e, "", new Object[0]);
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException e18) {
                                vi.j.d("Matrix.Backtrace.WarmUp", e18, "", new Object[0]);
                            }
                        }
                        return false;
                    } catch (Throwable th6) {
                        th = th6;
                        fileWriter = fileWriter2;
                        if (fileWriter != null) {
                            try {
                                fileWriter.close();
                            } catch (IOException e19) {
                                vi.j.d("Matrix.Backtrace.WarmUp", e19, "", new Object[0]);
                            }
                        }
                        throw th;
                    }
                } catch (Exception e26) {
                    e = e26;
                }
            } catch (Throwable th7) {
                th = th7;
            }
        }
        return false;
    }
}
