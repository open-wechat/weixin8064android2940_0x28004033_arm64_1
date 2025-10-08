package androidx.exifinterface.media;

import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteOrder;

/* loaded from: classes11.dex */
public class c extends FilterOutputStream {

    /* renamed from: d, reason: collision with root package name */
    public final OutputStream f6858d;

    /* renamed from: e, reason: collision with root package name */
    public ByteOrder f6859e;

    public c(OutputStream outputStream, ByteOrder byteOrder) {
        super(outputStream);
        this.f6858d = outputStream;
        this.f6859e = byteOrder;
    }

    public void a(int i16) throws IOException {
        this.f6858d.write(i16);
    }

    public void b(int i16) throws IOException {
        ByteOrder byteOrder = this.f6859e;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.f6858d;
        if (byteOrder == byteOrder2) {
            outputStream.write((i16 >>> 0) & 255);
            outputStream.write((i16 >>> 8) & 255);
            outputStream.write((i16 >>> 16) & 255);
            outputStream.write((i16 >>> 24) & 255);
            return;
        }
        if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((i16 >>> 24) & 255);
            outputStream.write((i16 >>> 16) & 255);
            outputStream.write((i16 >>> 8) & 255);
            outputStream.write((i16 >>> 0) & 255);
        }
    }

    public void c(short s16) throws IOException {
        ByteOrder byteOrder = this.f6859e;
        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
        OutputStream outputStream = this.f6858d;
        if (byteOrder == byteOrder2) {
            outputStream.write((s16 >>> 0) & 255);
            outputStream.write((s16 >>> 8) & 255);
        } else if (byteOrder == ByteOrder.BIG_ENDIAN) {
            outputStream.write((s16 >>> 8) & 255);
            outputStream.write((s16 >>> 0) & 255);
        }
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        this.f6858d.write(bArr);
    }

    @Override // java.io.FilterOutputStream, java.io.OutputStream
    public void write(byte[] bArr, int i16, int i17) throws IOException {
        this.f6858d.write(bArr, i16, i17);
    }
}
