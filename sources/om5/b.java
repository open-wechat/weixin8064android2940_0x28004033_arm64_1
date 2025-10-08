package om5;

import java.io.IOException;
import java.io.InputStream;
import java.security.AccessController;
import java.util.jar.JarOutputStream;

/* loaded from: classes11.dex */
public class b extends em5.b {

    /* renamed from: g, reason: collision with root package name */
    public static final byte[] f321058g;

    /* renamed from: h, reason: collision with root package name */
    public static final int f321059h;

    /* renamed from: e, reason: collision with root package name */
    public final InputStream f321060e;

    /* renamed from: f, reason: collision with root package name */
    public final f f321061f;

    static {
        byte[] bArr = {-54, -2, -48, 13};
        f321058g = bArr;
        f321059h = bArr.length;
    }

    public b(InputStream inputStream) {
        e eVar = e.f321062d;
        this.f321060e = inputStream;
        f fVarH = eVar.h();
        this.f321061f = fVarH;
        JarOutputStream jarOutputStream = new JarOutputStream(fVarH);
        try {
            s.e.a(AccessController.doPrivileged(new um5.a()));
            new vm5.f(inputStream);
            throw null;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                try {
                    jarOutputStream.close();
                } catch (Throwable th8) {
                    th6.addSuppressed(th8);
                }
                throw th7;
            }
        }
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f321061f.a().available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            f fVar = this.f321061f;
            fVar.close();
            synchronized (fVar.f321065e) {
                InputStream inputStream = fVar.f321064d;
                if (inputStream != null) {
                    inputStream.close();
                    fVar.f321064d = null;
                }
            }
        } finally {
            InputStream inputStream2 = this.f321060e;
            if (inputStream2 != null) {
                inputStream2.close();
            }
        }
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i16) {
        try {
            this.f321061f.a().mark(i16);
        } catch (IOException e16) {
            throw new RuntimeException(e16);
        }
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        try {
            return this.f321061f.a().markSupported();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.InputStream
    public int read() {
        return this.f321061f.a().read();
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        this.f321061f.a().reset();
    }

    @Override // java.io.InputStream
    public long skip(long j16) {
        return vm5.h.b(this.f321061f.a(), j16);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return this.f321061f.a().read(bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) {
        return this.f321061f.a().read(bArr, i16, i17);
    }
}
