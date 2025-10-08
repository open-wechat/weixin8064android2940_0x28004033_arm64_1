package androidx.exifinterface.media;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class f extends b {
    public f(byte[] bArr) {
        super(bArr);
        this.f6854d.mark(Integer.MAX_VALUE);
    }

    public void b(long j16) throws IOException {
        int i16 = this.f6856f;
        if (i16 > j16) {
            this.f6856f = 0;
            this.f6854d.reset();
        } else {
            j16 -= i16;
        }
        a((int) j16);
    }

    public f(InputStream inputStream) {
        super(inputStream);
        if (inputStream.markSupported()) {
            this.f6854d.mark(Integer.MAX_VALUE);
            return;
        }
        throw new IllegalArgumentException("Cannot create SeekableByteOrderedDataInputStream with stream that does not support mark/reset");
    }
}
