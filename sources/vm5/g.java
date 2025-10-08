package vm5;

import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class g extends FilterInputStream {

    /* renamed from: d, reason: collision with root package name */
    public long f384691d;

    public g(InputStream inputStream) {
        super(inputStream);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i16 = ((FilterInputStream) this).in.read();
        if (i16 >= 0) {
            this.f384691d++;
        }
        return i16;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        int i18 = ((FilterInputStream) this).in.read(bArr, i16, i17);
        if (i18 >= 0) {
            long j16 = i18;
            if (j16 != -1) {
                this.f384691d += j16;
            }
        }
        return i18;
    }
}
