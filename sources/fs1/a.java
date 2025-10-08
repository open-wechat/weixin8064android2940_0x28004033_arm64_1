package fs1;

import java.io.BufferedOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes14.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public boolean f233000a;

    /* renamed from: b, reason: collision with root package name */
    public byte f233001b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f233002c;

    /* renamed from: d, reason: collision with root package name */
    public long f233003d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f233004e;

    public static byte a(InputStream inputStream) throws IOException {
        int i16 = inputStream.read();
        if (i16 != -1) {
            return (byte) i16;
        }
        throw new EOFException();
    }

    public void b(BufferedOutputStream bufferedOutputStream) throws IOException {
        bufferedOutputStream.write((byte) ((this.f233000a ? (byte) 128 : (byte) 0) | (this.f233001b & 15)));
        long j16 = this.f233003d;
        byte[] bArr = j16 <= 125 ? new byte[]{(byte) j16} : j16 <= 65535 ? new byte[]{126, (byte) ((j16 >> 8) & 255), (byte) (j16 & 255)} : new byte[]{127, (byte) ((j16 >> 56) & 255), (byte) ((j16 >> 48) & 255), (byte) ((j16 >> 40) & 255), (byte) ((j16 >> 32) & 255), (byte) ((j16 >> 24) & 255), (byte) ((j16 >> 16) & 255), (byte) ((j16 >> 8) & 255), (byte) (j16 & 255)};
        if (this.f233002c) {
            bArr[0] = (byte) (128 | bArr[0]);
        }
        bufferedOutputStream.write(bArr, 0, bArr.length);
        if (this.f233002c) {
            throw new UnsupportedOperationException("Writing masked data not implemented");
        }
        bufferedOutputStream.write(this.f233004e, 0, (int) this.f233003d);
    }
}
