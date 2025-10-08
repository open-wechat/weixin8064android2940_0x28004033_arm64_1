package com.tencent.mapsdk.internal;

import com.tencent.map.tools.Util;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes11.dex */
public final class lh {
    private static String a(String str) {
        return Util.getMD5String(str);
    }

    private static String a(byte[] bArr) {
        return Util.getMD5String(bArr);
    }

    public static String a(File file) throws NoSuchAlgorithmException, IOException {
        int i16;
        FileInputStream fileInputStream = new FileInputStream(file);
        byte[] bArr = new byte[1024];
        char[] cArr = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            while (true) {
                int i17 = fileInputStream.read(bArr, 0, 1024);
                if (i17 == -1) {
                    break;
                }
                messageDigest.update(bArr, 0, i17);
            }
            fileInputStream.close();
            byte[] bArrDigest = messageDigest.digest();
            char[] cArr2 = new char[32];
            int i18 = 0;
            for (i16 = 0; i16 < 16; i16++) {
                byte b16 = bArrDigest[i16];
                int i19 = i18 + 1;
                cArr2[i18] = cArr[(b16 >>> 4) & 15];
                i18 = i19 + 1;
                cArr2[i19] = cArr[b16 & 15];
            }
            return new String(cArr2);
        } catch (Exception unused) {
            return null;
        }
    }
}
