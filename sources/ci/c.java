package ci;

import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.util.zip.ZipFile;

/* loaded from: classes8.dex */
public abstract class c {
    public static void a(Object obj) {
        if (obj == null) {
            return;
        }
        try {
            if (obj instanceof Closeable) {
                ((Closeable) obj).close();
            } else if (obj instanceof ZipFile) {
                ((ZipFile) obj).close();
            }
        } catch (Throwable unused) {
        }
    }

    public static void b(File file, OutputStream outputStream) throws Throwable {
        byte[] bArr = new byte[4096];
        BufferedInputStream bufferedInputStream = null;
        try {
            BufferedInputStream bufferedInputStream2 = new BufferedInputStream(new FileInputStream(file));
            while (true) {
                try {
                    int i16 = bufferedInputStream2.read(bArr);
                    if (i16 <= 0) {
                        outputStream.flush();
                        a(bufferedInputStream2);
                        return;
                    }
                    outputStream.write(bArr, 0, i16);
                } catch (Throwable th6) {
                    th = th6;
                    bufferedInputStream = bufferedInputStream2;
                    a(bufferedInputStream);
                    throw th;
                }
            }
        } catch (Throwable th7) {
            th = th7;
        }
    }
}
