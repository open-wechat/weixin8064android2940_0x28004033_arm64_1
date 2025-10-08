package androidx.camera.core.impl.utils;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
class ByteOrderedDataOutputStream extends FilterOutputStream {
    private ByteOrder mByteOrder;
    final OutputStream mOutputStream;

    public ByteOrderedDataOutputStream(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.mOutputStream = outputStream;
        this.mByteOrder = byteOrder;
    }

    public void setByteOrder(ByteOrder byteOrder) {
        this.mByteOrder = byteOrder;
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.mOutputStream.write(bArr);
    }

    public void writeByte(int i16) throws IOException {
        this.mOutputStream.write(i16);
    }

    public void writeInt(int i16) throws IOException {
        ByteOrder byteOrder = this.mByteOrder;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.mOutputStream.write((i16 >>> 0) & 255);
            this.mOutputStream.write((i16 >>> 8) & 255);
            this.mOutputStream.write((i16 >>> 16) & 255);
            this.mOutputStream.write((i16 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.mOutputStream.write((i16 >>> 24) & 255);
            this.mOutputStream.write((i16 >>> 16) & 255);
            this.mOutputStream.write((i16 >>> 8) & 255);
            this.mOutputStream.write((i16 >>> 0) & 255);
        }
    }

    public void writeShort(short s16) throws IOException {
        ByteOrder byteOrder = this.mByteOrder;
        if (byteOrder == ByteOrder.LITTLE_ENDIAN) {
            this.mOutputStream.write((s16 >>> 0) & 255);
            this.mOutputStream.write((s16 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            this.mOutputStream.write((s16 >>> 8) & 255);
            this.mOutputStream.write((s16 >>> 0) & 255);
        }
    }

    public void writeUnsignedInt(long j16) throws IOException {
        writeInt((int) j16);
    }

    public void writeUnsignedShort(int i16) throws IOException {
        writeShort((short) i16);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        this.mOutputStream.write(bArr, i16, i17);
    }
}
