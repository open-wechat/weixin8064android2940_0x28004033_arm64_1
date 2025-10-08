package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes6.dex */
public final class f0 extends com.tencent.mm.plugin.appbrand.jsapi.f {
    private static final int CTRL_INDEX = 278;
    private static final String NAME = "getFileInfo";

    public static String C(r6 r6Var, String str) {
        String strD = "";
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(str);
            try {
                InputStream inputStreamD = w6.D(r6Var);
                byte[] bArr = new byte[8192];
                while (true) {
                    try {
                        try {
                            int i16 = inputStreamD.read(bArr);
                            if (i16 <= 0) {
                                break;
                            }
                            messageDigest.update(bArr, 0, i16);
                        } catch (IOException unused) {
                            inputStreamD.close();
                        } catch (Throwable th6) {
                            try {
                                inputStreamD.close();
                            } catch (IOException e16) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetFileInfo", "Exception on closing MD5 input stream", e16);
                            }
                            throw th6;
                        }
                    } catch (IOException e17) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetFileInfo", "Exception on closing MD5 input stream", e17);
                    }
                }
                strD = D(messageDigest.digest());
                try {
                    inputStreamD.close();
                } catch (IOException e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetFileInfo", "Exception on closing MD5 input stream", e18);
                }
            } catch (FileNotFoundException e19) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetFileInfo", "Exception while getting FileInputStream", e19);
            }
        } catch (NoSuchAlgorithmException e26) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiGetFileInfo", "Exception while getting Digest", e26);
        }
        return strD;
    }

    public static final String D(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(bArr.length);
        for (byte b16 : bArr) {
            String hexString = Integer.toHexString(b16 & 255);
            if (hexString.length() < 2) {
                stringBuffer.append(0);
            }
            stringBuffer.append(hexString.toLowerCase());
        }
        return stringBuffer.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x0019 A[PHI: r0
  0x0019: PHI (r0v5 java.lang.String) = (r0v2 java.lang.String), (r0v3 java.lang.String) binds: [B:3:0x0017, B:6:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l r9, org.json.JSONObject r10, int r11) {
        /*
            r8 = this;
            java.lang.String r0 = "filePath"
            java.lang.String r1 = ""
            java.lang.String r5 = r10.optString(r0, r1)
            java.lang.String r0 = "digestAlgorithm"
            java.lang.String r1 = "md5"
            java.lang.String r10 = r10.optString(r0, r1)
            java.lang.String r0 = "sha256"
            boolean r2 = r0.equalsIgnoreCase(r10)
            if (r2 == 0) goto L1b
        L19:
            r7 = r0
            goto L26
        L1b:
            java.lang.String r0 = "sha1"
            boolean r10 = r0.equalsIgnoreCase(r10)
            if (r10 == 0) goto L25
            goto L19
        L25:
            r7 = r1
        L26:
            boolean r10 = com.tencent.mm.sdk.platformtools.x8.K0(r5)
            if (r10 == 0) goto L36
            java.lang.String r10 = "fail:invalid data"
            java.lang.String r10 = r8.o(r10)
            r9.a(r11, r10)
            return
        L36:
            java.util.concurrent.ThreadPoolExecutor r10 = com.tencent.mm.plugin.appbrand.jsapi.file.j.f76312h
            com.tencent.mm.plugin.appbrand.jsapi.file.e0 r0 = new com.tencent.mm.plugin.appbrand.jsapi.file.e0
            r2 = r0
            r3 = r8
            r4 = r9
            r6 = r11
            r2.<init>(r3, r4, r5, r6, r7)
            r10.execute(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.file.f0.A(com.tencent.mm.plugin.appbrand.jsapi.l, org.json.JSONObject, int):void");
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return true;
    }
}
