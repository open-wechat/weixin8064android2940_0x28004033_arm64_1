package com.tenpay.android.wechat;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import com.tenpay.ndk.Encrypt;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public class TenpayUtil {
    public static final int getResourceDeclareStyleableIndex(Context context, String str) {
        try {
            Field[] fields = Class.forName(context.getPackageName() + ".R$styleable").getFields();
            int length = fields.length;
            for (int i16 = 0; i16 < length; i16++) {
                Field field = fields[i16];
                if (field.getName().equals(str)) {
                    return field.getInt(null);
                }
            }
        } catch (Throwable unused) {
        }
        return 0;
    }

    public static final int[] getResourceDeclareStyleableIntArray(Context context, String str) {
        try {
            for (Field field : Class.forName(context.getPackageName() + ".R$styleable").getFields()) {
                if (field.getName().equals(str)) {
                    return (int[]) field.get(null);
                }
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static boolean invalidateID(String str) {
        if (str == null || str.length() != 18) {
            return false;
        }
        int[] iArr = {7, 9, 10, 5, 8, 4, 2, 1, 6, 3, 7, 9, 10, 5, 8, 4, 2};
        char[] cArr = {'1', '0', 'X', '9', '8', '7', '6', '5', '4', '3', '2'};
        int i16 = 0;
        int iD1 = 0;
        while (i16 < str.length() - 1) {
            try {
                int i17 = i16 + 1;
                iD1 += x8.D1(str.substring(i16, i17), 0) * iArr[i16];
                i16 = i17;
            } catch (NumberFormatException unused) {
                return false;
            }
        }
        int i18 = iD1 % 11;
        char cCharAt = str.charAt(17);
        if (i18 == 2) {
            if (cCharAt != 'X' && cCharAt != 'x') {
                return false;
            }
        } else if (cCharAt != cArr[i18]) {
            return false;
        }
        return true;
    }

    public static String md5HexDigest(String str) throws NoSuchAlgorithmException {
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[32];
            int i16 = 0;
            for (int i17 = 0; i17 < 16; i17++) {
                byte b16 = bArrDigest[i17];
                int i18 = i16 + 1;
                cArr2[i16] = cArr[(b16 >>> 4) & 15];
                i16 = i18 + 1;
                cArr2[i18] = cArr[b16 & 15];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String signWith3Des(String str) throws NoSuchAlgorithmException {
        if (str == null) {
            return null;
        }
        return new Encrypt().desedeEncode(md5HexDigest(str));
    }

    public static byte[] sm4DecryptCBC(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return null;
        }
        return new Encrypt().sm4DecryptCBC(bArr, bArr2, bArr3);
    }

    public static byte[] sm4EncryptCBC(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            return null;
        }
        return new Encrypt().sm4EncryptCBC(bArr, bArr2, bArr3);
    }
}
