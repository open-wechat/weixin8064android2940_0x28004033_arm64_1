package gg5;

import android.content.res.AssetFileDescriptor;
import com.tencent.wcdb.core.Database;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.text.StringCharacterIterator;

/* loaded from: classes6.dex */
public abstract class v {
    public static boolean a(String str, String str2, boolean z16) {
        File file = new File(str2);
        if (!file.isDirectory() || !file.exists()) {
            file.mkdirs();
        }
        File[] fileArrListFiles = new File(str).listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        for (int i16 = 0; i16 < fileArrListFiles.length; i16++) {
            if (fileArrListFiles[i16].isFile()) {
                if (!b(fileArrListFiles[i16], new File(new File(str2).getAbsolutePath() + File.separator + fileArrListFiles[i16].getName()))) {
                    return false;
                }
            }
            if (fileArrListFiles[i16].isDirectory() && z16) {
                if (!a(str + "/" + fileArrListFiles[i16].getName(), str2 + "/" + fileArrListFiles[i16].getName(), z16)) {
                    return false;
                }
            }
        }
        return true;
    }

    public static boolean b(File file, File file2) {
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            fileOutputStream = null;
        }
        try {
            boolean zC = c(fileInputStream, fileOutputStream);
            l(fileInputStream);
            l(fileOutputStream);
            return zC;
        } catch (Throwable th8) {
            th = th8;
            fileInputStream2 = fileInputStream;
            try {
                w3.d("FileUtils", "copyFile error", th);
                l(fileInputStream2);
                l(fileOutputStream);
                return false;
            } catch (Throwable th9) {
                l(fileInputStream2);
                l(fileOutputStream);
                throw th9;
            }
        }
    }

    public static boolean c(InputStream inputStream, OutputStream outputStream) {
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i16 = inputStream.read(bArr);
                    if (i16 <= 0) {
                        outputStream.flush();
                        l(inputStream);
                        l(outputStream);
                        return true;
                    }
                    outputStream.write(bArr, 0, i16);
                }
            } catch (IOException e16) {
                w3.d("FileUtils", "copyFile error", e16);
                l(inputStream);
                l(outputStream);
                return false;
            }
        } catch (Throwable th6) {
            l(inputStream);
            l(outputStream);
            throw th6;
        }
    }

    public static boolean d(String str, String str2) {
        return b(new File(str), new File(str2));
    }

    public static boolean e(AssetFileDescriptor assetFileDescriptor, File file) {
        FileOutputStream fileOutputStream;
        if (assetFileDescriptor == null || file == null) {
            w3.c("FileUtils", "copyFileDescriptorToFile, invalid params");
            return false;
        }
        if (file.exists() && file.isFile()) {
            file.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            c(assetFileDescriptor.createInputStream(), fileOutputStream);
            l(fileOutputStream);
            return true;
        } catch (Throwable th7) {
            th = th7;
            fileOutputStream2 = fileOutputStream;
            try {
                w3.d("FileUtils", "copyFileDescriptorToFile, error", th);
                return false;
            } finally {
                l(fileOutputStream2);
            }
        }
    }

    public static boolean f(InputStream inputStream, File file) {
        FileOutputStream fileOutputStream;
        if (inputStream == null || file == null) {
            w3.c("FileUtils", "copyStreamToFile, invalid params");
            return false;
        }
        if (file.exists() && file.isFile()) {
            file.delete();
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            fileOutputStream = new FileOutputStream(file);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            c(inputStream, fileOutputStream);
            l(fileOutputStream);
            return true;
        } catch (Throwable th7) {
            th = th7;
            fileOutputStream2 = fileOutputStream;
            try {
                w3.d("FileUtils", "copyStreamToFile, error", th);
                return false;
            } finally {
                l(fileOutputStream2);
            }
        }
    }

    public static void g(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            file.delete();
            return;
        }
        if (file.isDirectory()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                for (File file2 : fileArrListFiles) {
                    if (file2 != null && file2.exists()) {
                        if (file2.isFile()) {
                            file2.delete();
                        } else {
                            g(file2);
                        }
                    }
                }
            }
            file.delete();
        }
    }

    public static boolean h(String str) {
        try {
            g(new File(str));
            return true;
        } catch (Throwable th6) {
            w3.f("FileUtils", String.format("deleteAll failed, path:%s, error:%s", str, th6));
            return false;
        }
    }

    public static boolean i(String str) {
        File file = new File(str);
        if (file.exists() && file.isFile()) {
            return file.delete();
        }
        return false;
    }

    public static long j(File file, boolean z16) {
        if (!file.isFile()) {
            File[] fileArrListFiles = file.listFiles();
            long j16 = 0;
            if (fileArrListFiles != null) {
                for (File file2 : fileArrListFiles) {
                    j16 += j(file2, z16);
                }
            }
            return j16;
        }
        long length = file.length();
        if (z16 && length > 1048576) {
            w3.f("FileUtils", "getFileSize, size:" + k(length) + ", file:" + file.getName() + ", path:" + file.getAbsolutePath());
        }
        return length;
    }

    public static String k(long j16) {
        long jAbs = j16 == Long.MIN_VALUE ? Database.DictDefaultMatchValue : Math.abs(j16);
        if (jAbs < 1024) {
            return j16 + " B";
        }
        StringCharacterIterator stringCharacterIterator = new StringCharacterIterator("KMGTPE");
        long j17 = jAbs;
        for (int i16 = 40; i16 >= 0 && jAbs > (1152865209611504844 >> i16); i16 -= 10) {
            j17 >>= 10;
            stringCharacterIterator.next();
        }
        return String.format("%.1f %ciB", Double.valueOf((j17 * Long.signum(j16)) / 1024.0d), Character.valueOf(stringCharacterIterator.current()));
    }

    public static void l(Closeable closeable) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th6) {
            w3.d("FileUtils", "closeable close failed, error", th6);
        }
    }
}
