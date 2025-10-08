package ai5;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public abstract class a {
    public static final long a(InputStream inputStream, OutputStream out, int i16) throws IOException {
        kotlin.jvm.internal.o.g(inputStream, "<this>");
        kotlin.jvm.internal.o.g(out, "out");
        byte[] bArr = new byte[i16];
        int i17 = inputStream.read(bArr);
        long j16 = 0;
        while (i17 >= 0) {
            out.write(bArr, 0, i17);
            j16 += i17;
            i17 = inputStream.read(bArr);
        }
        return j16;
    }

    public static /* synthetic */ long b(InputStream inputStream, OutputStream outputStream, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            i16 = 8192;
        }
        return a(inputStream, outputStream, i16);
    }

    public static final byte[] c(InputStream inputStream) {
        kotlin.jvm.internal.o.g(inputStream, "<this>");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.max(8192, inputStream.available()));
        b(inputStream, byteArrayOutputStream, 0, 2, null);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        return byteArray;
    }
}
