package cf5;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mapsdk.internal.rv;
import io.flutter.embedding.android.KeyboardMap;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.zip.ZipException;

/* loaded from: classes11.dex */
public class f implements Cloneable {

    /* renamed from: d, reason: collision with root package name */
    public final String f23507d;

    /* renamed from: e, reason: collision with root package name */
    public String f23508e;

    /* renamed from: f, reason: collision with root package name */
    public long f23509f;

    /* renamed from: g, reason: collision with root package name */
    public long f23510g;

    /* renamed from: h, reason: collision with root package name */
    public long f23511h;

    /* renamed from: i, reason: collision with root package name */
    public int f23512i;

    /* renamed from: m, reason: collision with root package name */
    public int f23513m;

    /* renamed from: n, reason: collision with root package name */
    public int f23514n;

    /* renamed from: o, reason: collision with root package name */
    public byte[] f23515o;

    /* renamed from: p, reason: collision with root package name */
    public long f23516p;

    /* renamed from: q, reason: collision with root package name */
    public final long f23517q;

    public f(f fVar) {
        this.f23509f = -1L;
        this.f23510g = -1L;
        this.f23511h = -1L;
        this.f23512i = -1;
        this.f23513m = -1;
        this.f23514n = -1;
        this.f23516p = -1L;
        this.f23517q = -1L;
        this.f23507d = fVar.f23507d;
        this.f23508e = fVar.f23508e;
        this.f23513m = fVar.f23513m;
        this.f23511h = fVar.f23511h;
        this.f23510g = fVar.f23510g;
        this.f23509f = fVar.f23509f;
        this.f23512i = fVar.f23512i;
        this.f23514n = fVar.f23514n;
        this.f23515o = fVar.f23515o;
        this.f23516p = fVar.f23516p;
        this.f23517q = fVar.f23517q;
    }

    public void a(int i16) {
        if (i16 == 0 || i16 == 8) {
            this.f23512i = i16;
        } else {
            throw new IllegalArgumentException("Bad method: " + i16);
        }
    }

    public void b(long j16) {
        if (j16 >= 0) {
            this.f23511h = j16;
        } else {
            throw new IllegalArgumentException("Bad size: " + j16);
        }
    }

    public Object clone() {
        try {
            f fVar = (f) super.clone();
            byte[] bArr = this.f23515o;
            fVar.f23515o = bArr != null ? (byte[]) bArr.clone() : null;
            return fVar;
        } catch (CloneNotSupportedException e16) {
            throw new AssertionError(e16);
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof f)) {
            return false;
        }
        return this.f23507d.equals(((f) obj).f23507d);
    }

    public int hashCode() {
        return this.f23507d.hashCode();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("name:" + this.f23507d);
        stringBuffer.append("\ncomment:" + this.f23508e);
        stringBuffer.append("\ntime:" + this.f23513m);
        stringBuffer.append("\nsize:" + this.f23511h);
        stringBuffer.append("\ncompressedSize:" + this.f23510g);
        stringBuffer.append("\ncrc:" + this.f23509f);
        stringBuffer.append("\ncompressionMethod:" + this.f23512i);
        stringBuffer.append("\nmodDate:" + this.f23514n);
        stringBuffer.append("\nextra length:" + this.f23515o.length);
        stringBuffer.append("\nlocalHeaderRelOffset:" + this.f23516p);
        stringBuffer.append("\ndataOffset:" + this.f23517q);
        return stringBuffer.toString();
    }

    public f(byte[] bArr, InputStream inputStream, Charset charset, boolean z16) throws IOException {
        boolean z17;
        this.f23509f = -1L;
        this.f23510g = -1L;
        this.f23511h = -1L;
        this.f23512i = -1;
        this.f23513m = -1;
        this.f23514n = -1;
        this.f23516p = -1L;
        this.f23517q = -1L;
        e.a(inputStream, bArr, 0, bArr.length);
        c cVar = new c(bArr, 0, bArr.length, ByteOrder.LITTLE_ENDIAN);
        int iA = cVar.a();
        if (iA == 33639248) {
            cVar.f23504d = 8;
            int iB = cVar.b() & 65535;
            if ((iB & 1) == 0) {
                charset = (iB & 2048) != 0 ? Charset.forName(rv.f32703b) : charset;
                this.f23512i = cVar.b() & 65535;
                this.f23513m = cVar.b() & 65535;
                this.f23514n = cVar.b() & 65535;
                this.f23509f = cVar.a() & KeyboardMap.kValueMask;
                this.f23510g = cVar.a() & KeyboardMap.kValueMask;
                this.f23511h = cVar.a() & KeyboardMap.kValueMask;
                int iB2 = cVar.b() & 65535;
                int iB3 = cVar.b() & 65535;
                int iB4 = 65535 & cVar.b();
                cVar.f23504d = 42;
                this.f23516p = cVar.a() & KeyboardMap.kValueMask;
                byte[] bArr2 = new byte[iB2];
                e.a(inputStream, bArr2, 0, iB2);
                int i16 = 0;
                while (true) {
                    if (i16 >= iB2) {
                        z17 = false;
                        break;
                    } else {
                        if (bArr2[i16] == 0) {
                            z17 = true;
                            break;
                        }
                        i16++;
                    }
                }
                if (!z17) {
                    this.f23507d = new String(bArr2, 0, iB2, charset);
                    if (iB3 > 0) {
                        byte[] bArr3 = new byte[iB3];
                        this.f23515o = bArr3;
                        e.a(inputStream, bArr3, 0, iB3);
                    }
                    if (iB4 > 0) {
                        byte[] bArr4 = new byte[iB4];
                        e.a(inputStream, bArr4, 0, iB4);
                        this.f23508e = new String(bArr4, 0, iB4, charset);
                        return;
                    }
                    return;
                }
                throw new ZipException("Filename contains NUL byte: " + Arrays.toString(bArr2));
            }
            throw new ZipException("Invalid General Purpose Bit Flag: " + iB);
        }
        h.f(Platform.UNKNOWN, inputStream.available(), Platform.UNKNOWN, 0L, "Central Directory Entry", iA);
        throw null;
    }
}
