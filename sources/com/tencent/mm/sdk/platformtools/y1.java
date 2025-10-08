package com.tencent.mm.sdk.platformtools;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes8.dex */
public abstract class y1 {
    /* JADX WARN: Removed duplicated region for block: B:84:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String a(java.lang.String r4) {
        /*
            java.lang.String r0 = ""
            if (r4 == 0) goto L52
            boolean r1 = r4.equals(r0)
            if (r1 == 0) goto Lb
            goto L52
        Lb:
            r1 = 0
            r2 = 2
            byte[] r4 = com.tencent.mm.vfs.w6.O(r4, r1, r2)
            if (r4 == 0) goto L52
            int r3 = r4.length
            if (r3 >= r2) goto L17
            goto L52
        L17:
            r0 = r4[r1]
            if (r0 >= 0) goto L1d
            int r0 = r0 + 256
        L1d:
            r1 = 1
            r4 = r4[r1]
            if (r4 >= 0) goto L24
            int r4 = r4 + 256
        L24:
            r1 = 66
            if (r0 != r1) goto L30
            r1 = 77
            if (r4 != r1) goto L30
            java.lang.String r4 = ".bmp"
        L2e:
            r0 = r4
            goto L52
        L30:
            r1 = 255(0xff, float:3.57E-43)
            if (r0 != r1) goto L39
            r1 = 216(0xd8, float:3.03E-43)
            if (r4 != r1) goto L39
            goto L4f
        L39:
            r1 = 137(0x89, float:1.92E-43)
            if (r0 != r1) goto L44
            r1 = 80
            if (r4 != r1) goto L44
            java.lang.String r4 = ".png"
            goto L2e
        L44:
            r1 = 71
            if (r0 != r1) goto L4f
            r0 = 73
            if (r4 != r0) goto L4f
            java.lang.String r4 = ".gif"
            goto L2e
        L4f:
            java.lang.String r4 = ".jpg"
            goto L2e
        L52:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.sdk.platformtools.y1.a(java.lang.String):java.lang.String");
    }

    public static boolean b(Context context, int i16) throws Resources.NotFoundException, IOException {
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i16);
            String str = "";
            for (int i17 = 0; i17 < 6; i17++) {
                try {
                    str = str + ((char) inputStreamOpenRawResource.read());
                } catch (IOException unused) {
                    return false;
                }
            }
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException unused2) {
                }
            }
            return str.startsWith("GIF");
        } catch (Exception unused3) {
            return false;
        }
    }

    public static boolean c(String str) throws IOException {
        InputStream inputStreamF = null;
        try {
            inputStreamF = com.tencent.mm.vfs.w6.F(str);
            byte[] bArr = new byte[6];
            String str2 = "";
            inputStreamF.read(bArr);
            for (int i16 = 0; i16 < 6; i16++) {
                str2 = str2 + ((char) bArr[i16]);
            }
            if (!str2.startsWith("GIF")) {
                try {
                    inputStreamF.close();
                } catch (IOException unused) {
                }
                return false;
            }
            try {
                inputStreamF.close();
                return true;
            } catch (IOException unused2) {
                return true;
            }
        } catch (Exception unused3) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused4) {
                }
            }
            return false;
        } catch (Throwable th6) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused5) {
                }
            }
            throw th6;
        }
    }

    public static boolean d(byte[] bArr) throws IOException {
        if (bArr == null) {
            return false;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        String str = "";
        for (int i16 = 0; i16 < 6; i16++) {
            try {
                str = str + ((char) byteArrayInputStream.read());
            } catch (IOException unused) {
                return false;
            }
        }
        try {
            byteArrayInputStream.close();
        } catch (IOException unused2) {
        }
        return str.startsWith("GIF");
    }

    public static boolean e(byte[] bArr) {
        if (bArr != null && bArr.length >= 4) {
            byte b16 = bArr[1];
            if (b16 == 80 && bArr[2] == 78 && bArr[3] == 71) {
                return true;
            }
            byte b17 = bArr[0];
            if (b17 == 71 && b16 == 73 && bArr[2] == 70) {
                return true;
            }
            if (bArr[6] == 74 && bArr[7] == 70 && bArr[8] == 73 && bArr[9] == 70) {
                return true;
            }
            if (b17 == 119 && b16 == 120 && bArr[2] == 103 && bArr[3] == 102) {
                return true;
            }
        }
        return false;
    }

    public static boolean f(String str) {
        Throwable th6;
        InputStream inputStreamF;
        boolean z16 = false;
        if (str == null || str.length() < 3 || !com.tencent.mm.vfs.w6.k(str)) {
            m2.e("MicroMsg.ImgUtil", "isImgFile, invalid argument", null);
            return false;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            inputStreamF = com.tencent.mm.vfs.w6.F(str);
        } catch (Throwable th7) {
            th6 = th7;
            inputStreamF = null;
        }
        try {
            com.tencent.mm.graphics.e.g(inputStreamF, null, options);
            if (options.outWidth > 0) {
                if (options.outHeight > 0) {
                    z16 = true;
                }
            }
            return z16;
        } catch (Throwable th8) {
            th6 = th8;
            try {
                m2.n("MicroMsg.ImgUtil", th6, "unexpected exception.", new Object[0]);
                return false;
            } finally {
                x8.v1(inputStreamF);
            }
        }
    }

    public static boolean g(String str) {
        InputStream inputStreamF = null;
        try {
            inputStreamF = com.tencent.mm.vfs.w6.F(str);
            byte[] bArr = new byte[8];
            String str2 = "";
            inputStreamF.read(bArr);
            for (int i16 = 0; i16 < 8; i16++) {
                str2 = str2 + ((char) bArr[i16]);
            }
            if (!str2.startsWith("wxgf")) {
                try {
                    inputStreamF.close();
                } catch (IOException unused) {
                }
                return false;
            }
            try {
                inputStreamF.close();
                return true;
            } catch (IOException unused2) {
                return true;
            }
        } catch (Exception unused3) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused4) {
                }
            }
            return false;
        } catch (Throwable th6) {
            if (inputStreamF != null) {
                try {
                    inputStreamF.close();
                } catch (IOException unused5) {
                }
            }
            throw th6;
        }
    }

    public static boolean h(byte[] bArr) throws IOException {
        if (bArr == null) {
            return false;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        String str = "";
        for (int i16 = 0; i16 < 8; i16++) {
            try {
                str = str + ((char) byteArrayInputStream.read());
            } catch (IOException unused) {
                return false;
            }
        }
        try {
            byteArrayInputStream.close();
        } catch (IOException unused2) {
        }
        return str.startsWith("wxgf");
    }
}
