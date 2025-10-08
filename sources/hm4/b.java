package hm4;

import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes6.dex */
public class b extends InputStream {

    /* renamed from: d */
    public final a f263375d;

    /* renamed from: e */
    public final long f263376e;

    public b(r6 r6Var, long j16, long j17) throws IOException {
        this.f263376e = j17;
        this.f263375d = new a(w6.D(r6Var));
        long j18 = 0;
        while (j18 < j16) {
            long jSkip = this.f263375d.skip(j16 - j18);
            if (jSkip <= 0) {
                break;
            } else {
                j18 += jSkip;
            }
        }
        if (j18 < j16) {
            throw new IOException("could not seek pos " + j16);
        }
        a aVar = this.f263375d;
        synchronized (aVar) {
            aVar.f263374d = 0;
        }
    }

    @Override // java.io.InputStream
    public int available() {
        a aVar = this.f263375d;
        return (int) Math.min(this.f263376e - aVar.f263374d, aVar.available());
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f263375d.close();
        super.close();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public long skip(long j16) {
        return this.f263375d.skip(Math.min(this.f263376e - r0.f263374d, j16));
    }

    @Override // java.io.InputStream
    public int read() {
        a aVar = this.f263375d;
        if (this.f263376e - ((long) aVar.f263374d) <= 0) {
            return -1;
        }
        return aVar.read();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) {
        a aVar = this.f263375d;
        long jMin = Math.min(this.f263376e - aVar.f263374d, i17);
        if (jMin != 0 || i17 <= 0) {
            return aVar.read(bArr, i16, (int) jMin);
        }
        return -1;
    }
}
