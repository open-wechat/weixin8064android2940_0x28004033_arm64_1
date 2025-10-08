package com.tencent.mm.modelimage.loader.impr;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import xu0.m;

/* loaded from: classes6.dex */
public class f implements m {
    public static byte[] d(InputStream inputStream, long j16, boolean z16) throws IOException {
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i16 = inputStream.read(bArr);
            if (i16 == -1) {
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                if (!z16) {
                    inputStream.close();
                }
                return byteArray;
            }
            byteArrayOutputStream.write(bArr, 0, i16);
            if (j16 > 0 && byteArrayOutputStream.size() > j16) {
                throw new IOException(String.format("read stream over maxFileSize:%s currentSize:%s", Long.valueOf(j16), Integer.valueOf(byteArrayOutputStream.size())));
            }
        }
    }

    public boolean a(String str, byte[] bArr) {
        if (x8.K0(str)) {
            m2.s("MicroMsg.DefaultImageMD5CheckListener", "hy: target md5 is null or nill. check failed", null);
            return false;
        }
        String strB = z2.b(bArr);
        if (x8.K0(strB) || !strB.equals(str)) {
            m2.s("MicroMsg.DefaultImageMD5CheckListener", "hy: md5 check failed. original is %s, target is %s", strB, str);
            return false;
        }
        m2.j("MicroMsg.DefaultImageMD5CheckListener", "hy: md5 check success", null);
        return true;
    }

    public boolean b(String str, String str2) throws Throwable {
        if (x8.K0(str2)) {
            m2.s("MicroMsg.DefaultImageMD5CheckListener", "hy: filePath is null. check failed", null);
            return false;
        }
        if (x8.K0(str)) {
            m2.s("MicroMsg.DefaultImageMD5CheckListener", "hy: target md5 is null or nill. check failed", null);
            return false;
        }
        String strQ = w6.q(str2);
        if (x8.K0(strQ) || !strQ.equals(str)) {
            m2.s("MicroMsg.DefaultImageMD5CheckListener", "hy: md5 check failed. original is %s, target is %s", strQ, str);
            return false;
        }
        m2.j("MicroMsg.DefaultImageMD5CheckListener", "hy: md5 check success", null);
        return true;
    }

    public boolean c(String str, InputStream inputStream) throws IOException {
        if (inputStream == null) {
            m2.s("MicroMsg.DefaultImageMD5CheckListener", "hy: inputStream is null. check failed", null);
            return false;
        }
        if (x8.K0(str)) {
            m2.s("MicroMsg.DefaultImageMD5CheckListener", "hy: target md5 is null or nill. check failed", null);
            return false;
        }
        try {
            inputStream.mark(inputStream.available());
            String strB = z2.b(d(inputStream, 0L, true));
            inputStream.reset();
            if (x8.K0(strB) || !strB.equals(str)) {
                m2.s("MicroMsg.DefaultImageMD5CheckListener", "hy: md5 check failed. original is %s, target is %s", strB, str);
                return false;
            }
            m2.j("MicroMsg.DefaultImageMD5CheckListener", "hy: md5 check success", null);
            return true;
        } catch (Exception e16) {
            m2.s("MicroMsg.DefaultImageMD5CheckListener", "hy: exception: " + e16.toString(), null);
            return false;
        }
    }
}
