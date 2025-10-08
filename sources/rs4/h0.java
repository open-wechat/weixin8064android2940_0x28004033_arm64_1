package rs4;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

/* loaded from: classes8.dex */
public abstract class h0 {
    public static String a(String str) throws Throwable {
        FileInputStream fileInputStream;
        long length;
        FileInputStream fileInputStream2 = null;
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.exists()) {
            return null;
        }
        try {
            fileInputStream = new FileInputStream(file);
            length = 102400;
        } catch (Exception unused) {
            fileInputStream = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            if (length > file.length()) {
                length = file.length();
            }
            String strC = rj.k.c(fileInputStream, (int) length);
            fileInputStream.close();
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            return strC;
        } catch (Exception unused3) {
            if (fileInputStream == null) {
                return null;
            }
            try {
                fileInputStream.close();
                return null;
            } catch (IOException unused4) {
                return null;
            }
        } catch (Throwable th7) {
            fileInputStream2 = fileInputStream;
            th = th7;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    public static final boolean b(String str, String str2, String str3) {
        if (str != null && str2 != null && str3 != null) {
            File file = new File(str.concat(str2));
            File file2 = new File(str.concat(str3));
            if (file.exists()) {
                return file.renameTo(file2);
            }
        }
        return false;
    }
}
