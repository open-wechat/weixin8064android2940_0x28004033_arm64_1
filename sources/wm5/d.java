package wm5;

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.nio.charset.Charset;

/* loaded from: classes8.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f393989a = 0;

    static {
        char c16 = File.separatorChar;
        xm5.b bVar = new xm5.b(4);
        PrintWriter printWriter = new PrintWriter(bVar);
        try {
            printWriter.println();
            bVar.toString();
            printWriter.close();
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                try {
                    printWriter.close();
                } catch (Throwable th8) {
                    th6.addSuppressed(th8);
                }
                throw th7;
            }
        }
    }

    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int b(InputStream inputStream, OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        long j16 = 0;
        while (true) {
            int i16 = inputStream.read(bArr);
            if (-1 == i16) {
                break;
            }
            outputStream.write(bArr, 0, i16);
            j16 += i16;
        }
        if (j16 > 2147483647L) {
            return -1;
        }
        return (int) j16;
    }

    public static byte[] c(InputStream inputStream) throws IOException {
        xm5.a aVar = new xm5.a();
        b(inputStream, aVar);
        return aVar.b();
    }

    public static String d(InputStream inputStream, Charset charset) throws IOException {
        xm5.b bVar = new xm5.b();
        Charset charset2 = a.f393986a;
        if (charset == null) {
            charset = Charset.defaultCharset();
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, charset);
        char[] cArr = new char[4096];
        while (true) {
            int i16 = inputStreamReader.read(cArr);
            if (-1 == i16) {
                return bVar.toString();
            }
            bVar.write(cArr, 0, i16);
        }
    }
}
