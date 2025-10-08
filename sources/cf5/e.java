package cf5;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes11.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f23506a = 0;

    static {
        new AtomicReference();
    }

    public static void a(InputStream inputStream, byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return;
        }
        if (inputStream == null) {
            throw new NullPointerException("in == null");
        }
        if (bArr == null) {
            throw new NullPointerException("dst == null");
        }
        int length = bArr.length;
        if ((i16 | i17) < 0 || i16 > length || length - i16 < i17) {
            throw new ArrayIndexOutOfBoundsException(i16);
        }
        while (i17 > 0) {
            int i18 = inputStream.read(bArr, i16, i17);
            if (i18 < 0) {
                throw new EOFException();
            }
            i16 += i18;
            i17 -= i18;
        }
    }
}
