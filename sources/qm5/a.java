package qm5;

import java.io.IOException;
import java.io.InputStream;
import org.tukaani.xz.MemoryLimitException;
import org.tukaani.xz.SingleXZInputStream;
import org.tukaani.xz.XZ;
import org.tukaani.xz.XZInputStream;
import vm5.g;
import vm5.h;

/* loaded from: classes11.dex */
public class a extends em5.b {

    /* renamed from: e, reason: collision with root package name */
    public final InputStream f338144e;

    public a(InputStream inputStream, boolean z16, int i16) {
        g gVar = new g(inputStream);
        if (z16) {
            this.f338144e = new XZInputStream(gVar, i16);
        } else {
            this.f338144e = new SingleXZInputStream(gVar, i16);
        }
    }

    public static boolean b(byte[] bArr, int i16) {
        if (i16 < XZ.HEADER_MAGIC.length) {
            return false;
        }
        for (int i17 = 0; i17 < XZ.HEADER_MAGIC.length; i17++) {
            if (bArr[i17] != XZ.HEADER_MAGIC[i17]) {
                return false;
            }
        }
        return true;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f338144e.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f338144e.close();
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        try {
            int i16 = this.f338144e.read();
            int i17 = -1;
            if (i16 != -1) {
                i17 = 1;
            }
            a(i17);
            return i16;
        } catch (MemoryLimitException e16) {
            throw new dm5.a(e16.getMemoryNeeded(), e16.getMemoryLimit(), e16);
        }
    }

    @Override // java.io.InputStream
    public long skip(long j16) throws dm5.a {
        try {
            return h.b(this.f338144e, j16);
        } catch (MemoryLimitException e16) {
            throw new dm5.a(e16.getMemoryNeeded(), e16.getMemoryLimit(), e16);
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        try {
            int i18 = this.f338144e.read(bArr, i16, i17);
            a(i18);
            return i18;
        } catch (MemoryLimitException e16) {
            throw new dm5.a(e16.getMemoryNeeded(), e16.getMemoryLimit(), e16);
        }
    }
}
