package bl;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* loaded from: classes8.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f16891a;

    /* renamed from: b, reason: collision with root package name */
    public final OutputStream f16892b;

    /* renamed from: c, reason: collision with root package name */
    public int f16893c;

    public c(String str, int i16, int i17, int i18) throws IOException {
        this.f16891a = str;
        try {
            OutputStream outputStreamL = w6.L(str, false);
            this.f16892b = outputStreamL;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(44);
            byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
            byteBufferAllocate.putInt(1179011410);
            byteBufferAllocate.putInt(0);
            byteBufferAllocate.putInt(1163280727);
            byteBufferAllocate.putInt(544501094);
            int i19 = 16;
            byteBufferAllocate.putInt(16);
            byteBufferAllocate.putShort((short) 1);
            byteBufferAllocate.putShort((short) i16);
            byteBufferAllocate.putInt(i17);
            byteBufferAllocate.putInt(i17 * i16 * (i18 == 2 ? 2 : 1));
            byteBufferAllocate.putShort((short) (i16 * (i18 == 2 ? 2 : 1)));
            if (i18 != 2) {
                i19 = 8;
            }
            byteBufferAllocate.putShort((short) i19);
            byteBufferAllocate.putInt(1635017060);
            byteBufferAllocate.putInt(0);
            this.f16893c = 44;
            outputStreamL.write(byteBufferAllocate.array());
        } catch (IOException e16) {
            m2.e("MicroMsg.PcmWriter", "create file failed: " + e16.getMessage(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.io.IOException, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object[]] */
    public void a() {
        RandomAccessFile randomAccessFileC = null;
        randomAccessFileC = null;
        randomAccessFileC = null;
        try {
            this.f16892b.close();
        } catch (IOException e16) {
            m2.e("MicroMsg.PcmWriter", "close file failed: " + e16.getMessage(), null);
        }
        int i16 = 0;
        i16 = 0;
        i16 = 0;
        i16 = 0;
        i16 = 0;
        i16 = 0;
        i16 = 0;
        try {
            try {
                randomAccessFileC = w6.C(this.f16891a, true);
                randomAccessFileC.seek(4L);
                ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
                byteBufferAllocate.order(ByteOrder.LITTLE_ENDIAN);
                byteBufferAllocate.putInt(this.f16893c - 8);
                randomAccessFileC.write(byteBufferAllocate.array());
                byteBufferAllocate.rewind();
                byteBufferAllocate.putInt(this.f16893c - 42);
                randomAccessFileC.seek(40L);
                randomAccessFileC.write(byteBufferAllocate.array());
                try {
                    randomAccessFileC.close();
                    randomAccessFileC = randomAccessFileC;
                } catch (IOException e17) {
                    ?? r36 = new Object[0];
                    m2.n("MicroMsg.PcmWriter", e17, "", r36);
                    randomAccessFileC = e17;
                    i16 = r36;
                }
            } catch (FileNotFoundException e18) {
                m2.n("MicroMsg.PcmWriter", e18, "", new Object[0]);
                randomAccessFileC = randomAccessFileC;
                if (randomAccessFileC != null) {
                    try {
                        randomAccessFileC.close();
                        randomAccessFileC = randomAccessFileC;
                    } catch (IOException e19) {
                        ?? r37 = new Object[0];
                        m2.n("MicroMsg.PcmWriter", e19, "", r37);
                        randomAccessFileC = e19;
                        i16 = r37;
                    }
                }
            } catch (IOException e26) {
                m2.n("MicroMsg.PcmWriter", e26, "", new Object[0]);
                randomAccessFileC = randomAccessFileC;
                if (randomAccessFileC != null) {
                    try {
                        randomAccessFileC.close();
                        randomAccessFileC = randomAccessFileC;
                    } catch (IOException e27) {
                        ?? r38 = new Object[0];
                        m2.n("MicroMsg.PcmWriter", e27, "", r38);
                        randomAccessFileC = e27;
                        i16 = r38;
                    }
                }
            }
        } catch (Throwable th6) {
            if (randomAccessFileC != null) {
                try {
                    randomAccessFileC.close();
                } catch (IOException e28) {
                    m2.n("MicroMsg.PcmWriter", e28, "", new Object[i16]);
                }
            }
            throw th6;
        }
    }

    public boolean b(byte[] bArr, int i16) throws IOException {
        OutputStream outputStream = this.f16892b;
        if (outputStream == null) {
            return false;
        }
        try {
            outputStream.write(bArr, 0, i16);
            this.f16893c += i16;
            return true;
        } catch (Exception e16) {
            m2.e("MicroMsg.PcmWriter", "write to file failed: " + e16.getMessage(), null);
            return false;
        }
    }
}
