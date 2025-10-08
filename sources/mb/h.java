package mb;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;

/* loaded from: classes11.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f303733a = false;

    /* renamed from: b, reason: collision with root package name */
    public String f303734b = null;

    public static boolean a(String str, String str2) {
        return new File(String.valueOf(str2) + "/" + str).exists();
    }

    public static boolean b(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str.compareTo(str2) == 0) {
                return true;
            }
        }
        return false;
    }

    public static String c(String str, String str2) throws IOException {
        File file = new File(String.valueOf(str2) + "/" + str);
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                MappedByteBuffer map = fileInputStream.getChannel().map(FileChannel.MapMode.READ_ONLY, 0L, file.length());
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(map);
                String string = new BigInteger(1, messageDigest.digest()).toString(16);
                try {
                    fileInputStream.close();
                    return string;
                } catch (IOException unused) {
                    return string;
                }
            } catch (Exception unused2) {
                fileInputStream.close();
                return null;
            } catch (Throwable th6) {
                try {
                    fileInputStream.close();
                } catch (IOException unused3) {
                }
                throw th6;
            }
        } catch (IOException unused4) {
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5 */
    public static void d(String str, String str2, String str3) throws Throwable {
        FileChannel fileChannel;
        FileOutputStream fileOutputStream;
        FileChannel channel;
        FileChannel fileChannel2;
        FileInputStream fileInputStream;
        File file = new File(String.valueOf(str2) + "/" + str);
        File file2 = new File(String.valueOf(str3) + "/" + str);
        FileInputStream fileInputStream2 = null;
        channel = null;
        FileChannel channel2 = null;
        FileInputStream fileInputStream3 = null;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                fileOutputStream = new FileOutputStream(file2);
            } catch (IOException unused) {
                fileOutputStream = null;
                channel = null;
            } catch (Throwable th6) {
                th = th6;
                fileOutputStream = null;
                channel = 0;
            }
        } catch (IOException unused2) {
            fileChannel2 = null;
            fileOutputStream = null;
            channel = null;
        } catch (Throwable th7) {
            th = th7;
            fileChannel = null;
            fileOutputStream = null;
            channel = null;
        }
        try {
            channel = fileInputStream.getChannel();
            try {
                channel2 = fileOutputStream.getChannel();
                channel.transferTo(0L, channel.size(), channel2);
                try {
                    fileInputStream.close();
                    channel.close();
                    fileOutputStream.close();
                    channel2.close();
                } catch (IOException unused3) {
                }
            } catch (IOException unused4) {
                fileChannel2 = channel2;
                fileInputStream3 = fileInputStream;
                try {
                    fileInputStream3.close();
                    channel.close();
                    fileOutputStream.close();
                    fileChannel2.close();
                } catch (IOException unused5) {
                }
            } catch (Throwable th8) {
                th = th8;
                fileChannel = channel2;
                fileInputStream2 = fileInputStream;
                try {
                    fileInputStream2.close();
                    channel.close();
                    fileOutputStream.close();
                    fileChannel.close();
                } catch (IOException unused6) {
                }
                throw th;
            }
        } catch (IOException unused7) {
            channel = null;
            fileInputStream3 = fileInputStream;
            fileChannel2 = channel;
            fileInputStream3.close();
            channel.close();
            fileOutputStream.close();
            fileChannel2.close();
        } catch (Throwable th9) {
            th = th9;
            channel = null;
            fileInputStream2 = fileInputStream;
            fileChannel = channel;
            fileInputStream2.close();
            channel.close();
            fileOutputStream.close();
            fileChannel.close();
            throw th;
        }
    }
}
