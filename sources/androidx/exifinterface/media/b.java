package androidx.exifinterface.media;

import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public class b extends InputStream implements DataInput {

    /* renamed from: h, reason: collision with root package name */
    public static final ByteOrder f6852h = ByteOrder.LITTLE_ENDIAN;

    /* renamed from: i, reason: collision with root package name */
    public static final ByteOrder f6853i = ByteOrder.BIG_ENDIAN;

    /* renamed from: d, reason: collision with root package name */
    public final DataInputStream f6854d;

    /* renamed from: e, reason: collision with root package name */
    public ByteOrder f6855e;

    /* renamed from: f, reason: collision with root package name */
    public int f6856f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f6857g;

    public b(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), ByteOrder.BIG_ENDIAN);
    }

    public void a(int i16) throws IOException {
        int i17 = 0;
        while (i17 < i16) {
            DataInputStream dataInputStream = this.f6854d;
            int i18 = i16 - i17;
            int iSkip = (int) dataInputStream.skip(i18);
            if (iSkip <= 0) {
                if (this.f6857g == null) {
                    this.f6857g = new byte[8192];
                }
                iSkip = dataInputStream.read(this.f6857g, 0, Math.min(8192, i18));
                if (iSkip == -1) {
                    throw new EOFException("Reached EOF while skipping " + i16 + " bytes.");
                }
            }
            i17 += iSkip;
        }
        this.f6856f += i17;
    }

    @Override // java.io.InputStream
    public int available() {
        return this.f6854d.available();
    }

    @Override // java.io.InputStream
    public void mark(int i16) {
        throw new UnsupportedOperationException("Mark is currently unsupported");
    }

    @Override // java.io.InputStream
    public int read() {
        this.f6856f++;
        return this.f6854d.read();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        this.f6856f++;
        return this.f6854d.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        this.f6856f++;
        int i16 = this.f6854d.read();
        if (i16 >= 0) {
            return (byte) i16;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() {
        this.f6856f += 2;
        return this.f6854d.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() {
        return Double.longBitsToDouble(readLong());
    }

    @Override // java.io.DataInput
    public float readFloat() {
        return Float.intBitsToFloat(readInt());
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i16, int i17) throws IOException {
        this.f6856f += i17;
        this.f6854d.readFully(bArr, i16, i17);
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        this.f6856f += 4;
        DataInputStream dataInputStream = this.f6854d;
        int i16 = dataInputStream.read();
        int i17 = dataInputStream.read();
        int i18 = dataInputStream.read();
        int i19 = dataInputStream.read();
        if ((i16 | i17 | i18 | i19) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f6855e;
        if (byteOrder == f6852h) {
            return (i19 << 24) + (i18 << 16) + (i17 << 8) + i16;
        }
        if (byteOrder == f6853i) {
            return (i16 << 24) + (i17 << 16) + (i18 << 8) + i19;
        }
        throw new IOException("Invalid byte order: " + this.f6855e);
    }

    @Override // java.io.DataInput
    public String readLine() {
        return null;
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        this.f6856f += 8;
        DataInputStream dataInputStream = this.f6854d;
        int i16 = dataInputStream.read();
        int i17 = dataInputStream.read();
        int i18 = dataInputStream.read();
        int i19 = dataInputStream.read();
        int i26 = dataInputStream.read();
        int i27 = dataInputStream.read();
        int i28 = dataInputStream.read();
        int i29 = dataInputStream.read();
        if ((i16 | i17 | i18 | i19 | i26 | i27 | i28 | i29) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f6855e;
        if (byteOrder == f6852h) {
            return (i29 << 56) + (i28 << 48) + (i27 << 40) + (i26 << 32) + (i19 << 24) + (i18 << 16) + (i17 << 8) + i16;
        }
        if (byteOrder == f6853i) {
            return (i16 << 56) + (i17 << 48) + (i18 << 40) + (i19 << 32) + (i26 << 24) + (i27 << 16) + (i28 << 8) + i29;
        }
        throw new IOException("Invalid byte order: " + this.f6855e);
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        this.f6856f += 2;
        DataInputStream dataInputStream = this.f6854d;
        int i16 = dataInputStream.read();
        int i17 = dataInputStream.read();
        if ((i16 | i17) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f6855e;
        if (byteOrder == f6852h) {
            return (short) ((i17 << 8) + i16);
        }
        if (byteOrder == f6853i) {
            return (short) ((i16 << 8) + i17);
        }
        throw new IOException("Invalid byte order: " + this.f6855e);
    }

    @Override // java.io.DataInput
    public String readUTF() {
        this.f6856f += 2;
        return this.f6854d.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        this.f6856f++;
        return this.f6854d.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        this.f6856f += 2;
        DataInputStream dataInputStream = this.f6854d;
        int i16 = dataInputStream.read();
        int i17 = dataInputStream.read();
        if ((i16 | i17) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.f6855e;
        if (byteOrder == f6852h) {
            return (i17 << 8) + i16;
        }
        if (byteOrder == f6853i) {
            return (i16 << 8) + i17;
        }
        throw new IOException("Invalid byte order: " + this.f6855e);
    }

    @Override // java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException("Reset is currently unsupported");
    }

    @Override // java.io.DataInput
    public int skipBytes(int i16) {
        throw new UnsupportedOperationException("skipBytes is currently unsupported");
    }

    public b(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    public b(InputStream inputStream, ByteOrder byteOrder) {
        this.f6855e = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.f6854d = dataInputStream;
        dataInputStream.mark(0);
        this.f6856f = 0;
        this.f6855e = byteOrder;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        int i18 = this.f6854d.read(bArr, i16, i17);
        this.f6856f += i18;
        return i18;
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.f6856f += bArr.length;
        this.f6854d.readFully(bArr);
    }
}
