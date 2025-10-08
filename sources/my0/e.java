package my0;

import com.tencent.stubs.logger.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;

/* loaded from: classes6.dex */
public abstract class e {
    public static String a(File file) throws Throwable {
        FileInputStream fileInputStream;
        MessageDigest messageDigest;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FileInputStream fileInputStream2 = null;
        try {
            messageDigest = MessageDigest.getInstance("MD5");
            fileInputStream = new FileInputStream(file);
        } catch (Exception unused) {
            fileInputStream = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            byte[] bArr = new byte[8192];
            while (true) {
                int i16 = fileInputStream.read(bArr);
                if (i16 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i16);
            }
            String str = new String(c.a(messageDigest.digest()));
            Log.i("HdiffApk-MD5Utils", "getMD5, costtime = " + (System.currentTimeMillis() - jCurrentTimeMillis) + "\uff0cfile.size = " + file.length());
            try {
                fileInputStream.close();
            } catch (IOException unused2) {
            }
            return str;
        } catch (Exception unused3) {
            if (fileInputStream != null) {
                try {
                    fileInputStream.close();
                } catch (IOException unused4) {
                }
            }
            return null;
        } catch (Throwable th7) {
            th = th7;
            fileInputStream2 = fileInputStream;
            if (fileInputStream2 != null) {
                try {
                    fileInputStream2.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }
}
