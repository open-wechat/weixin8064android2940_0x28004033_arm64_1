package vm5;

import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import java.util.zip.Checksum;

/* loaded from: classes11.dex */
public class e extends InputStream {

    /* renamed from: d, reason: collision with root package name */
    public final InputStream f384689d;

    /* renamed from: e, reason: collision with root package name */
    public final Checksum f384690e;

    public e(Checksum checksum, InputStream inputStream) {
        Objects.requireNonNull(checksum, "checksum");
        Objects.requireNonNull(inputStream, "in");
        this.f384690e = checksum;
        this.f384689d = inputStream;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i16 = this.f384689d.read();
        if (i16 >= 0) {
            this.f384690e.update(i16);
        }
        return i16;
    }

    @Override // java.io.InputStream
    public long skip(long j16) {
        return read() >= 0 ? 1L : 0L;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        int i18 = this.f384689d.read(bArr, i16, i17);
        if (i18 >= 0) {
            this.f384690e.update(bArr, i16, i18);
        }
        return i18;
    }
}
