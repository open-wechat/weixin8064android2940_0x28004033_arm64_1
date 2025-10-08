package im5;

import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes11.dex */
public class a extends em5.b {

    /* renamed from: e, reason: collision with root package name */
    public InputStream f271088e;

    /* renamed from: f, reason: collision with root package name */
    public i f271089f;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f271090g;

    public a(InputStream inputStream) {
        i iVar = new i(inputStream);
        this.f271090g = new byte[1];
        this.f271089f = iVar;
        this.f271088e = inputStream;
    }

    @Override // java.io.InputStream
    public int available() {
        i iVar = this.f271089f;
        if (iVar != null) {
            return iVar.f271115e.a();
        }
        return 0;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            i iVar = this.f271089f;
            if (iVar != null) {
                try {
                    iVar.close();
                } catch (IOException unused) {
                }
            }
            this.f271089f = null;
        } finally {
            InputStream inputStream = this.f271088e;
            if (inputStream != null) {
                inputStream.close();
                this.f271088e = null;
            }
        }
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        byte[] bArr;
        int i16;
        do {
            bArr = this.f271090g;
            i16 = read(bArr);
            if (i16 == -1) {
                return -1;
            }
        } while (i16 == 0);
        if (i16 == 1) {
            return bArr[0] & 255;
        }
        throw new IllegalStateException("Invalid return value from read: " + i16);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        if (i17 == 0) {
            return 0;
        }
        i iVar = this.f271089f;
        if (iVar == null) {
            return -1;
        }
        try {
            int iB = iVar.b(bArr, i16, i17);
            long j16 = this.f271089f.f271116f.f384682d.f384691d;
            a(iB);
            if (iB == -1) {
                i iVar2 = this.f271089f;
                if (iVar2 != null) {
                    try {
                        iVar2.close();
                    } catch (IOException unused) {
                    }
                }
                this.f271089f = null;
            }
            return iB;
        } catch (RuntimeException e16) {
            throw new IOException("Invalid Deflate64 input", e16);
        }
    }
}
