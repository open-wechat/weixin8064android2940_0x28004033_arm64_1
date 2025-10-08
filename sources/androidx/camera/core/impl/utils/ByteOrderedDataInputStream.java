package androidx.camera.core.impl.utils;

import io.flutter.embedding.android.KeyboardMap;
import java.io.ByteArrayInputStream;
import java.io.DataInput;
import java.io.DataInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
final class ByteOrderedDataInputStream extends InputStream implements DataInput {
    private ByteOrder mByteOrder;
    private final DataInputStream mDataInputStream;
    final int mLength;
    int mPosition;
    private static final ByteOrder LITTLE_ENDIAN = ByteOrder.LITTLE_ENDIAN;
    private static final ByteOrder BIG_ENDIAN = ByteOrder.BIG_ENDIAN;

    public ByteOrderedDataInputStream(InputStream inputStream) {
        this(inputStream, ByteOrder.BIG_ENDIAN);
    }

    @Override // java.io.InputStream
    public int available() {
        return this.mDataInputStream.available();
    }

    public int getLength() {
        return this.mLength;
    }

    @Override // java.io.InputStream
    public void mark(int i16) {
        synchronized (this.mDataInputStream) {
            this.mDataInputStream.mark(i16);
        }
    }

    public int peek() {
        return this.mPosition;
    }

    @Override // java.io.InputStream
    public int read() {
        this.mPosition++;
        return this.mDataInputStream.read();
    }

    @Override // java.io.DataInput
    public boolean readBoolean() {
        this.mPosition++;
        return this.mDataInputStream.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        int i16 = this.mPosition + 1;
        this.mPosition = i16;
        if (i16 > this.mLength) {
            throw new EOFException();
        }
        int i17 = this.mDataInputStream.read();
        if (i17 >= 0) {
            return (byte) i17;
        }
        throw new EOFException();
    }

    @Override // java.io.DataInput
    public char readChar() {
        this.mPosition += 2;
        return this.mDataInputStream.readChar();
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
        int i18 = this.mPosition + i17;
        this.mPosition = i18;
        if (i18 > this.mLength) {
            throw new EOFException();
        }
        if (this.mDataInputStream.read(bArr, i16, i17) != i17) {
            throw new IOException("Couldn't read up to the length of buffer");
        }
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        int i16 = this.mPosition + 4;
        this.mPosition = i16;
        if (i16 > this.mLength) {
            throw new EOFException();
        }
        int i17 = this.mDataInputStream.read();
        int i18 = this.mDataInputStream.read();
        int i19 = this.mDataInputStream.read();
        int i26 = this.mDataInputStream.read();
        if ((i17 | i18 | i19 | i26) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.mByteOrder;
        if (byteOrder == LITTLE_ENDIAN) {
            return (i26 << 24) + (i19 << 16) + (i18 << 8) + i17;
        }
        if (byteOrder == BIG_ENDIAN) {
            return (i17 << 24) + (i18 << 16) + (i19 << 8) + i26;
        }
        throw new IOException("Invalid byte order: " + this.mByteOrder);
    }

    @Override // java.io.DataInput
    public String readLine() {
        throw new UnsupportedOperationException("readLine() not implemented.");
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        int i16 = this.mPosition + 8;
        this.mPosition = i16;
        if (i16 > this.mLength) {
            throw new EOFException();
        }
        int i17 = this.mDataInputStream.read();
        int i18 = this.mDataInputStream.read();
        int i19 = this.mDataInputStream.read();
        int i26 = this.mDataInputStream.read();
        int i27 = this.mDataInputStream.read();
        int i28 = this.mDataInputStream.read();
        int i29 = this.mDataInputStream.read();
        int i36 = this.mDataInputStream.read();
        if ((i17 | i18 | i19 | i26 | i27 | i28 | i29 | i36) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.mByteOrder;
        if (byteOrder == LITTLE_ENDIAN) {
            return (i36 << 56) + (i29 << 48) + (i28 << 40) + (i27 << 32) + (i26 << 24) + (i19 << 16) + (i18 << 8) + i17;
        }
        if (byteOrder == BIG_ENDIAN) {
            return (i17 << 56) + (i18 << 48) + (i19 << 40) + (i26 << 32) + (i27 << 24) + (i28 << 16) + (i29 << 8) + i36;
        }
        throw new IOException("Invalid byte order: " + this.mByteOrder);
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        int i16 = this.mPosition + 2;
        this.mPosition = i16;
        if (i16 > this.mLength) {
            throw new EOFException();
        }
        int i17 = this.mDataInputStream.read();
        int i18 = this.mDataInputStream.read();
        if ((i17 | i18) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.mByteOrder;
        if (byteOrder == LITTLE_ENDIAN) {
            return (short) ((i18 << 8) + i17);
        }
        if (byteOrder == BIG_ENDIAN) {
            return (short) ((i17 << 8) + i18);
        }
        throw new IOException("Invalid byte order: " + this.mByteOrder);
    }

    @Override // java.io.DataInput
    public String readUTF() {
        this.mPosition += 2;
        return this.mDataInputStream.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() {
        this.mPosition++;
        return this.mDataInputStream.readUnsignedByte();
    }

    public long readUnsignedInt() {
        return readInt() & KeyboardMap.kValueMask;
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        int i16 = this.mPosition + 2;
        this.mPosition = i16;
        if (i16 > this.mLength) {
            throw new EOFException();
        }
        int i17 = this.mDataInputStream.read();
        int i18 = this.mDataInputStream.read();
        if ((i17 | i18) < 0) {
            throw new EOFException();
        }
        ByteOrder byteOrder = this.mByteOrder;
        if (byteOrder == LITTLE_ENDIAN) {
            return (i18 << 8) + i17;
        }
        if (byteOrder == BIG_ENDIAN) {
            return (i17 << 8) + i18;
        }
        throw new IOException("Invalid byte order: " + this.mByteOrder);
    }

    public void seek(long j16) throws IOException {
        int i16 = this.mPosition;
        if (i16 > j16) {
            this.mPosition = 0;
            this.mDataInputStream.reset();
            this.mDataInputStream.mark(this.mLength);
        } else {
            j16 -= i16;
        }
        int i17 = (int) j16;
        if (skipBytes(i17) != i17) {
            throw new IOException("Couldn't seek up to the byteCount");
        }
    }

    public void setByteOrder(ByteOrder byteOrder) {
        this.mByteOrder = byteOrder;
    }

    @Override // java.io.DataInput
    public int skipBytes(int i16) {
        int iMin = Math.min(i16, this.mLength - this.mPosition);
        int iSkipBytes = 0;
        while (iSkipBytes < iMin) {
            iSkipBytes += this.mDataInputStream.skipBytes(iMin - iSkipBytes);
        }
        this.mPosition += iSkipBytes;
        return iSkipBytes;
    }

    public ByteOrderedDataInputStream(InputStream inputStream, ByteOrder byteOrder) throws IOException {
        this.mByteOrder = ByteOrder.BIG_ENDIAN;
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        this.mDataInputStream = dataInputStream;
        int iAvailable = dataInputStream.available();
        this.mLength = iAvailable;
        this.mPosition = 0;
        dataInputStream.mark(iAvailable);
        this.mByteOrder = byteOrder;
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i16, int i17) throws IOException {
        int i18 = this.mDataInputStream.read(bArr, i16, i17);
        this.mPosition += i18;
        return i18;
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        int length = this.mPosition + bArr.length;
        this.mPosition = length;
        if (length <= this.mLength) {
            if (this.mDataInputStream.read(bArr, 0, bArr.length) != bArr.length) {
                throw new IOException("Couldn't read up to the length of buffer");
            }
            return;
        }
        throw new EOFException();
    }

    public ByteOrderedDataInputStream(byte[] bArr) {
        this(new ByteArrayInputStream(bArr));
    }
}
