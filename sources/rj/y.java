package rj;

import com.tencent.mm.sdk.platformtools.m2;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.Deflater;

/* loaded from: classes11.dex */
public abstract class y {
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x003c: MOVE (r4 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]), block:B:15:0x003c */
    public static byte[] a(byte[] bArr) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        Exception e16;
        Deflater deflater = new Deflater();
        deflater.reset();
        deflater.setInput(bArr);
        deflater.finish();
        ByteArrayOutputStream byteArrayOutputStream3 = null;
        try {
        } catch (Throwable th6) {
            th = th6;
            byteArrayOutputStream3 = byteArrayOutputStream;
        }
        try {
            try {
                byteArrayOutputStream2 = new ByteArrayOutputStream(bArr.length);
            } catch (Exception e17) {
                byteArrayOutputStream2 = null;
                e16 = e17;
            } catch (OutOfMemoryError unused) {
            }
            try {
                byte[] bArr2 = new byte[1024];
                while (!deflater.finished()) {
                    byteArrayOutputStream2.write(bArr2, 0, deflater.deflate(bArr2));
                }
                bArr = byteArrayOutputStream2.toByteArray();
                try {
                    byteArrayOutputStream2.close();
                } catch (IOException e18) {
                    m2.n("MicroMsg.Zlib", e18, "", new Object[0]);
                }
            } catch (Exception e19) {
                e16 = e19;
                m2.n("MicroMsg.Zlib", e16, "", new Object[0]);
                if (byteArrayOutputStream2 != null) {
                    try {
                        byteArrayOutputStream2.close();
                    } catch (IOException e26) {
                        m2.n("MicroMsg.Zlib", e26, "", new Object[0]);
                    }
                }
                deflater.end();
                return bArr;
            } catch (OutOfMemoryError unused2) {
                throw new OutOfMemoryError("crash upload data length:" + bArr.length);
            }
            deflater.end();
            return bArr;
        } catch (Throwable th7) {
            th = th7;
            if (byteArrayOutputStream3 != null) {
                try {
                    byteArrayOutputStream3.close();
                } catch (IOException e27) {
                    m2.n("MicroMsg.Zlib", e27, "", new Object[0]);
                }
            }
            throw th;
        }
    }

    public static byte[] b(byte[] bArr) {
        try {
            return c(bArr);
        } catch (Exception e16) {
            m2.n("MicroMsg.Zlib", e16, "decompress failed", new Object[0]);
            return bArr;
        }
    }

    public static byte[] c(byte[] bArr) throws Exception {
        Exception exc;
        eo.v vVar = new eo.v();
        vVar.reset();
        vVar.setInput(bArr);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        try {
            try {
                byte[] bArr2 = new byte[1024];
                while (!vVar.finished()) {
                    byteArrayOutputStream.write(bArr2, 0, vVar.inflate(bArr2));
                }
                bArr = byteArrayOutputStream.toByteArray();
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e16) {
                    m2.n("MicroMsg.Zlib", e16, "", new Object[0]);
                }
                exc = null;
            } catch (Exception e17) {
                m2.n("MicroMsg.Zlib", e17, "exception when loop read byte", new Object[0]);
                try {
                    byteArrayOutputStream.close();
                } catch (IOException e18) {
                    m2.n("MicroMsg.Zlib", e18, "", new Object[0]);
                }
                exc = e17;
            }
            vVar.end();
            if (exc == null) {
                return bArr;
            }
            throw new Exception(exc);
        } catch (Throwable th6) {
            try {
                byteArrayOutputStream.close();
            } catch (IOException e19) {
                m2.n("MicroMsg.Zlib", e19, "", new Object[0]);
            }
            throw th6;
        }
    }
}
