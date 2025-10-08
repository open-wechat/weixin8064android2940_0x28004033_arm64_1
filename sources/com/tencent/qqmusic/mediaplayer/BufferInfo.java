package com.tencent.qqmusic.mediaplayer;

/* loaded from: classes15.dex */
public class BufferInfo {
    public int bufferSize;
    public byte[] byteBuffer;
    public byte[] tempByteBuffer;

    public void appendByte(byte[] bArr, int i16, int i17) {
        if (bArr == null || i16 < 0 || i17 <= 0 || i16 + i17 > bArr.length) {
            return;
        }
        setByteBufferCapacity(this.bufferSize + i17);
        System.arraycopy(bArr, i16, this.byteBuffer, this.bufferSize, i17);
    }

    public void fillByte(byte[] bArr, int i16) {
        if (bArr == null || i16 <= 0 || i16 > bArr.length) {
            return;
        }
        this.byteBuffer = bArr;
        this.bufferSize = i16;
    }

    public BufferInfo fillInto(BufferInfo bufferInfo) {
        bufferInfo.bufferSize = this.bufferSize;
        bufferInfo.byteBuffer = this.byteBuffer;
        bufferInfo.tempByteBuffer = this.tempByteBuffer;
        return bufferInfo;
    }

    public void setByteBufferCapacity(int i16) {
        byte[] bArr = this.byteBuffer;
        if (bArr == null || bArr.length < i16) {
            this.byteBuffer = new byte[i16];
        }
    }

    public void setTempByteBufferCapacity(int i16) {
        byte[] bArr = this.tempByteBuffer;
        if (bArr == null || bArr.length < i16) {
            this.tempByteBuffer = new byte[i16];
        }
    }
}
