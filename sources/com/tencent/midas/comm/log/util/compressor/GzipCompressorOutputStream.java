package com.tencent.midas.comm.log.util.compressor;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

/* loaded from: classes11.dex */
public class GzipCompressorOutputStream extends OutputStream {
    private boolean closed;
    private final OutputStream out;
    private final byte[] deflateBuffer = new byte[512];
    private final CRC32 crc = new CRC32();
    private final byte[] _header = {31, -117, 8, 0, 0, 0, 0, 0, 0, 0};
    private final Deflater deflater = new Deflater(-1, true);

    public GzipCompressorOutputStream(OutputStream outputStream) {
        this.out = outputStream;
    }

    private void deflate() throws IOException {
        Deflater deflater = this.deflater;
        byte[] bArr = this.deflateBuffer;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            this.out.write(this.deflateBuffer, 0, iDeflate);
        }
    }

    private void writeTrailer() throws IOException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
        byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferAllocate.putInt((int) this.crc.getValue());
        byteBufferAllocate.putInt(this.deflater.getTotalIn());
        this.out.write(byteBufferAllocate.array());
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.closed) {
            return;
        }
        finish();
        this.deflater.end();
        this.out.close();
        this.closed = true;
    }

    public void continued() {
        this.crc.reset();
        this.deflater.reset();
    }

    public void finish() throws IOException {
        if (this.deflater.finished()) {
            return;
        }
        this.deflater.finish();
        while (!this.deflater.finished()) {
            deflate();
        }
        writeTrailer();
    }

    @Override // java.io.OutputStream, java.io.Flushable
    public void flush() throws IOException {
        this.out.flush();
    }

    @Override // java.io.OutputStream
    public void write(int i16) throws IOException {
        write(new byte[]{(byte) (i16 & 255)}, 0, 1);
    }

    public void writeHeader() throws IOException {
        this.out.write(this._header);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        if (this.deflater.finished()) {
            throw new IOException("Cannot write more data, the end of the compressed data stream has been reached");
        }
        if (i17 > 0) {
            this.deflater.setInput(bArr, i16, i17);
            while (!this.deflater.needsInput()) {
                deflate();
            }
            this.crc.update(bArr, i16, i17);
        }
    }
}
