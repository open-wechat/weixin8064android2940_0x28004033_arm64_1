package rj;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public abstract class f {
    public static long a(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream != null && outputStream != null) {
            try {
                byte[] bArr = new byte[4096];
                long j16 = 0;
                while (true) {
                    int i16 = inputStream.read(bArr);
                    if (i16 == -1) {
                        return j16;
                    }
                    outputStream.write(bArr, 0, i16);
                    j16 += i16;
                }
            } catch (Exception e16) {
                m2.s("MicroMsg.FileOperation", "copyStream error: %s", e16.getMessage());
            }
        }
        return 0L;
    }

    public static byte[] b(InputStream inputStream) throws IOException {
        if (inputStream == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        int i16 = 0;
        while (true) {
            try {
                i16 = inputStream.read(bArr, 0, 1024);
            } catch (IOException unused) {
            }
            if (i16 <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i16);
        }
    }
}
