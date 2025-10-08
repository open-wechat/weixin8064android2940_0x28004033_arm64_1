package gg5;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* loaded from: classes6.dex */
public abstract class y {
    public static boolean a(String str, String str2) {
        String strC = c(str);
        return (strC == null || str2 == null || !str2.equalsIgnoreCase(strC)) ? false : true;
    }

    public static String b(File file, int i16) throws IOException {
        FileInputStream fileInputStream;
        int i17;
        String string;
        if (file != null && i16 > 0 && file.exists()) {
            try {
                fileInputStream = new FileInputStream(file);
                long length = i16;
                try {
                    if (length > file.length()) {
                        length = file.length();
                    }
                    int i18 = (int) length;
                    if (i18 <= 0) {
                        string = null;
                    } else {
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                            StringBuilder sb6 = new StringBuilder(32);
                            byte[] bArr = new byte[i18];
                            while (true) {
                                int i19 = fileInputStream.read(bArr);
                                if (i19 == -1) {
                                    break;
                                }
                                messageDigest.update(bArr, 0, i19);
                            }
                            for (byte b16 : messageDigest.digest()) {
                                sb6.append(Integer.toString((b16 & 255) + 256, 16).substring(1));
                            }
                            string = sb6.toString();
                        } catch (Throwable unused) {
                        }
                    }
                    fileInputStream.close();
                    try {
                        fileInputStream.close();
                    } catch (IOException unused2) {
                    }
                    return string;
                } catch (Throwable unused3) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused4) {
                        }
                    }
                    return null;
                }
            } catch (Throwable unused5) {
                fileInputStream = null;
            }
        }
        return null;
    }

    public static String c(String str) {
        if (str == null) {
            return null;
        }
        File file = new File(str);
        if (file.exists()) {
            return b(file, 102400);
        }
        return null;
    }

    public static final String d(byte[] bArr) {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[bArrDigest.length * 2];
            int i16 = 0;
            for (byte b16 : bArrDigest) {
                int i17 = i16 + 1;
                cArr2[i16] = cArr[(b16 >>> 4) & 15];
                i16 = i17 + 1;
                cArr2[i17] = cArr[b16 & 15];
            }
            return new String(cArr2);
        } catch (Throwable unused) {
            return null;
        }
    }
}
