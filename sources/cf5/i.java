package cf5;

import java.io.ByteArrayOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.Charset;
import java.util.HashSet;
import java.util.zip.ZipException;

/* loaded from: classes11.dex */
public class i extends FilterOutputStream {

    /* renamed from: q, reason: collision with root package name */
    public static final byte[] f23526q = new byte[0];

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f23527d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f23528e;

    /* renamed from: f, reason: collision with root package name */
    public final int f23529f;

    /* renamed from: g, reason: collision with root package name */
    public ByteArrayOutputStream f23530g;

    /* renamed from: h, reason: collision with root package name */
    public f f23531h;

    /* renamed from: i, reason: collision with root package name */
    public long f23532i;

    /* renamed from: m, reason: collision with root package name */
    public byte[] f23533m;

    /* renamed from: n, reason: collision with root package name */
    public byte[] f23534n;

    /* renamed from: o, reason: collision with root package name */
    public final int f23535o;

    /* renamed from: p, reason: collision with root package name */
    public int f23536p;

    public i(OutputStream outputStream) {
        super(outputStream);
        this.f23527d = new HashSet();
        this.f23528e = f23526q;
        this.f23529f = 8;
        this.f23530g = new ByteArrayOutputStream();
        this.f23532i = 0L;
        this.f23536p = 0;
        this.f23535o = 4;
    }

    public static int f(OutputStream outputStream, int i16) throws IOException {
        outputStream.write(i16 & 255);
        outputStream.write((i16 >> 8) & 255);
        return i16;
    }

    public static long i(OutputStream outputStream, long j16) throws IOException {
        outputStream.write((int) (255 & j16));
        outputStream.write(((int) (j16 >> 8)) & 255);
        outputStream.write(((int) (j16 >> 16)) & 255);
        outputStream.write(((int) (j16 >> 24)) & 255);
        return j16;
    }

    public final void a(String str, byte[] bArr) {
        if (bArr.length <= 65535) {
            return;
        }
        throw new IllegalArgumentException(str + " too long in UTF-8:" + bArr.length + " bytes");
    }

    public void b() throws IOException {
        long j16;
        if (this.f23530g == null) {
            throw new IOException("Stream is closed");
        }
        f fVar = this.f23531h;
        if (fVar == null) {
            return;
        }
        if (fVar.f23512i != 0) {
            i(((FilterOutputStream) this).out, 134695760L);
            i(((FilterOutputStream) this).out, this.f23531h.f23509f);
            i(((FilterOutputStream) this).out, this.f23531h.f23510g);
            i(((FilterOutputStream) this).out, this.f23531h.f23511h);
            j16 = 46;
        } else {
            j16 = 30;
        }
        int i16 = this.f23531h.f23512i == 0 ? 0 : 8;
        i(this.f23530g, 33639248L);
        f(this.f23530g, 20);
        f(this.f23530g, 20);
        f(this.f23530g, i16 | 2048);
        f(this.f23530g, this.f23531h.f23512i);
        f(this.f23530g, this.f23531h.f23513m);
        f(this.f23530g, this.f23531h.f23514n);
        i(this.f23530g, this.f23531h.f23509f);
        f fVar2 = this.f23531h;
        long j17 = j16 + (fVar2.f23512i == 8 ? fVar2.f23510g : fVar2.f23511h);
        i(this.f23530g, fVar2.f23510g);
        i(this.f23530g, this.f23531h.f23511h);
        ByteArrayOutputStream byteArrayOutputStream = this.f23530g;
        int length = this.f23533m.length;
        f(byteArrayOutputStream, length);
        long j18 = j17 + length;
        byte[] bArr = this.f23531h.f23515o;
        if (bArr != null) {
            ByteArrayOutputStream byteArrayOutputStream2 = this.f23530g;
            int length2 = bArr.length;
            f(byteArrayOutputStream2, length2);
            j18 += length2;
        } else {
            f(this.f23530g, 0);
        }
        f(this.f23530g, this.f23534n.length);
        f(this.f23530g, 0);
        f(this.f23530g, 0);
        i(this.f23530g, 0L);
        i(this.f23530g, this.f23531h.f23516p);
        this.f23530g.write(this.f23533m);
        this.f23533m = null;
        byte[] bArr2 = this.f23531h.f23515o;
        if (bArr2 != null) {
            this.f23530g.write(bArr2);
        }
        this.f23532i += j18 + this.f23536p;
        this.f23536p = 0;
        byte[] bArr3 = this.f23534n;
        if (bArr3.length > 0) {
            this.f23530g.write(bArr3);
            this.f23534n = f23526q;
        }
        this.f23531h = null;
    }

    public void c(f fVar) throws IOException {
        int i16;
        int i17;
        if (this.f23531h != null) {
            b();
        }
        int i18 = fVar.f23512i;
        if (i18 == -1) {
            i18 = this.f23529f;
        }
        if (i18 == 0) {
            long j16 = fVar.f23510g;
            if (j16 == -1) {
                fVar.f23510g = fVar.f23511h;
            } else if (fVar.f23511h == -1) {
                fVar.b(j16);
            }
            if (fVar.f23509f == -1) {
                throw new ZipException("STORED entry missing CRC");
            }
            long j17 = fVar.f23511h;
            if (j17 == -1) {
                throw new ZipException("STORED entry missing size");
            }
            if (j17 != fVar.f23510g) {
                throw new ZipException("STORED entry size/compressed size mismatch");
            }
        }
        if (this.f23530g == null) {
            throw new IOException("Stream is closed");
        }
        fVar.f23508e = null;
        fVar.f23515o = null;
        fVar.f23513m = 40691;
        fVar.f23514n = 18698;
        Charset charset = d.f23505a;
        String str = fVar.f23507d;
        byte[] bytes = str.getBytes(charset);
        this.f23533m = bytes;
        a("Name", bytes);
        this.f23534n = f23526q;
        String str2 = fVar.f23508e;
        if (str2 != null) {
            byte[] bytes2 = str2.getBytes(charset);
            this.f23534n = bytes2;
            a("Comment", bytes2);
        }
        fVar.a(i18);
        this.f23531h = fVar;
        fVar.f23516p = this.f23532i;
        this.f23527d.add(str);
        int i19 = i18 == 0 ? 0 : 8;
        i(((FilterOutputStream) this).out, 67324752L);
        f(((FilterOutputStream) this).out, 20);
        f(((FilterOutputStream) this).out, i19 | 2048);
        f(((FilterOutputStream) this).out, i18);
        f(((FilterOutputStream) this).out, this.f23531h.f23513m);
        f(((FilterOutputStream) this).out, this.f23531h.f23514n);
        if (i18 == 0) {
            i(((FilterOutputStream) this).out, this.f23531h.f23509f);
            i(((FilterOutputStream) this).out, this.f23531h.f23511h);
            i(((FilterOutputStream) this).out, this.f23531h.f23511h);
        } else {
            i(((FilterOutputStream) this).out, 0L);
            i(((FilterOutputStream) this).out, 0L);
            i(((FilterOutputStream) this).out, 0L);
        }
        int length = this.f23533m.length;
        f(((FilterOutputStream) this).out, length);
        long j18 = this.f23532i + 30 + length;
        f fVar2 = this.f23531h;
        byte[] bArr = fVar2.f23515o;
        long length2 = j18 + (bArr != null ? bArr.length : 0);
        if (fVar2.f23512i != 0 || (i17 = this.f23535o) == 0) {
            i16 = 0;
        } else {
            long j19 = i17;
            i16 = (int) ((j19 - (length2 % j19)) % j19);
        }
        this.f23536p = i16;
        if (bArr != null) {
            f(((FilterOutputStream) this).out, bArr.length + i16);
        } else {
            f(((FilterOutputStream) this).out, i16);
        }
        ((FilterOutputStream) this).out.write(this.f23533m);
        byte[] bArr2 = this.f23531h.f23515o;
        if (bArr2 != null) {
            ((FilterOutputStream) this).out.write(bArr2);
        }
        OutputStream outputStream = ((FilterOutputStream) this).out;
        long j26 = this.f23536p;
        if (j26 <= 0) {
            return;
        }
        while (true) {
            long j27 = j26 - 1;
            if (j26 <= 0) {
                return;
            }
            outputStream.write(0);
            j26 = j27;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        OutputStream outputStream = ((FilterOutputStream) this).out;
        if (outputStream != null) {
            if (outputStream == null) {
                throw new IOException("Stream is closed");
            }
            if (this.f23530g != null) {
                HashSet hashSet = this.f23527d;
                if (hashSet.isEmpty()) {
                    throw new ZipException("No entries");
                }
                if (this.f23531h != null) {
                    b();
                }
                int size = this.f23530g.size();
                i(this.f23530g, 101010256L);
                f(this.f23530g, 0);
                f(this.f23530g, 0);
                f(this.f23530g, hashSet.size());
                f(this.f23530g, hashSet.size());
                i(this.f23530g, size);
                i(this.f23530g, this.f23532i + this.f23536p);
                f(this.f23530g, this.f23528e.length);
                byte[] bArr = this.f23528e;
                if (bArr.length > 0) {
                    this.f23530g.write(bArr);
                }
                this.f23530g.writeTo(((FilterOutputStream) this).out);
                this.f23530g = null;
            }
            ((FilterOutputStream) this).out.close();
            ((FilterOutputStream) this).out = null;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        int length = bArr.length;
        if ((i16 | i17) < 0 || i16 > length || length - i16 < i17) {
            throw new ArrayIndexOutOfBoundsException(i16);
        }
        f fVar = this.f23531h;
        if (fVar == null) {
            throw new ZipException("No active entry");
        }
        if (fVar.f23512i == 0) {
            ((FilterOutputStream) this).out.write(bArr, i16, i17);
        } else {
            ((FilterOutputStream) this).out.write(bArr, i16, i17);
        }
    }
}
