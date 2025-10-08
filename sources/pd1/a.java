package pd1;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes8.dex */
public class a extends FilterOutputStream {

    /* renamed from: d */
    public final boolean f326622d;

    /* renamed from: e */
    public int f326623e;

    /* renamed from: f */
    public byte[] f326624f;

    /* renamed from: g */
    public final int f326625g;

    /* renamed from: h */
    public int f326626h;

    /* renamed from: i */
    public final boolean f326627i;

    /* renamed from: m */
    public final byte[] f326628m;

    /* renamed from: n */
    public final int f326629n;

    /* renamed from: o */
    public final byte[] f326630o;

    public a(OutputStream outputStream, int i16) {
        super(outputStream);
        this.f326627i = (i16 & 8) != 0;
        boolean z16 = (i16 & 1) != 0;
        this.f326622d = z16;
        int i17 = z16 ? 3 : 4;
        this.f326625g = i17;
        this.f326624f = new byte[i17];
        this.f326623e = 0;
        this.f326626h = 0;
        this.f326628m = new byte[4];
        this.f326629n = i16;
        this.f326630o = b.e(i16);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        int i16 = this.f326623e;
        if (i16 > 0) {
            if (!this.f326622d) {
                throw new IOException("Base64 input not properly padded.");
            }
            OutputStream outputStream = ((FilterOutputStream) this).out;
            byte[] bArr = this.f326624f;
            byte[] bArr2 = this.f326628m;
            b.c(bArr, 0, i16, bArr2, 0, this.f326629n);
            outputStream.write(bArr2);
            this.f326623e = 0;
        }
        super.close();
        this.f326624f = null;
        ((FilterOutputStream) this).out = null;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(int i16) throws IOException {
        int i17 = this.f326629n;
        int i18 = this.f326625g;
        byte[] bArr = this.f326628m;
        if (!this.f326622d) {
            byte b16 = this.f326630o[i16 & 127];
            if (b16 <= -5) {
                if (b16 != -5) {
                    throw new IOException("Invalid character in Base64 data.");
                }
                return;
            }
            byte[] bArr2 = this.f326624f;
            int i19 = this.f326623e;
            int i26 = i19 + 1;
            this.f326623e = i26;
            bArr2[i19] = (byte) i16;
            if (i26 >= i18) {
                ((FilterOutputStream) this).out.write(bArr, 0, b.b(bArr2, 0, bArr, 0, i17));
                this.f326623e = 0;
                return;
            }
            return;
        }
        byte[] bArr3 = this.f326624f;
        int i27 = this.f326623e;
        int i28 = i27 + 1;
        this.f326623e = i28;
        bArr3[i27] = (byte) i16;
        if (i28 >= i18) {
            OutputStream outputStream = ((FilterOutputStream) this).out;
            b.c(bArr3, 0, i18, bArr, 0, i17);
            outputStream.write(bArr);
            int i29 = this.f326626h + 4;
            this.f326626h = i29;
            if (this.f326627i && i29 >= 76) {
                ((FilterOutputStream) this).out.write(10);
                this.f326626h = 0;
            }
            this.f326623e = 0;
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        for (int i18 = 0; i18 < i17; i18++) {
            write(bArr[i16 + i18]);
        }
    }
}
