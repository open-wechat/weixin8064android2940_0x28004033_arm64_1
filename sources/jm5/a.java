package jm5;

import io.flutter.embedding.android.KeyboardMap;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.CRC32;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import vm5.d;
import vm5.g;
import vm5.h;

/* loaded from: classes11.dex */
public class a extends em5.b {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f281368q = 0;

    /* renamed from: e, reason: collision with root package name */
    public final InputStream f281369e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f281370f;

    /* renamed from: h, reason: collision with root package name */
    public int f281372h;

    /* renamed from: n, reason: collision with root package name */
    public boolean f281375n;

    /* renamed from: g, reason: collision with root package name */
    public final byte[] f281371g = new byte[8192];

    /* renamed from: i, reason: collision with root package name */
    public Inflater f281373i = new Inflater(true);

    /* renamed from: m, reason: collision with root package name */
    public final CRC32 f281374m = new CRC32();

    /* renamed from: o, reason: collision with root package name */
    public final byte[] f281376o = new byte[1];

    /* renamed from: p, reason: collision with root package name */
    public final b f281377p = new b();

    public a(InputStream inputStream, boolean z16) throws IOException {
        g gVar = new g(inputStream);
        if (gVar.markSupported()) {
            this.f281369e = gVar;
        } else {
            this.f281369e = new BufferedInputStream(gVar);
        }
        this.f281370f = z16;
        b(true);
    }

    public static byte[] c(DataInput dataInput) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            try {
                int unsignedByte = dataInput.readUnsignedByte();
                if (unsignedByte == 0) {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                    return byteArray;
                }
                byteArrayOutputStream.write(unsignedByte);
            } catch (Throwable th6) {
                try {
                    throw th6;
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th8) {
                        th6.addSuppressed(th8);
                    }
                    throw th7;
                }
            }
        }
    }

    public final boolean b(boolean z16) throws IOException {
        InputStream inputStream = this.f281369e;
        int i16 = inputStream.read();
        if (i16 == -1 && !z16) {
            return false;
        }
        if (i16 != 31 || inputStream.read() != 139) {
            throw new IOException(z16 ? "Input is not in the .gz format" : "Garbage after a valid .gz stream");
        }
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        int unsignedByte = dataInputStream.readUnsignedByte();
        if (unsignedByte != 8) {
            throw new IOException("Unsupported compression method " + unsignedByte + " in the .gz header");
        }
        int unsignedByte2 = dataInputStream.readUnsignedByte();
        if ((unsignedByte2 & 224) != 0) {
            throw new IOException("Reserved flags are set in the .gz header");
        }
        d.a(dataInputStream, 4);
        this.f281377p.getClass();
        dataInputStream.readUnsignedByte();
        dataInputStream.readUnsignedByte();
        if ((unsignedByte2 & 4) != 0) {
            int unsignedByte3 = (dataInputStream.readUnsignedByte() << 8) | dataInputStream.readUnsignedByte();
            while (true) {
                int i17 = unsignedByte3 - 1;
                if (unsignedByte3 <= 0) {
                    break;
                }
                dataInputStream.readUnsignedByte();
                unsignedByte3 = i17;
            }
        }
        if ((unsignedByte2 & 8) != 0) {
            new String(c(dataInputStream), StandardCharsets.ISO_8859_1);
        }
        if ((unsignedByte2 & 16) != 0) {
            new String(c(dataInputStream), StandardCharsets.ISO_8859_1);
        }
        if ((unsignedByte2 & 2) != 0) {
            dataInputStream.readShort();
        }
        this.f281373i.reset();
        this.f281374m.reset();
        return true;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        Inflater inflater = this.f281373i;
        if (inflater != null) {
            inflater.end();
            this.f281373i = null;
        }
        InputStream inputStream = this.f281369e;
        if (inputStream != System.in) {
            inputStream.close();
        }
    }

    @Override // java.io.InputStream
    public int read() {
        byte[] bArr = this.f281376o;
        if (read(bArr, 0, 1) == -1) {
            return -1;
        }
        return bArr[0] & 255;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws DataFormatException, IOException {
        if (i17 == 0) {
            return 0;
        }
        if (this.f281375n) {
            return -1;
        }
        int i18 = 0;
        while (i17 > 0) {
            boolean zNeedsInput = this.f281373i.needsInput();
            InputStream inputStream = this.f281369e;
            if (zNeedsInput) {
                byte[] bArr2 = this.f281371g;
                inputStream.mark(bArr2.length);
                int i19 = inputStream.read(bArr2);
                this.f281372h = i19;
                if (i19 == -1) {
                    throw new EOFException();
                }
                this.f281373i.setInput(bArr2, 0, i19);
            }
            try {
                int iInflate = this.f281373i.inflate(bArr, i16, i17);
                CRC32 crc32 = this.f281374m;
                crc32.update(bArr, i16, iInflate);
                i16 += iInflate;
                i17 -= iInflate;
                i18 += iInflate;
                a(iInflate);
                if (this.f281373i.finished()) {
                    inputStream.reset();
                    long remaining = this.f281372h - this.f281373i.getRemaining();
                    if (h.b(inputStream, remaining) != remaining) {
                        throw new IOException();
                    }
                    this.f281372h = 0;
                    DataInputStream dataInputStream = new DataInputStream(inputStream);
                    if (d.a(dataInputStream, 4) != crc32.getValue()) {
                        throw new IOException("Gzip-compressed data is corrupt (CRC32 error)");
                    }
                    if (d.a(dataInputStream, 4) != (this.f281373i.getBytesWritten() & KeyboardMap.kValueMask)) {
                        throw new IOException("Gzip-compressed data is corrupt(uncompressed size mismatch)");
                    }
                    if (!this.f281370f || !b(false)) {
                        this.f281373i.end();
                        this.f281373i = null;
                        this.f281375n = true;
                        if (i18 == 0) {
                            return -1;
                        }
                        return i18;
                    }
                }
            } catch (DataFormatException unused) {
                throw new IOException("Gzip-compressed data is corrupt");
            }
        }
        return i18;
    }
}
