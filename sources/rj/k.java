package rj;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public abstract class k {
    public static String a(r6 r6Var) {
        return b(r6Var, 102400);
    }

    public static String b(r6 r6Var, int i16) throws Throwable {
        InputStream inputStreamD;
        long jZ;
        InputStream inputStream = null;
        if (r6Var != null && i16 > 0 && r6Var.m()) {
            try {
                inputStreamD = w6.D(r6Var);
                jZ = i16;
            } catch (Exception unused) {
                inputStreamD = null;
            } catch (Throwable th6) {
                th = th6;
            }
            try {
                if (jZ > r6Var.z()) {
                    jZ = r6Var.z();
                }
                String strC = c(inputStreamD, (int) jZ);
                inputStreamD.close();
                try {
                    inputStreamD.close();
                } catch (IOException unused2) {
                }
                return strC;
            } catch (Exception unused3) {
                if (inputStreamD != null) {
                    try {
                        inputStreamD.close();
                    } catch (IOException unused4) {
                    }
                }
                return null;
            } catch (Throwable th7) {
                th = th7;
                inputStream = inputStreamD;
                if (inputStream != null) {
                    try {
                        inputStream.close();
                    } catch (IOException unused5) {
                    }
                }
                throw th;
            }
        }
        return null;
    }

    public static final String c(InputStream inputStream, int i16) throws NoSuchAlgorithmException, IOException {
        int i17;
        if (inputStream != null && i16 > 0) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                StringBuilder sb6 = new StringBuilder(32);
                byte[] bArr = new byte[i16];
                while (true) {
                    int i18 = inputStream.read(bArr);
                    if (i18 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i18);
                }
                for (byte b16 : messageDigest.digest()) {
                    sb6.append(Integer.toString((b16 & 255) + 256, 16).substring(1));
                }
                return sb6.toString();
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public static final String d(InputStream inputStream, int i16, int i17, int i18) throws NoSuchAlgorithmException, IOException {
        if (inputStream == null || i16 <= 0 || i17 < 0 || i18 <= 0) {
            return null;
        }
        long j16 = i17;
        try {
            if (inputStream.skip(j16) < j16) {
                return null;
            }
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            StringBuilder sb6 = new StringBuilder(32);
            byte[] bArr = new byte[i16];
            int i19 = 0;
            while (true) {
                int i26 = inputStream.read(bArr);
                if (i26 == -1 || i19 >= i18) {
                    break;
                }
                int i27 = i19 + i26;
                if (i27 <= i18) {
                    messageDigest.update(bArr, 0, i26);
                    i19 = i27;
                } else {
                    messageDigest.update(bArr, 0, i18 - i19);
                    i19 = i18;
                }
            }
            for (byte b16 : messageDigest.digest()) {
                sb6.append(Integer.toString((b16 & 255) + 256, 16).substring(1));
            }
            return sb6.toString();
        } catch (Exception unused) {
            return null;
        }
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        r6 r6Var = new r6(z7.a(str));
        if (r6Var.m()) {
            return b(r6Var, 102400);
        }
        return null;
    }

    public static String f(String str, int i16, int i17) throws Throwable {
        InputStream inputStreamD;
        InputStream inputStream = null;
        if (str == null) {
            return null;
        }
        r6 r6Var = new r6(z7.a(str));
        if (!r6Var.m() || !r6Var.m() || i16 < 0 || i17 <= 0) {
            return null;
        }
        try {
            inputStreamD = w6.D(r6Var);
        } catch (Exception unused) {
            inputStreamD = null;
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            String strD = d(inputStreamD, 102400, i16, i17);
            inputStreamD.close();
            try {
                inputStreamD.close();
            } catch (IOException unused2) {
            }
            return strD;
        } catch (Exception unused3) {
            if (inputStreamD == null) {
                return null;
            }
            try {
                inputStreamD.close();
                return null;
            } catch (IOException unused4) {
                return null;
            }
        } catch (Throwable th7) {
            th = th7;
            inputStream = inputStreamD;
            if (inputStream != null) {
                try {
                    inputStream.close();
                } catch (IOException unused5) {
                }
            }
            throw th;
        }
    }

    public static final String g(byte[] bArr) throws NoSuchAlgorithmException {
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
        } catch (Exception unused) {
            return null;
        }
    }

    public static final byte[] h(byte[] bArr) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bArr);
            return messageDigest.digest();
        } catch (Exception unused) {
            return null;
        }
    }
}
