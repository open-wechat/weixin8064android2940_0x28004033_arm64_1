package je5;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public abstract class d {
    public static byte[] a(InputStream inputStream, int i16) throws IOException {
        if (i16 <= 0) {
            i16 = 32768;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(i16);
        byte[] bArr = new byte[8192];
        while (true) {
            int i17 = inputStream.read(bArr);
            if (i17 <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, i17);
        }
    }
}
