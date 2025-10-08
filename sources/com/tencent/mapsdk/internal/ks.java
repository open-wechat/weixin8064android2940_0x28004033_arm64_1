package com.tencent.mapsdk.internal;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.CopyOption;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.regex.Pattern;

/* loaded from: classes11.dex */
public final class ks {

    /* renamed from: a, reason: collision with root package name */
    public static final int f31621a = 1024;

    /* renamed from: b, reason: collision with root package name */
    public static final int f31622b = 1048576;

    /* renamed from: c, reason: collision with root package name */
    public static final int f31623c = 1073741824;

    /* renamed from: d, reason: collision with root package name */
    public static File f31624d = null;

    /* renamed from: e, reason: collision with root package name */
    private static final String f31625e = "FileUtil";

    /* renamed from: f, reason: collision with root package name */
    private static final ln f31626f = new ln();

    public static File a(File file, String str) {
        if (file == null || TextUtils.isEmpty(str)) {
            return null;
        }
        File file2 = new File(file, str);
        file2.mkdirs();
        return file2;
    }

    public static File b(File file, String str) {
        File file2 = null;
        if (file != null && !TextUtils.isEmpty(str)) {
            int iLastIndexOf = str.lastIndexOf(File.separator);
            if (iLastIndexOf != -1) {
                String strSubstring = str.substring(iLastIndexOf + 1);
                File file3 = new File(file, str.substring(0, iLastIndexOf));
                str = strSubstring;
                file = file3;
            }
            if (!file.exists() && !file.mkdirs()) {
                if (Log.isLoggable(f31625e, 6)) {
                    file.getAbsolutePath();
                }
                return null;
            }
            file2 = new File(file, str);
            try {
                if (!file2.exists() && !file2.createNewFile() && Log.isLoggable(f31625e, 6)) {
                    file2.getAbsolutePath();
                }
            } catch (IOException unused) {
                Log.isLoggable(f31625e, 6);
            }
        }
        return file2;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x005c A[EXC_TOP_SPLITTER, PHI: r1
  0x005c: PHI (r1v6 java.io.FileInputStream) = (r1v5 java.io.FileInputStream), (r1v7 java.io.FileInputStream) binds: [B:34:0x005a, B:40:0x006a] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] c(java.io.File r6) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r6 == 0) goto L6d
            boolean r1 = r6.exists()
            if (r1 != 0) goto Lb
            goto L6d
        Lb:
            java.io.FileInputStream r1 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L50 java.io.FileNotFoundException -> L60
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L3e java.io.IOException -> L50 java.io.FileNotFoundException -> L60
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L3a java.io.FileNotFoundException -> L3c
            r6.<init>()     // Catch: java.lang.Throwable -> L35 java.io.IOException -> L3a java.io.FileNotFoundException -> L3c
            r2 = 1024(0x400, float:1.435E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L52 java.io.FileNotFoundException -> L62
        L19:
            int r3 = r1.read(r2)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L52 java.io.FileNotFoundException -> L62
            r4 = -1
            if (r3 == r4) goto L25
            r4 = 0
            r6.write(r2, r4, r3)     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L52 java.io.FileNotFoundException -> L62
            goto L19
        L25:
            byte[] r0 = r6.toByteArray()     // Catch: java.lang.Throwable -> L33 java.io.IOException -> L52 java.io.FileNotFoundException -> L62
            r6.flush()     // Catch: java.io.IOException -> L2f
            r6.close()     // Catch: java.io.IOException -> L2f
        L2f:
            r1.close()     // Catch: java.io.IOException -> L32
        L32:
            return r0
        L33:
            r0 = move-exception
            goto L42
        L35:
            r6 = move-exception
            r5 = r0
            r0 = r6
            r6 = r5
            goto L42
        L3a:
            r6 = r0
            goto L52
        L3c:
            r6 = r0
            goto L62
        L3e:
            r6 = move-exception
            r1 = r0
            r0 = r6
            r6 = r1
        L42:
            if (r6 == 0) goto L4a
            r6.flush()     // Catch: java.io.IOException -> L4a
            r6.close()     // Catch: java.io.IOException -> L4a
        L4a:
            if (r1 == 0) goto L4f
            r1.close()     // Catch: java.io.IOException -> L4f
        L4f:
            throw r0
        L50:
            r6 = r0
            r1 = r6
        L52:
            if (r6 == 0) goto L5a
            r6.flush()     // Catch: java.io.IOException -> L5a
            r6.close()     // Catch: java.io.IOException -> L5a
        L5a:
            if (r1 == 0) goto L6d
        L5c:
            r1.close()     // Catch: java.io.IOException -> L6d
            goto L6d
        L60:
            r6 = r0
            r1 = r6
        L62:
            if (r6 == 0) goto L6a
            r6.flush()     // Catch: java.io.IOException -> L6a
            r6.close()     // Catch: java.io.IOException -> L6a
        L6a:
            if (r1 == 0) goto L6d
            goto L5c
        L6d:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mapsdk.internal.ks.c(java.io.File):byte[]");
    }

    public static List<String> d(File file) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (file != null && file.exists()) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                try {
                    ArrayList arrayList = new ArrayList();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            kt.a(bufferedReader);
                            return arrayList;
                        }
                        arrayList.add(line);
                    }
                } catch (FileNotFoundException | IOException unused) {
                    kt.a(bufferedReader);
                    return null;
                } catch (Throwable th6) {
                    th = th6;
                    bufferedReader2 = bufferedReader;
                    kt.a(bufferedReader2);
                    throw th;
                }
            } catch (FileNotFoundException | IOException unused2) {
                bufferedReader = null;
            } catch (Throwable th7) {
                th = th7;
            }
        }
        return null;
    }

    public static File e(File file) {
        if (file == null) {
            return null;
        }
        File parentFile = file.getParentFile();
        StringBuilder sb6 = new StringBuilder();
        ln lnVar = f31626f;
        StringBuilder sb7 = new StringBuilder();
        sb7.append(System.currentTimeMillis());
        sb6.append(lnVar.a(sb7.toString()));
        sb6.append(".tmp");
        return b(parentFile, sb6.toString());
    }

    public static long f(File file) {
        return a(file, (FileFilter) null);
    }

    private static File g(File file) {
        return a(file.getParentFile(), file.getName());
    }

    private static boolean h(File file) {
        if (file != null && file.exists() && file.isFile()) {
            return file.delete();
        }
        return false;
    }

    public static boolean a(String str) {
        return a(new File(str));
    }

    public static File[] e(File file, final String str) {
        return (file == null || !file.isDirectory()) ? new File[0] : file.listFiles(new FileFilter() { // from class: com.tencent.mapsdk.internal.ks.1
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                return Pattern.compile(str).matcher(file2.getName()).matches();
            }
        });
    }

    public static boolean a(File file) {
        if (file == null) {
            return false;
        }
        if (file.exists()) {
            return true;
        }
        File parentFile = file.getParentFile();
        if (parentFile == null) {
            return false;
        }
        if (!parentFile.exists() && !parentFile.mkdirs()) {
            return false;
        }
        try {
            return file.createNewFile();
        } catch (IOException unused) {
            return false;
        }
    }

    public static String a(File file, int i16) throws Throwable {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        if (file != null && file.exists() && i16 != -1) {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
                int i17 = 0;
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        if (i17 == i16) {
                            kt.a(bufferedReader);
                            return line;
                        }
                        i17++;
                    } catch (FileNotFoundException | IOException unused) {
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader2 = bufferedReader;
                        kt.a(bufferedReader2);
                        throw th;
                    }
                }
            } catch (FileNotFoundException | IOException unused2) {
                bufferedReader = null;
            } catch (Throwable th7) {
                th = th7;
            }
        }
        return null;
        kt.a(bufferedReader);
        return null;
    }

    public static int d(File file, String str) throws Throwable {
        if (file != null && file.exists()) {
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                int i16 = 0;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            kt.a(bufferedReader2);
                            break;
                        }
                        if (line.startsWith(str)) {
                            kt.a(bufferedReader2);
                            return i16;
                        }
                        i16++;
                    } catch (FileNotFoundException | IOException unused) {
                        bufferedReader = bufferedReader2;
                        kt.a(bufferedReader);
                        return -1;
                    } catch (Throwable th6) {
                        th = th6;
                        bufferedReader = bufferedReader2;
                        kt.a(bufferedReader);
                        throw th;
                    }
                }
            } catch (FileNotFoundException | IOException unused2) {
            } catch (Throwable th7) {
                th = th7;
            }
        }
        return -1;
    }

    public static boolean b(File file) {
        if (file == null || !file.exists()) {
            return false;
        }
        Stack stack = new Stack();
        stack.push(file);
        boolean zDelete = false;
        while (!stack.isEmpty()) {
            File file2 = (File) stack.peek();
            if (file2.isFile()) {
                zDelete = file2.delete();
                stack.pop();
            } else if (file2.isDirectory()) {
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles == null || fileArrListFiles.length == 0) {
                    zDelete = file2.delete();
                    stack.pop();
                } else {
                    for (File file3 : fileArrListFiles) {
                        stack.push(file3);
                    }
                }
            }
        }
        return zDelete;
    }

    public static boolean a(File file, byte[] bArr) throws Throwable {
        if (file == null || bArr == null || !a(file)) {
            return false;
        }
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                fileOutputStream2.write(bArr);
                try {
                    fileOutputStream2.close();
                } catch (IOException unused) {
                }
                return true;
            } catch (FileNotFoundException unused2) {
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream == null) {
                    return false;
                }
                try {
                    fileOutputStream.close();
                    return false;
                } catch (IOException unused3) {
                    return false;
                }
            } catch (IOException unused4) {
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream == null) {
                    return false;
                }
                fileOutputStream.close();
                return false;
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = fileOutputStream2;
                if (fileOutputStream != null) {
                    try {
                        fileOutputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused6) {
        } catch (IOException unused7) {
        } catch (Throwable th7) {
            th = th7;
        }
    }

    public static void c(File file, String str) throws Throwable {
        RandomAccessFile randomAccessFile;
        if (file == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!file.exists()) {
            a(file);
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (FileNotFoundException unused) {
        } catch (IOException unused2) {
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            randomAccessFile.seek(randomAccessFile.length());
            randomAccessFile.write((str + APLogFileUtil.SEPARATOR_LINE).getBytes());
            kt.a(randomAccessFile);
        } catch (FileNotFoundException unused3) {
            randomAccessFile2 = randomAccessFile;
            kt.a(randomAccessFile2);
        } catch (IOException unused4) {
            randomAccessFile2 = randomAccessFile;
            kt.a(randomAccessFile2);
        } catch (Throwable th7) {
            th = th7;
            randomAccessFile2 = randomAccessFile;
            kt.a(randomAccessFile2);
            throw th;
        }
    }

    public static void a(File file, int i16, String str) throws Throwable {
        File fileE;
        RandomAccessFile randomAccessFile;
        if (file == null || !file.exists() || i16 == -1) {
            return;
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, "rw");
            try {
                fileE = e(file);
                try {
                    randomAccessFile = new RandomAccessFile(fileE, "rw");
                    int i17 = 0;
                    long filePointer = 0;
                    while (true) {
                        try {
                            try {
                                String line = randomAccessFile3.readLine();
                                if (line == null) {
                                    break;
                                }
                                if (i17 == i16) {
                                    filePointer = randomAccessFile3.getFilePointer() - APLogFileUtil.SEPARATOR_LINE.getBytes().length;
                                } else if (i17 > i16) {
                                    randomAccessFile.write(line.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                                }
                                i17++;
                            } catch (Throwable th6) {
                                th = th6;
                                randomAccessFile2 = randomAccessFile3;
                                kt.a(randomAccessFile2);
                                kt.a(randomAccessFile);
                                b(fileE);
                                throw th;
                            }
                        } catch (FileNotFoundException | IOException unused) {
                            randomAccessFile2 = randomAccessFile3;
                            kt.a(randomAccessFile2);
                            kt.a(randomAccessFile);
                            b(fileE);
                        }
                    }
                    randomAccessFile3.seek(filePointer);
                    randomAccessFile3.write((str + APLogFileUtil.SEPARATOR_LINE).getBytes());
                    randomAccessFile.seek(0L);
                    while (true) {
                        String line2 = randomAccessFile.readLine();
                        if (line2 == null) {
                            break;
                        } else {
                            randomAccessFile3.write(line2.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                        }
                    }
                    kt.a(randomAccessFile3);
                } catch (FileNotFoundException unused2) {
                    randomAccessFile = null;
                } catch (IOException unused3) {
                    randomAccessFile = null;
                } catch (Throwable th7) {
                    th = th7;
                    randomAccessFile = null;
                }
            } catch (FileNotFoundException unused4) {
                fileE = null;
                randomAccessFile = null;
            } catch (IOException unused5) {
                fileE = null;
                randomAccessFile = null;
            } catch (Throwable th8) {
                th = th8;
                fileE = null;
                randomAccessFile = null;
            }
        } catch (FileNotFoundException | IOException unused6) {
            fileE = null;
            randomAccessFile = null;
        } catch (Throwable th9) {
            th = th9;
            fileE = null;
            randomAccessFile = null;
        }
        kt.a(randomAccessFile);
        b(fileE);
    }

    public static void b(File file, byte[] bArr) throws Throwable {
        RandomAccessFile randomAccessFile;
        if (file == null || bArr == null || bArr.length == 0) {
            return;
        }
        if (!file.exists()) {
            a(file);
        }
        RandomAccessFile randomAccessFile2 = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
        } catch (FileNotFoundException unused) {
        } catch (IOException unused2) {
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            randomAccessFile.seek(randomAccessFile.length());
            randomAccessFile.write(bArr);
            kt.a(randomAccessFile);
        } catch (FileNotFoundException unused3) {
            randomAccessFile2 = randomAccessFile;
            kt.a(randomAccessFile2);
        } catch (IOException unused4) {
            randomAccessFile2 = randomAccessFile;
            kt.a(randomAccessFile2);
        } catch (Throwable th7) {
            th = th7;
            randomAccessFile2 = randomAccessFile;
            kt.a(randomAccessFile2);
            throw th;
        }
    }

    public static void b(File file, int i16) throws Throwable {
        File fileE;
        RandomAccessFile randomAccessFile;
        if (!file.exists() || i16 == -1) {
            return;
        }
        boolean z16 = false;
        RandomAccessFile randomAccessFile2 = null;
        try {
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, "rw");
            try {
                fileE = e(file);
                try {
                    randomAccessFile = new RandomAccessFile(fileE, "rw");
                    int i17 = 0;
                    while (true) {
                        try {
                            String line = randomAccessFile3.readLine();
                            if (line == null) {
                                break;
                            }
                            if (i17 != i16) {
                                randomAccessFile.write(line.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                                randomAccessFile.write(APLogFileUtil.SEPARATOR_LINE.getBytes());
                            } else {
                                z16 = true;
                            }
                            i17++;
                        } catch (FileNotFoundException unused) {
                            randomAccessFile2 = randomAccessFile3;
                            kt.a(randomAccessFile2);
                            kt.a(randomAccessFile);
                            if (!z16) {
                                b(fileE);
                                return;
                            }
                            b(file);
                            a(fileE, file);
                        } catch (IOException unused2) {
                            randomAccessFile2 = randomAccessFile3;
                            kt.a(randomAccessFile2);
                            kt.a(randomAccessFile);
                            if (!z16) {
                                b(fileE);
                                return;
                            }
                            b(file);
                            a(fileE, file);
                        } catch (Throwable th6) {
                            th = th6;
                            randomAccessFile2 = randomAccessFile3;
                            kt.a(randomAccessFile2);
                            kt.a(randomAccessFile);
                            if (z16) {
                                b(file);
                                a(fileE, file);
                            } else {
                                b(fileE);
                            }
                            throw th;
                        }
                    }
                    kt.a(randomAccessFile3);
                    kt.a(randomAccessFile);
                    if (!z16) {
                        b(fileE);
                        return;
                    }
                } catch (FileNotFoundException unused3) {
                    randomAccessFile = null;
                } catch (IOException unused4) {
                    randomAccessFile = null;
                } catch (Throwable th7) {
                    th = th7;
                    randomAccessFile = null;
                }
            } catch (FileNotFoundException unused5) {
                fileE = null;
                randomAccessFile = null;
            } catch (IOException unused6) {
                fileE = null;
                randomAccessFile = null;
            } catch (Throwable th8) {
                th = th8;
                fileE = null;
                randomAccessFile = null;
            }
        } catch (FileNotFoundException unused7) {
            fileE = null;
            randomAccessFile = null;
        } catch (IOException unused8) {
            fileE = null;
            randomAccessFile = null;
        } catch (Throwable th9) {
            th = th9;
            fileE = null;
            randomAccessFile = null;
        }
        b(file);
        a(fileE, file);
    }

    public static boolean a(File file, File file2) {
        if (file == null || !file.exists()) {
            return false;
        }
        b(file2);
        return file.renameTo(file2);
    }

    private static boolean a(String str, String str2) {
        File file = new File(str);
        File file2 = new File(str2);
        if (file2.exists()) {
            f(file2);
        }
        return file.renameTo(new File(str2));
    }

    public static long a(File file, FileFilter fileFilter) {
        File[] fileArrListFiles;
        long jA = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (file.isDirectory() && (fileArrListFiles = file.listFiles(fileFilter)) != null) {
            for (File file2 : fileArrListFiles) {
                jA += a(file2, fileFilter);
            }
        }
        if (fileFilter != null && !fileFilter.accept(file)) {
            return jA;
        }
        long length = file.length();
        File file3 = new File(file.getAbsolutePath() + System.currentTimeMillis());
        file.renameTo(file3);
        file3.delete();
        return length;
    }

    public static String a(Context context) {
        if (context == null) {
            return "";
        }
        try {
            String packageName = context.getPackageName();
            if (packageName != null && packageName.length() != 0) {
                return packageName.length() > 255 ? packageName.substring(0, 254) : packageName;
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static void b(File file, int i16, String str) throws Throwable {
        File fileE;
        RandomAccessFile randomAccessFile;
        if (file == null || !file.exists() || i16 == -1 || TextUtils.isEmpty(str)) {
            return;
        }
        boolean z16 = false;
        RandomAccessFile randomAccessFile2 = null;
        try {
            RandomAccessFile randomAccessFile3 = new RandomAccessFile(file, "rw");
            try {
                fileE = e(file);
                try {
                    randomAccessFile = new RandomAccessFile(fileE, "rw");
                    int i17 = 0;
                    while (true) {
                        try {
                            String line = randomAccessFile3.readLine();
                            if (line == null) {
                                break;
                            }
                            if (i17 != i16) {
                                randomAccessFile.write(line.getBytes(KindaConfigCacheStg.SAVE_CHARSET));
                                randomAccessFile.write(APLogFileUtil.SEPARATOR_LINE.getBytes());
                            } else {
                                randomAccessFile.write((str + APLogFileUtil.SEPARATOR_LINE).getBytes());
                                z16 = true;
                            }
                            i17++;
                        } catch (FileNotFoundException unused) {
                            randomAccessFile2 = randomAccessFile3;
                            kt.a(randomAccessFile2);
                            kt.a(randomAccessFile);
                            if (!z16) {
                                b(fileE);
                                return;
                            }
                            b(file);
                            a(fileE, file);
                        } catch (IOException unused2) {
                            randomAccessFile2 = randomAccessFile3;
                            kt.a(randomAccessFile2);
                            kt.a(randomAccessFile);
                            if (!z16) {
                                b(fileE);
                                return;
                            }
                            b(file);
                            a(fileE, file);
                        } catch (Throwable th6) {
                            th = th6;
                            randomAccessFile2 = randomAccessFile3;
                            kt.a(randomAccessFile2);
                            kt.a(randomAccessFile);
                            if (z16) {
                                b(file);
                                a(fileE, file);
                            } else {
                                b(fileE);
                            }
                            throw th;
                        }
                    }
                    kt.a(randomAccessFile3);
                    kt.a(randomAccessFile);
                    if (!z16) {
                        b(fileE);
                        return;
                    }
                } catch (FileNotFoundException unused3) {
                    randomAccessFile = null;
                } catch (IOException unused4) {
                    randomAccessFile = null;
                } catch (Throwable th7) {
                    th = th7;
                    randomAccessFile = null;
                }
            } catch (FileNotFoundException unused5) {
                fileE = null;
                randomAccessFile = null;
            } catch (IOException unused6) {
                fileE = null;
                randomAccessFile = null;
            } catch (Throwable th8) {
                th = th8;
                fileE = null;
                randomAccessFile = null;
            }
        } catch (FileNotFoundException unused7) {
            fileE = null;
            randomAccessFile = null;
        } catch (IOException unused8) {
            fileE = null;
            randomAccessFile = null;
        } catch (Throwable th9) {
            th = th9;
            fileE = null;
            randomAccessFile = null;
        }
        b(file);
        a(fileE, file);
    }

    public static String b(String str) {
        if (str == null) {
            return "";
        }
        String strTrim = str.trim();
        if (strTrim.contains("../")) {
            strTrim = strTrim.replaceAll("\\.\\./", "");
        }
        while (strTrim.startsWith(File.separator)) {
            strTrim = strTrim.substring(1);
        }
        while (strTrim.endsWith(File.separator)) {
            strTrim = strTrim.substring(0, strTrim.length() - 1);
        }
        return strTrim;
    }

    public static void b(File file, File file2) throws Throwable {
        if (!file2.exists()) {
            a(file2.getParentFile(), file2.getName());
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                for (File file3 : fileArrListFiles) {
                    b(file3, new File(file2, file.getName()));
                }
                return;
            }
            return;
        }
        File file4 = new File(file2, file.getName());
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                Files.copy(file.toPath(), file4.toPath(), new CopyOption[0]);
            } catch (IOException unused) {
            }
        } else {
            a(file4, c(file));
        }
    }

    private static File[] b(File file, FileFilter fileFilter) {
        File[] fileArr = new File[0];
        return (file != null && file.isDirectory()) ? file.listFiles(fileFilter) : fileArr;
    }
}
