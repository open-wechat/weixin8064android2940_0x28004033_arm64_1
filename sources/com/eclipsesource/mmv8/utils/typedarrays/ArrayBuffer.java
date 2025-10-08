package com.eclipsesource.mmv8.utils.typedarrays;

import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class ArrayBuffer {
    private ByteBuffer byteBuffer;

    public ArrayBuffer(int i16) {
        this.byteBuffer = ByteBuffer.allocateDirect(i16);
    }

    private ByteBuffer validateByteBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer.isDirect()) {
            return byteBuffer;
        }
        throw new IllegalArgumentException("ByteBuffer must be a allocated as a direct ByteBuffer");
    }

    public byte getByte(int i16) {
        return this.byteBuffer.get(i16);
    }

    public ByteBuffer getByteBuffer() {
        return this.byteBuffer;
    }

    public short getUnsignedByte(int i16) {
        return (short) (this.byteBuffer.get(i16) & 255);
    }

    public int limit() {
        return this.byteBuffer.limit();
    }

    public void put(int i16, byte b16) {
        this.byteBuffer.put(i16, b16);
    }

    public String toString() {
        return "[object ArrayBuffer]";
    }

    public ArrayBuffer(byte[] bArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        this.byteBuffer = byteBufferAllocateDirect;
        byteBufferAllocateDirect.put(bArr, 0, bArr.length);
    }

    public ArrayBuffer(ByteBuffer byteBuffer) {
        this.byteBuffer = validateByteBuffer(byteBuffer);
    }
}
